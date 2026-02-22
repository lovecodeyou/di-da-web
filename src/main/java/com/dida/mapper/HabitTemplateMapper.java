package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.HabitTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 习惯模板Mapper
 */
@Mapper
public interface HabitTemplateMapper extends BaseMapper<HabitTemplate> {
    
    /**
     * 根据分类查询模板
     */
    @Select("SELECT * FROM habit_template WHERE category = #{category} ORDER BY sort_order ASC")
    List<HabitTemplate> findByCategory(@Param("category") String category);
    
    /**
     * 查询所有模板（按排序）
     */
    @Select("SELECT * FROM habit_template ORDER BY sort_order ASC")
    List<HabitTemplate> findAllOrderBySortOrder();
}
