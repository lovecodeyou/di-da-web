package com.dida.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dida.entity.*;
import com.dida.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 统计服务
 */
@Service
@RequiredArgsConstructor
public class StatisticsService {
    
    private final UserStatisticsMapper statisticsMapper;
    private final TaskMapper taskMapper;
    private final HabitMapper habitMapper;
    private final HabitCheckinMapper checkinMapper;
    private final PomodoroSessionMapper pomodoroMapper;
    
    public UserStatistics getTodayStats(Long userId) {
        Optional<UserStatistics> stats = statisticsMapper.findByUserIdAndStatDate(userId, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        return stats.orElseGet(() -> calculateTodayStats(userId));
    }
    
    public List<UserStatistics> getStatsInRange(Long userId, String start, String end) {
        List<UserStatistics> existingStats = statisticsMapper.findByUserIdAndDateRange(userId, start, end);
        
        // 对于没有统计记录的日期，实时计算数据
        Map<String, UserStatistics> statsMap = new HashMap<>();
        for (UserStatistics s : existingStats) {
            statsMap.put(s.getStatDate(), s);
        }
        
        List<UserStatistics> result = new ArrayList<>();
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = sdf.parse(start);
            Date endDate = sdf.parse(end);
            
            Calendar cal = Calendar.getInstance();
            cal.setTime(startDate);
            
            while (!cal.getTime().after(endDate)) {
                String dateStr = sdf.format(cal.getTime());
                if (statsMap.containsKey(dateStr)) {
                    result.add(statsMap.get(dateStr));
                } else {
                    // 实时计算该日期的统计数据（不保存到数据库）
                    UserStatistics calculated = calculateStatsForDate(userId, dateStr, false);
                    result.add(calculated);
                }
                cal.add(Calendar.DAY_OF_MONTH, 1);
            }
        } catch (Exception e) {
            // 如果日期解析失败，返回已有数据
            return existingStats;
        }
        
        return result;
    }
    
    /**
     * 计算指定日期的统计数据
     * @param userId 用户ID
     * @param date 日期字符串
     * @param saveToDb 是否保存到数据库
     */
    public UserStatistics calculateStatsForDate(Long userId, String date, boolean saveToDb) {
        UserStatistics stats = new UserStatistics();
        stats.setUserId(userId);
        stats.setStatDate(date);
        
        // 任务统计 - 统计当天截止的任务
        String dayStart = date + " 00:00:00";
        String nextDay = DateUtil.offsetDay(DateUtil.parse(date), 1).toString("yyyy-MM-dd");
        String dayEnd = nextDay + " 00:00:00";
        List<Task> tasks = taskMapper.findByUserIdAndDueDateBetween(userId, dayStart, dayEnd);
        stats.setTasksTotal(tasks.size());
        stats.setTasksCompleted((int) tasks.stream().filter(t -> Task.STATUS_COMPLETED.equals(t.getStatus())).count());
        
        // 习惯统计
        stats.setHabitsTotal((int) habitMapper.countActiveHabits(userId));
        List<HabitCheckin> checkins = checkinMapper.findByUserIdAndCheckinDate(userId, date);
        stats.setHabitsChecked(checkins.size());
        
        // 专注统计（秒转分钟，保留2位小数）
        int focusSeconds = pomodoroMapper.sumFocusSecondsByUserIdAndDate(userId, date);
        stats.setFocusMinutes(BigDecimal.valueOf(focusSeconds).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP));
        stats.setFocusSessions(pomodoroMapper.countCompletedSessionsByUserIdAndDate(userId, date));
        
