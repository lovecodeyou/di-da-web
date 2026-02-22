package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.Habit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 习惯Mapper
 */
@Mapper
public interface HabitMapper extends BaseMapper<Habit> {
    
    /**
     * 根据用户ID查询活跃习惯
     */
    @Select("SELECT * FROM habit WHERE user_id = #{userId} AND active = 1 AND deleted = 0 ORDER BY sort_order ASC")
    List<Habit> findActiveByUserId(@Param("userId") Long userId);
    
    /**
     * 根据用户ID查询所有习惯
     */
    @Select("SELECT * FROM habit WHERE user_id = #{userId} AND deleted = 0 ORDER BY sort_order ASC")
    List<Habit> findByUserId(@Param("userId") Long userId);
    
    /**
     * 统计用户活跃习惯数量
     */
    @Select("SELECT COUNT(*) FROM habit WHERE user_id = #{userId} AND active = 1 AND deleted = 0")
    long countActiveHabits(@Param("userId") Long userId);
}
