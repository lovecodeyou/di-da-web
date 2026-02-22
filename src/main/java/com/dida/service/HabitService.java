package com.dida.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dida.entity.Habit;
import com.dida.entity.HabitCheckin;
import com.dida.entity.HabitTemplate;
import com.dida.mapper.HabitCheckinMapper;
import com.dida.mapper.HabitMapper;
import com.dida.mapper.HabitTemplateMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 习惯服务
 */
@Service
@RequiredArgsConstructor
public class HabitService {
    
    private final HabitMapper habitMapper;
    private final HabitCheckinMapper checkinMapper;
    private final HabitTemplateMapper templateMapper;
    
    public List<Habit> findByUserId(Long userId) {
        return habitMapper.findByUserId(userId);
    }
    
    public List<Habit> findActiveByUserId(Long userId) {
        return habitMapper.findActiveByUserId(userId);
    }
    
    public Optional<Habit> findById(Long id) {
        return Optional.ofNullable(habitMapper.selectById(id));
    }
    
    @Transactional
    public Habit create(Habit habit) {
        if (habit.getStartDate() == null) {
            habit.setStartDate(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        }
        if (StrUtil.isBlank(habit.getFrequencyType())) {
            habit.setFrequencyType(Habit.FREQUENCY_DAILY);
        }
        if (habit.getTargetDays() == null) {
            habit.setTargetDays(21);
        }
        if (habit.getCurrentStreak() == null) {
            habit.setCurrentStreak(0);
        }
        if (habit.getLongestStreak() == null) {
            habit.setLongestStreak(0);
        }
        if (habit.getTotalCheckins() == null) {
            habit.setTotalCheckins(0);
        }
        if (habit.getActive() == null) {
            habit.setActive(1);
        }
        habitMapper.insert(habit);
        return habit;
    }
    
    @Transactional
    public Habit createFromTemplate(Long templateId, Long userId) {
        HabitTemplate template = templateMapper.selectById(templateId);
        if (template == null) {
            throw new RuntimeException("模板不存在");
        }
        
        Habit habit = new Habit();
        habit.setUserId(userId);
        habit.setName(template.getName());
        habit.setIcon(template.getIcon());
        habit.setColor(template.getColor());
        habit.setDescription(template.getDescription());
        habit.setFrequencyType(template.getFrequencyType());
        habit.setStartDate(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        habit.setTargetDays(21);
        habit.setCurrentStreak(0);
        habit.setLongestStreak(0);
        habit.setTotalCheckins(0);
        habit.setActive(1);
        
        habitMapper.insert(habit);
        return habit;
    }
    
    @Transactional
    public Habit update(Habit habit) {
        habitMapper.updateById(habit);
        return habit;
    }
    
    @Transactional
    public void delete(Long id) {
        habitMapper.deleteById(id);
    }
    
    @Transactional
    public HabitCheckin checkin(Long habitId, Long userId, String note, String mood) {
        Habit habit = habitMapper.selectById(habitId);
        if (habit == null) {
            throw new RuntimeException("习惯不存在");
        }
        
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        if (checkinMapper.existsByHabitIdAndCheckinDate(habitId, today)) {
            throw new RuntimeException("今日已打卡");
        }
        
        HabitCheckin checkin = new HabitCheckin();
        checkin.setHabitId(habitId);
        checkin.setUserId(userId);
        checkin.setCheckinDate(today);
        checkin.setCheckinTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        checkin.setNote(note);
        checkin.setMood(mood);
        
        checkinMapper.insert(checkin);
        
        // 更新连续打卡天数
        // 计算昨天的日期
        Date yesterdayDate = new Date(System.currentTimeMillis() - 24 * 60 * 60 * 1000);
        String yesterday = new SimpleDateFormat("yyyy-MM-dd").format(yesterdayDate);
        if (checkinMapper.existsByHabitIdAndCheckinDate(habitId, yesterday)) {
            habit.setCurrentStreak(habit.getCurrentStreak() + 1);
        } else {
            habit.setCurrentStreak(1);
        }
        habit.setTotalCheckins(habit.getTotalCheckins() + 1);
        if (habit.getCurrentStreak() > habit.getLongestStreak()) {
            habit.setLongestStreak(habit.getCurrentStreak());
        }
        habitMapper.updateById(habit);
        
        return checkin;
    }
    
    public List<HabitCheckin> getCheckinHistory(Long habitId, String start, String end) {
        return checkinMapper.findByHabitIdAndDateRange(habitId, start, end);
    }
    
    public List<HabitCheckin> getUserCheckins(Long userId, String date) {
        return checkinMapper.findByUserIdAndCheckinDate(userId, date);
    }
    
    public List<HabitCheckin> getUserCheckins(Long userId, String start, String end) {
        return checkinMapper.findByUserIdAndDateRange(userId, start, end);
    }
    
    public List<HabitTemplate> getAllTemplates() {
        return templateMapper.findAllOrderBySortOrder();
    }
    
    public List<HabitTemplate> getTemplatesByCategory(String category) {
        return templateMapper.findByCategory(category);
    }
}
