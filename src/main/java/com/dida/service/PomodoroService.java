package com.dida.service;

import cn.hutool.core.util.StrUtil;
import com.dida.entity.PomodoroSession;
import com.dida.mapper.PomodoroSessionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 番茄专注服务
 */
@Service
@RequiredArgsConstructor
public class PomodoroService {
    
    private final PomodoroSessionMapper sessionMapper;
    
    @Value("${pomodoro.focus-duration:25}")
    private int defaultFocusDuration;
    
    @Value("${pomodoro.break-duration:5}")
    private int defaultBreakDuration;
    
    @Value("${pomodoro.long-break-duration:15}")
    private int defaultLongBreakDuration;
    
    public List<PomodoroSession> findByUserId(Long userId) {
        return sessionMapper.findByUserId(userId);
    }
    
    public List<PomodoroSession> findByDate(Long userId, String date) {
        return sessionMapper.findByUserIdAndDate(userId, date);
    }
    
    public Optional<PomodoroSession> findById(Long id) {
        return Optional.ofNullable(sessionMapper.selectById(id));
    }
    
    @Transactional
    public PomodoroSession startFocus(Long userId, String taskName, Long taskId, Long habitId, Integer durationMinutes, String whiteNoise) {
        PomodoroSession session = new PomodoroSession();
        session.setUserId(userId);
        session.setTaskName(taskName);
        session.setTaskId(taskId);
        session.setHabitId(habitId);
        session.setSessionType(PomodoroSession.TYPE_FOCUS);
        session.setDurationMinutes(durationMinutes != null ? durationMinutes : defaultFocusDuration);
        session.setStartTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        session.setStatus(PomodoroSession.STATUS_IN_PROGRESS);
        session.setWhiteNoise(whiteNoise);
        sessionMapper.insert(session);
        return session;
    }
    
    @Transactional
    public PomodoroSession startBreak(Long userId, boolean isLongBreak) {
        PomodoroSession session = new PomodoroSession();
        session.setUserId(userId);
        session.setSessionType(isLongBreak ? PomodoroSession.TYPE_LONG_BREAK : PomodoroSession.TYPE_SHORT_BREAK);
        session.setDurationMinutes(isLongBreak ? defaultLongBreakDuration : defaultBreakDuration);
        session.setStartTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        session.setStatus(PomodoroSession.STATUS_IN_PROGRESS);
        sessionMapper.insert(session);
        return session;
    }
    
    @Transactional
    public PomodoroSession complete(Long id, Integer actualSeconds) {
        PomodoroSession session = sessionMapper.selectById(id);
        if (session == null) {
            throw new RuntimeException("会话不存在");
        }
        session.setStatus(PomodoroSession.STATUS_COMPLETED);
        session.setEndTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        session.setActualDurationSeconds(actualSeconds);
        sessionMapper.updateById(session);
        return session;
    }
    
    @Transactional
    public PomodoroSession cancel(Long id) {
        PomodoroSession session = sessionMapper.selectById(id);
        if (session == null) {
            throw new RuntimeException("会话不存在");
        }
        session.setStatus(PomodoroSession.STATUS_CANCELLED);
        session.setEndTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        sessionMapper.updateById(session);
        return session;
    }
    
    public BigDecimal getTodayFocusMinutes(Long userId) {
        int seconds = sessionMapper.sumFocusSecondsByUserIdAndDate(userId, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        return BigDecimal.valueOf(seconds).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }
    
    public int getTodayCompletedSessions(Long userId) {
        return sessionMapper.countCompletedSessionsByUserIdAndDate(userId, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
    }
    
    public BigDecimal getFocusMinutesByDate(Long userId, String date) {
        int seconds = sessionMapper.sumFocusSecondsByUserIdAndDate(userId, date);
        return BigDecimal.valueOf(seconds).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }
    
    public int getCompletedSessionsByDate(Long userId, String date) {
        return sessionMapper.countCompletedSessionsByUserIdAndDate(userId, date);
    }
    
    public int getFocusMinutesInRange(Long userId, String start, String end) {
        List<PomodoroSession> sessions = sessionMapper.findByUserIdAndDateRange(userId, start, end);
        return sessions.stream()
            .filter(s -> PomodoroSession.TYPE_FOCUS.equals(s.getSessionType()) && PomodoroSession.STATUS_COMPLETED.equals(s.getStatus()))
            .mapToInt(s -> s.getActualDurationSeconds() != null ? s.getActualDurationSeconds() : 0)
            .sum() / 60;
    }
    
    public PomodoroSettings getSettings() {
        return new PomodoroSettings(defaultFocusDuration, defaultBreakDuration, defaultLongBreakDuration);
    }
    
    public record PomodoroSettings(int focusDuration, int breakDuration, int longBreakDuration) {}
}
