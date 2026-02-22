package com.dida.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.dida.entity.Reminder;
import com.dida.mapper.ReminderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 提醒服务
 */
@Service
@RequiredArgsConstructor
public class ReminderService {
    
    private final ReminderMapper reminderMapper;
    
    // 艾宾浩斯记忆曲线间隔（天）
    private static final int[] EBBINGHAUS_INTERVALS = {1, 2, 4, 7, 15, 30};
    
    public List<Reminder> findByUserId(Long userId) {
        return reminderMapper.findActiveByUserId(userId);
    }
    
    public Optional<Reminder> findById(Long id) {
        return Optional.ofNullable(reminderMapper.selectById(id));
    }
    
    @Transactional
    public Reminder create(Reminder reminder) {
        if (StrUtil.isBlank(reminder.getReminderType())) {
            reminder.setReminderType(Reminder.TYPE_ONCE);
        }
        if (StrUtil.isBlank(reminder.getReminderMethod())) {
            reminder.setReminderMethod(Reminder.METHOD_NOTIFICATION);
        }
        if (reminder.getActive() == null) {
            reminder.setActive(1);
        }
        if (reminder.getPersistent() == null) {
            reminder.setPersistent(0);
        }
        reminderMapper.insert(reminder);
        return reminder;
    }
    
    @Transactional
    public Reminder update(Reminder reminder) {
        reminderMapper.updateById(reminder);
        return reminder;
    }
    
    @Transactional
    public void delete(Long id) {
        reminderMapper.deleteById(id);
    }
    
    @Transactional
    public Reminder createTaskReminder(Long userId, Long taskId, String reminderTime, Integer advanceMinutes, boolean persistent) {
        Reminder reminder = new Reminder();
        reminder.setUserId(userId);
        reminder.setRelatedType(Reminder.RELATED_TASK);
        reminder.setRelatedId(taskId);
        reminder.setReminderType(Reminder.TYPE_ONCE);
        reminder.setReminderTime(reminderTime);
        reminder.setAdvanceMinutes(advanceMinutes);
        reminder.setPersistent(persistent ? 1 : 0);
        reminder.setReminderMethod(persistent ? Reminder.METHOD_PERSISTENT : Reminder.METHOD_NOTIFICATION);
        reminder.setActive(1);
        reminderMapper.insert(reminder);
        return reminder;
    }
    
    @Transactional
    public Reminder createEbbinghausReminder(Long userId, String relatedType, Long relatedId, String baseDate) {
        Reminder reminder = new Reminder();
        reminder.setUserId(userId);
        reminder.setRelatedType(relatedType);
        reminder.setRelatedId(relatedId);
        reminder.setReminderType(Reminder.TYPE_EBBINGHAUS);
        reminder.setEbbinghausBaseDate(baseDate);
        reminder.setEbbinghausStage(0);
        reminder.setActive(1);
        // 第一次提醒：1天后
        try {
            Date base = new SimpleDateFormat("yyyy-MM-dd").parse(baseDate);
            Date nextDate = new Date(base.getTime() + EBBINGHAUS_INTERVALS[0] * 24 * 60 * 60 * 1000);
            String reminderTime = new SimpleDateFormat("yyyy-MM-dd").format(nextDate) + " 09:00:00";
            reminder.setReminderTime(reminderTime);
        } catch (Exception e) {
            // 处理日期解析异常
            reminder.setReminderTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        }
        reminderMapper.insert(reminder);
        return reminder;
    }
    
    @Transactional
    public Reminder advanceEbbinghausStage(Reminder reminder) {
        int nextStage = reminder.getEbbinghausStage() + 1;
        if (nextStage < EBBINGHAUS_INTERVALS.length) {
            reminder.setEbbinghausStage(nextStage);
            // 计算下一次提醒时间
            try {
                Date base = new SimpleDateFormat("yyyy-MM-dd").parse(reminder.getEbbinghausBaseDate());
                Date nextDate = new Date(base.getTime() + EBBINGHAUS_INTERVALS[nextStage] * 24 * 60 * 60 * 1000);
                String reminderTime = new SimpleDateFormat("yyyy-MM-dd").format(nextDate) + " 09:00:00";
                reminder.setReminderTime(reminderTime);
            } catch (Exception e) {
                // 处理日期解析异常
                reminder.setReminderTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            }
            reminder.setLastTriggeredAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            reminderMapper.updateById(reminder);
        } else {
            // 所有阶段完成，停用提醒
            reminder.setActive(0);
            reminderMapper.updateById(reminder);
        }
        return reminder;
    }
    
    public List<Reminder> getPendingReminders(String start, String end) {
        return reminderMapper.findActiveRemindersBetween(start, end);
    }
    
    @Transactional
    public void markTriggered(Long id) {
        Reminder reminder = reminderMapper.selectById(id);
        if (reminder != null) {
            reminder.setLastTriggeredAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            reminderMapper.updateById(reminder);
        }
    }
    
    public int[] getEbbinghausIntervals() {
        return EBBINGHAUS_INTERVALS;
    }
}
