package com.dida.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.dida.entity.*;
import com.dida.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 数据导出服务
 */
@Service
@RequiredArgsConstructor
public class ExportService {
    
    private final HabitMapper habitMapper;
    private final HabitCheckinMapper checkinMapper;
    private final PomodoroSessionMapper pomodoroMapper;
    private final TaskMapper taskMapper;
    
    public byte[] exportHabits(Long userId) {
        List<Habit> habits = habitMapper.findByUserId(userId);
        
        List<Map<String, Object>> rows = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        for (Habit habit : habits) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("ID", habit.getId());
            row.put("名称", habit.getName());
            row.put("图标", habit.getIcon());
            row.put("颜色", habit.getColor());
            row.put("描述", habit.getDescription());
            row.put("频率类型", habit.getFrequencyType());
            row.put("开始日期", habit.getStartDate() != null ? habit.getStartDate().format(dateFormatter) : "");
            row.put("结束日期", habit.getEndDate() != null ? habit.getEndDate().format(dateFormatter) : "");
            row.put("目标天数", habit.getTargetDays());
            row.put("当前连续", habit.getCurrentStreak());
            row.put("最长连续", habit.getLongestStreak());
            row.put("总打卡次数", habit.getTotalCheckins());
            row.put("状态", habit.getActive() == 1 ? "活跃" : "停用");
            rows.add(row);
        }
        
        return createExcel(rows, "习惯列表");
    }
    
    public byte[] exportHabitCheckins(Long userId, LocalDate start, LocalDate end) {
        List<HabitCheckin> checkins = checkinMapper.findByUserIdAndDateRange(userId, start, end);
        List<Habit> habits = habitMapper.findByUserId(userId);
        Map<Long, Habit> habitMap = habits.stream().collect(Collectors.toMap(Habit::getId, h -> h));
        
        List<Map<String, Object>> rows = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        for (HabitCheckin checkin : checkins) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("日期", checkin.getCheckinDate().format(dateFormatter));
            row.put("时间", checkin.getCheckinTime().format(timeFormatter));
            Habit habit = habitMap.get(checkin.getHabitId());
            row.put("习惯名称", habit != null ? habit.getName() : "未知");
            row.put("心情", checkin.getMood() != null ? checkin.getMood() : "");
            row.put("备注", checkin.getNote() != null ? checkin.getNote() : "");
            rows.add(row);
        }
        
        return createExcel(rows, "打卡记录");
    }
    
    public byte[] exportPomodoroSessions(Long userId, LocalDate start, LocalDate end) {
        List<PomodoroSession> sessions = pomodoroMapper.findByUserIdAndDateRange(
            userId, 
            start.atStartOfDay(), 
            end.plusDays(1).atStartOfDay()
        );
        
        List<Map<String, Object>> rows = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        for (PomodoroSession session : sessions) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("日期", session.getStartTime().format(dateFormatter));
            row.put("开始时间", session.getStartTime().format(timeFormatter));
            row.put("结束时间", session.getEndTime() != null ? session.getEndTime().format(timeFormatter) : "");
            row.put("类型", session.getSessionType());
            row.put("任务名称", session.getTaskName() != null ? session.getTaskName() : "");
            row.put("计划时长(分钟)", session.getDurationMinutes());
            row.put("实际时长(秒)", session.getActualDurationSeconds() != null ? session.getActualDurationSeconds() : 0);
            row.put("状态", session.getStatus());
            row.put("白噪音", session.getWhiteNoise() != null ? session.getWhiteNoise() : "");
            row.put("备注", session.getNote() != null ? session.getNote() : "");
            rows.add(row);
        }
        
        return createExcel(rows, "专注记录");
    }
    
    public byte[] exportTasks(Long userId, LocalDate start, LocalDate end) {
        List<Task> tasks = taskMapper.findByUserIdAndDueDateBetween(
            userId, 
            start.atStartOfDay(), 
            end.plusDays(1).atStartOfDay()
        );
        
        List<Map<String, Object>> rows = new ArrayList<>();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (Task task : tasks) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("ID", task.getId());
            row.put("标题", task.getTitle());
            row.put("描述", task.getDescription() != null ? task.getDescription() : "");
            row.put("优先级", task.getPriority());
            row.put("状态", task.getStatus());
            row.put("截止时间", task.getDueDate() != null ? task.getDueDate().format(timeFormatter) : "");
            row.put("完成时间", task.getCompletedAt() != null ? task.getCompletedAt().format(timeFormatter) : "");
            row.put("创建时间", task.getCreatedAt().format(timeFormatter));
            rows.add(row);
        }
        
        return createExcel(rows, "任务列表");
    }
    
    private byte[] createExcel(List<Map<String, Object>> rows, String sheetName) {
        try (ExcelWriter writer = ExcelUtil.getWriter(true);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            writer.renameSheet(sheetName);
            writer.write(rows, true);
            writer.flush(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("导出Excel失败", e);
        }
    }
}
