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
import java.time.LocalDate;
import java.time.LocalDateTime;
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
        Optional<UserStatistics> stats = statisticsMapper.findByUserIdAndStatDate(userId, LocalDate.now());
        return stats.orElseGet(() -> calculateTodayStats(userId));
    }
    
    public List<UserStatistics> getStatsInRange(Long userId, LocalDate start, LocalDate end) {
        return statisticsMapper.findByUserIdAndDateRange(userId, start, end);
    }
    
    @Transactional
    public UserStatistics calculateTodayStats(Long userId) {
        LocalDate today = LocalDate.now();
        Optional<UserStatistics> existing = statisticsMapper.findByUserIdAndStatDate(userId, today);
        
        UserStatistics stats = existing.orElseGet(() -> {
            UserStatistics s = new UserStatistics();
            s.setUserId(userId);
            s.setStatDate(today);
            return s;
        });
        
        // 任务统计
        LocalDateTime dayStart = today.atStartOfDay();
        LocalDateTime dayEnd = today.plusDays(1).atStartOfDay();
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
        LocalDate weekStart = LocalDate.now().minusDays(LocalDate.now().getDayOfWeek().getValue() - 1);
        LocalDate weekEnd = weekStart.plusDays(6);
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
        LocalDate today = LocalDate.now();
        
        for (int i = 6; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            Map<String, Object> dayData = new HashMap<>();
            dayData.put("date", date.toString());
            
            Optional<UserStatistics> stats = statisticsMapper.findByUserIdAndStatDate(userId, date);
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
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.plusMonths(1).minusDays(1);
        
        List<HabitCheckin> checkins = checkinMapper.findByUserIdAndDateRange(userId, start, end);
        
        Map<String, Integer> checkinCount = new HashMap<>();
        for (HabitCheckin checkin : checkins) {
            String dateStr = checkin.getCheckinDate().toString();
            checkinCount.merge(dateStr, 1, Integer::sum);
        }
        
        calendar.put("year", year);
        calendar.put("month", month);
        calendar.put("checkins", checkinCount);
        calendar.put("totalActiveHabits", habitMapper.countActiveHabits(userId));
        
        return calendar;
    }
}
