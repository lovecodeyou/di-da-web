package com.dida.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 统计Mapper - 复杂查询使用XML
 */
@Mapper
public interface StatisticsMapper {
    
    /**
     * 获取用户习惯统计详情（带关联查询）
     */
    List<Map<String, Object>> getUserHabitStatistics(
        @Param("userId") Long userId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    /**
     * 获取用户专注统计详情（带关联查询）
     */
    List<Map<String, Object>> getUserFocusStatistics(
        @Param("userId") Long userId,
        @Param("startTime") LocalDateTime startTime,
        @Param("endTime") LocalDateTime endTime
    );
    
    /**
     * 获取用户任务完成统计（带关联查询）
     */
    List<Map<String, Object>> getUserTaskStatistics(@Param("userId") Long userId);
    
    /**
     * 获取提醒与关联详情（带关联查询）
     */
    List<Map<String, Object>> getRemindersWithDetails(@Param("userId") Long userId);
}
