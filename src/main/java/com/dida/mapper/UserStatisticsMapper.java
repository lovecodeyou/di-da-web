package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.UserStatistics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 用户统计Mapper
 */
@Mapper
public interface UserStatisticsMapper extends BaseMapper<UserStatistics> {
    
    /**
     * 根据用户ID和日期查询统计
     */
    @Select("SELECT * FROM user_statistics WHERE user_id = #{userId} AND stat_date = #{statDate}")
    Optional<UserStatistics> findByUserIdAndStatDate(@Param("userId") Long userId, @Param("statDate") LocalDate statDate);
    
    /**
     * 根据用户ID查询所有统计
     */
    @Select("SELECT * FROM user_statistics WHERE user_id = #{userId} ORDER BY stat_date DESC")
    List<UserStatistics> findByUserId(@Param("userId") Long userId);
    
    /**
     * 根据用户ID和日期范围查询统计
     */
    @Select("SELECT * FROM user_statistics WHERE user_id = #{userId} AND stat_date BETWEEN #{start} AND #{end} ORDER BY stat_date ASC")
    List<UserStatistics> findByUserIdAndDateRange(@Param("userId") Long userId, @Param("start") LocalDate start, @Param("end") LocalDate end);
}
