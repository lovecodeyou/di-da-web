package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.HabitCheckin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 习惯打卡记录Mapper
 */
@Mapper
public interface HabitCheckinMapper extends BaseMapper<HabitCheckin> {
    
    /**
     * 根据习惯ID查询打卡记录
     */
    @Select("SELECT * FROM habit_checkin WHERE habit_id = #{habitId} ORDER BY checkin_date DESC")
    List<HabitCheckin> findByHabitId(@Param("habitId") Long habitId);
    
    /**
     * 根据用户ID和日期查询打卡记录
     */
    @Select("SELECT * FROM habit_checkin WHERE user_id = #{userId} AND checkin_date = #{checkinDate}")
    List<HabitCheckin> findByUserIdAndCheckinDate(@Param("userId") Long userId, @Param("checkinDate") LocalDate checkinDate);
    
    /**
     * 根据习惯ID和日期查询打卡记录
     */
    @Select("SELECT * FROM habit_checkin WHERE habit_id = #{habitId} AND checkin_date = #{checkinDate}")
    Optional<HabitCheckin> findByHabitIdAndCheckinDate(@Param("habitId") Long habitId, @Param("checkinDate") LocalDate checkinDate);
    
    /**
     * 根据习惯ID和日期范围查询打卡记录
     */
    @Select("SELECT * FROM habit_checkin WHERE habit_id = #{habitId} AND checkin_date BETWEEN #{start} AND #{end} ORDER BY checkin_date ASC")
    List<HabitCheckin> findByHabitIdAndDateRange(@Param("habitId") Long habitId, @Param("start") LocalDate start, @Param("end") LocalDate end);
    
    /**
     * 根据用户ID和日期范围查询打卡记录
     */
    @Select("SELECT * FROM habit_checkin WHERE user_id = #{userId} AND checkin_date BETWEEN #{start} AND #{end} ORDER BY checkin_date ASC")
    List<HabitCheckin> findByUserIdAndDateRange(@Param("userId") Long userId, @Param("start") LocalDate start, @Param("end") LocalDate end);
    
    /**
     * 检查某天是否已打卡
     */
    @Select("SELECT COUNT(*) > 0 FROM habit_checkin WHERE habit_id = #{habitId} AND checkin_date = #{checkinDate}")
    boolean existsByHabitIdAndCheckinDate(@Param("habitId") Long habitId, @Param("checkinDate") LocalDate checkinDate);
    
    /**
     * 统计习惯打卡次数
     */
    @Select("SELECT COUNT(*) FROM habit_checkin WHERE habit_id = #{habitId}")
    long countByHabitId(@Param("habitId") Long habitId);
}
