package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.PomodoroSession;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 番茄专注记录Mapper
 */
@Mapper
public interface PomodoroSessionMapper extends BaseMapper<PomodoroSession> {
    
    /**
     * 根据用户ID查询所有记录
     */
    @Select("SELECT * FROM pomodoro_session WHERE user_id = #{userId} ORDER BY start_time DESC")
    List<PomodoroSession> findByUserId(@Param("userId") Long userId);
    
    /**
     * 根据用户ID和日期查询记录
     */
    @Select("SELECT * FROM pomodoro_session WHERE user_id = #{userId} AND DATE(start_time) = #{date} ORDER BY start_time DESC")
    List<PomodoroSession> findByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
    
    /**
     * 根据用户ID和日期范围查询记录
     */
    @Select("SELECT * FROM pomodoro_session WHERE user_id = #{userId} AND start_time BETWEEN #{start} AND #{end} ORDER BY start_time DESC")
    List<PomodoroSession> findByUserIdAndDateRange(@Param("userId") Long userId, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
    
    /**
     * 统计某天专注时长（秒）
     */
    @Select("SELECT COALESCE(SUM(actual_duration_seconds), 0) FROM pomodoro_session WHERE user_id = #{userId} AND session_type = 'FOCUS' AND status = 'COMPLETED' AND DATE(start_time) = #{date}")
    int sumFocusSecondsByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
    
    /**
     * 统计某天完成番茄数
     */
    @Select("SELECT COUNT(*) FROM pomodoro_session WHERE user_id = #{userId} AND session_type = 'FOCUS' AND status = 'COMPLETED' AND DATE(start_time) = #{date}")
    int countCompletedSessionsByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}