        if (saveToDb) {
            try {
                statisticsMapper.insert(stats);
            } catch (Exception e) {
                // 处理重复键异常
                Optional<UserStatistics> existing = statisticsMapper.findByUserIdAndStatDate(userId, date);
                if (existing.isPresent()) {
                    stats = existing.get();
                    // 更新统计
                    stats.setTasksTotal(tasks.size());
                    stats.setTasksCompleted((int) tasks.stream().filter(t -> Task.STATUS_COMPLETED.equals(t.getStatus())).count());
                    stats.setHabitsTotal((int) habitMapper.countActiveHabits(userId));
                    stats.setHabitsChecked(checkins.size());
                    int retrySeconds = pomodoroMapper.sumFocusSecondsByUserIdAndDate(userId, date);
                    stats.setFocusMinutes(BigDecimal.valueOf(retrySeconds).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP));
                    stats.setFocusSessions(pomodoroMapper.countCompletedSessionsByUserIdAndDate(userId, date));
                    statisticsMapper.updateById(stats);
                }
            }
        }
        
        return stats;
    }
    
    @Transactional
    public UserStatistics calculateTodayStats(Long userId) {
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        Optional<UserStatistics> existing = statisticsMapper.findByUserIdAndStatDate(userId, today);
        
        UserStatistics stats = existing.orElseGet(() -> {
            UserStatistics s = new UserStatistics();
            s.setUserId(userId);
            s.setStatDate(today);
            return s;
        });
        
        // 任务统计
        String dayStart = today + " 00:00:00";
        String dayEnd = new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000)) + " 00:00:00";
        List<Task> tasks = taskMapper.findByUserIdAndDueDateBetween(userId, dayStart, dayEnd);
        stats.setTasksTotal(tasks.size());
        stats.setTasksCompleted((int) tasks.stream().filter(t -> Task.STATUS_COMPLETED.equals(t.getStatus())).count());
        
        // 习惯统计
        stats.setHabitsTotal((int) habitMapper.countActiveHabits(userId));
        List<HabitCheckin> checkins = checkinMapper.findByUserIdAndCheckinDate(userId, today);
        stats.setHabitsChecked(checkins.size());
        
        // 专注统计（秒转分钟，保留2位小数）
        int focusSeconds = pomodoroMapper.sumFocusSecondsByUserIdAndDate(userId, today);
        stats.setFocusMinutes(BigDecimal.valueOf(focusSeconds).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP));
        stats.setFocusSessions(pomodoroMapper.countCompletedSessionsByUserIdAndDate(userId, today));
        
        if (existing.isPresent()) {
            statisticsMapper.updateById(stats);
        } else {
            try {
                statisticsMapper.insert(stats);
            } catch (Exception e) {
                // 处理重复键异常，重新查询并更新
                Optional<UserStatistics> retry = statisticsMapper.findByUserIdAndStatDate(userId, today);
                if (retry.isPresent()) {
                    stats = retry.get();
                    stats.setTasksTotal(tasks.size());
                    stats.setTasksCompleted((int) tasks.stream().filter(t -> Task.STATUS_COMPLETED.equals(t.getStatus())).count());
                    stats.setHabitsTotal((int) habitMapper.countActiveHabits(userId));
                    stats.setHabitsChecked(checkins.size());
                    int retrySeconds = pomodoroMapper.sumFocusSecondsByUserIdAndDate(userId, today);
                    stats.setFocusMinutes(BigDecimal.valueOf(retrySeconds).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP));
                    stats.setFocusSessions(pomodoroMapper.countCompletedSessionsByUserIdAndDate(userId, today));
                    statisticsMapper.updateById(stats);
                }
            }
        }
        
        return stats;
    }
    
    public Map<String, Object> getOverview(Long userId) {
        Map<String, Object> overview = new HashMap<>();
        
        // 总任务统计
        long totalTasks = taskMapper.selectCount(
            new LambdaQueryWrapper<Task>().eq(Task::getUserId, userId)
        );
        long completedTasks = taskMapper.countByUserIdAndStatus(userId, Task.STATUS_COMPLETED);
        overview.put("totalTasks", totalTasks);
        overview.put("completedTasks", completedTasks);
        overview.put("taskCompletionRate", totalTasks > 0 ? (double) completedTasks / totalTasks * 100 : 0);
        
        // 今日统计
        UserStatistics todayStats = getTodayStats(userId);
        overview.put("todayFocusMinutes", todayStats.getFocusMinutes() != null ? todayStats.getFocusMinutes() : 0);
        overview.put("todayFocusSessions", todayStats.getFocusSessions() != null ? todayStats.getFocusSessions() : 0);
        overview.put("todayHabitsChecked", todayStats.getHabitsChecked() != null ? todayStats.getHabitsChecked() : 0);
        overview.put("todayTasksCompleted", todayStats.getTasksCompleted() != null ? todayStats.getTasksCompleted() : 0);
        
        // 本周统计
        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        // 调整为周一为一周的第一天
        dayOfWeek = dayOfWeek == 1 ? 7 : dayOfWeek - 1;
        calendar.add(Calendar.DAY_OF_MONTH, -(dayOfWeek - 1));
        String weekStart = new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
        calendar.add(Calendar.DAY_OF_MONTH, 6);
        String weekEnd = new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
        List<UserStatistics> weekStats = statisticsMapper.findByUserIdAndDateRange(userId, weekStart, weekEnd);
        BigDecimal weekFocusMinutes = weekStats.stream()
            .map(s -> s.getFocusMinutes() != null ? s.getFocusMinutes() : BigDecimal.ZERO)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        int weekFocusSessions = weekStats.stream().mapToInt(s -> s.getFocusSessions() != null ? s.getFocusSessions() : 0).sum();
        overview.put("weekFocusMinutes", weekFocusMinutes);
        overview.put("weekFocusSessions", weekFocusSessions);
        
        return overview;
    }
    
    public List<Map<String, Object>> getWeeklyTrend(Long userId) {
        List<Map<String, Object>> trend = new ArrayList<>();
        Date today = new Date();
        
        for (int i = 6; i >= 0; i--) {
            Date date = new Date(today.getTime() - i * 24 * 60 * 60 * 1000);
            String dateStr = new SimpleDateFormat("yyyy-MM-dd").format(date);
            Map<String, Object> dayData = new HashMap<>();
            dayData.put("date", dateStr);
            
            Optional<UserStatistics> stats = statisticsMapper.findByUserIdAndStatDate(userId, dateStr);
            if (stats.isPresent()) {
                UserStatistics s = stats.get();
                dayData.put("focusMinutes", s.getFocusMinutes() != null ? s.getFocusMinutes() : 0);
                dayData.put("focusSessions", s.getFocusSessions() != null ? s.getFocusSessions() : 0);
                dayData.put("tasksCompleted", s.getTasksCompleted() != null ? s.getTasksCompleted() : 0);
                dayData.put("habitsChecked", s.getHabitsChecked() != null ? s.getHabitsChecked() : 0);
            } else {
                dayData.put("focusMinutes", 0);
                dayData.put("focusSessions", 0);
                dayData.put("tasksCompleted", 0);
                dayData.put("habitsChecked", 0);
            }
            
            trend.add(dayData);
        }
        
        return trend;
    }
    
    public Map<String, Object> getHabitCalendar(Long userId, int year, int month) {
        Map<String, Object> calendar = new HashMap<>();
        
        // 计算月份的开始和结束日期
        Calendar startCal = Calendar.getInstance();
        startCal.set(year, month - 1, 1);
        String start = new SimpleDateFormat("yyyy-MM-dd").format(startCal.getTime());
        
        Calendar endCal = Calendar.getInstance();
        endCal.set(year, month, 0);
        String end = new SimpleDateFormat("yyyy-MM-dd").format(endCal.getTime());
        
        List<HabitCheckin> checkins = checkinMapper.findByUserIdAndDateRange(userId, start, end);
        
        Map<String, Integer> checkinCount = new HashMap<>();
        for (HabitCheckin checkin : checkins) {
            String dateStr = checkin.getCheckinDate();
            checkinCount.merge(dateStr, 1, Integer::sum);
        }
        
        calendar.put("year", year);
        calendar.put("month", month);
        calendar.put("checkins", checkinCount);
        calendar.put("totalActiveHabits", habitMapper.countActiveHabits(userId));
        
        return calendar;
    }
}
