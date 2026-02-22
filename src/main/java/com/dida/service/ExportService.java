package com.dida.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.dida.entity.*;
import com.dida.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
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
        
        for (Habit habit : habits) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("ID", habit.getId());
            row.put("名称", habit.getName());
            row.put("图标", habit.getIcon());
            row.put("颜色", habit.getColor());
            row.put("描述", habit.getDescription());
            row.put("频率类型", getFrequencyTypeText(habit.getFrequencyType()));
            row.put("开始日期", habit.getStartDate() != null ? habit.getStartDate() : "");
            row.put("结束日期", habit.getEndDate() != null ? habit.getEndDate() : "");
            row.put("目标天数", habit.getTargetDays());
            row.put("当前连续", habit.getCurrentStreak());
            row.put("最长连续", habit.getLongestStreak());
            row.put("总打卡次数", habit.getTotalCheckins());
            row.put("状态", habit.getActive() == 1 ? "活跃" : "停用");
            rows.add(row);
        }
        
        return createExcel(rows, "习惯列表");
    }
    
    public byte[] exportHabitCheckins(Long userId, String start, String end) {
        List<HabitCheckin> checkins = checkinMapper.findByUserIdAndDateRange(userId, start, end);
        List<Habit> habits = habitMapper.findByUserId(userId);
        Map<Long, Habit> habitMap = habits.stream().collect(Collectors.toMap(Habit::getId, h -> h));
        
        List<Map<String, Object>> rows = new ArrayList<>();
        
        for (HabitCheckin checkin : checkins) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("日期", checkin.getCheckinDate());
            row.put("时间", checkin.getCheckinTime());
            Habit habit = habitMap.get(checkin.getHabitId());
            row.put("习惯名称", habit != null ? habit.getName() : "未知");
            row.put("心情", getMoodText(checkin.getMood()));
            row.put("备注", checkin.getNote() != null ? checkin.getNote() : "");
            rows.add(row);
        }
        
        return createExcel(rows, "打卡记录");
    }
    
    public byte[] exportPomodoroSessions(Long userId, String start, String end) {
        // 计算日期范围的开始和结束时间
        String startDateTime = start + " 00:00:00";
        String endDateTime = end + " 23:59:59";
        try {
            endDateTime = new SimpleDateFormat("yyyy-MM-dd").format(new Date(new SimpleDateFormat("yyyy-MM-dd").parse(end).getTime() + 24 * 60 * 60 * 1000)) + " 00:00:00";
        } catch (Exception e) {
            // 处理日期解析异常，使用默认值
        }
        
        List<PomodoroSession> sessions = pomodoroMapper.findByUserIdAndDateRange(
            userId, 
            startDateTime, 
            endDateTime
        );
        
        List<Map<String, Object>> rows = new ArrayList<>();
        
        for (PomodoroSession session : sessions) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("日期", session.getStartTime().split(" ")[0]);
            row.put("开始时间", session.getStartTime().split(" ")[1]);
            row.put("结束时间", session.getEndTime() != null ? session.getEndTime().split(" ")[1] : "");
            row.put("类型", getSessionTypeText(session.getSessionType()));
            row.put("任务名称", session.getTaskName() != null ? session.getTaskName() : "");
            row.put("计划时长(分钟)", session.getDurationMinutes());
            row.put("实际时长(秒)", session.getActualDurationSeconds() != null ? session.getActualDurationSeconds() : 0);
            row.put("状态", getSessionStatusText(session.getStatus()));
            row.put("白噪音", session.getWhiteNoise() != null ? session.getWhiteNoise() : "");
            row.put("备注", session.getNote() != null ? session.getNote() : "");
            rows.add(row);
        }
        
        return createExcel(rows, "专注记录");
    }
    
    public byte[] exportTasks(Long userId, String start, String end) {
        // 计算日期范围的开始和结束时间
        String startDateTime = start + " 00:00:00";
        String endDateTime = end + " 23:59:59";
        try {
            endDateTime = new SimpleDateFormat("yyyy-MM-dd").format(new Date(new SimpleDateFormat("yyyy-MM-dd").parse(end).getTime() + 24 * 60 * 60 * 1000)) + " 00:00:00";
        } catch (Exception e) {
            // 处理日期解析异常，使用默认值
        }
        
        List<Task> tasks = taskMapper.findByUserIdAndDueDateBetween(
            userId, 
            startDateTime, 
            endDateTime
        );
        
        List<Map<String, Object>> rows = new ArrayList<>();
        
        for (Task task : tasks) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("ID", task.getId());
            row.put("标题", task.getTitle());
            row.put("描述", task.getDescription() != null ? task.getDescription() : "");
            row.put("优先级", getPriorityText(task.getPriority()));
            row.put("状态", getTaskStatusText(task.getStatus()));
            row.put("截止时间", task.getDueDate() != null ? task.getDueDate() : "");
            row.put("完成时间", task.getCompletedAt() != null ? task.getCompletedAt() : "");
            row.put("创建时间", task.getCreatedAt());
            rows.add(row);
        }
        
        return createExcel(rows, "任务列表");
    }
    
    private byte[] createExcel(List<Map<String, Object>> rows, String sheetName) {
        try (ExcelWriter writer = ExcelUtil.getWriter(true);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            writer.renameSheet(sheetName);
            writer.write(rows, true);
            // 自动调整所有列的宽度
            if (rows != null && !rows.isEmpty()) {
                for (int i = 0; i < rows.get(0).size(); i++) {
                    writer.autoSizeColumn(i);
                }
            }
            writer.flush(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("导出Excel失败", e);
        }
    }
    
    private String getFrequencyTypeText(String frequencyType) {
        if (frequencyType == null) {
            return "";
        }
        switch (frequencyType) {
            case "daily": return "每天";
            case "weekly": return "每周";
            case "monthly": return "每月";
            case "custom": return "自定义";
            default: return frequencyType;
        }
    }
    
    private String getMoodText(String mood) {
        if (mood == null) {
            return "";
        }
        switch (mood) {
            case "great": return "😊 很棒";
            case "good": return "🙂 还行";
            case "normal": return "😐 一般";
            case "tired": return "😫 累了";
            default: return mood;
        }
    }
    
    private String getSessionTypeText(String sessionType) {
        if (sessionType == null) {
            return "";
        }
        switch (sessionType) {
            case "focus": return "专注";
            case "short_break": return "短休息";
            case "long_break": return "长休息";
            default: return sessionType;
        }
    }
    
    private String getSessionStatusText(String status) {
        if (status == null) {
            return "";
        }
        switch (status) {
            case "completed": return "已完成";
            case "abandoned": return "已放弃";
            case "interrupted": return "已中断";
            default: return status;
        }
    }
    
    private String getPriorityText(String priority) {
        if (priority == null) {
            return "";
        }
        switch (priority) {
            case "1": return "高";
            case "2": return "中";
            case "3": return "低";
            default: return priority;
        }
    }
    
    private String getTaskStatusText(String status) {
        if (status == null) {
            return "";
        }
        switch (status) {
            case "pending": return "待办";
            case "in_progress": return "进行中";
            case "completed": return "已完成";
            case "cancelled": return "已取消";
            default: return status;
        }
    }
}
