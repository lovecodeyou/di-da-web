package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 任务Mapper
 */
@Mapper
public interface TaskMapper extends BaseMapper<Task> {
    
    /**
     * 根据用户ID和状态查询任务
     */
    @Select("SELECT * FROM task WHERE user_id = #{userId} AND status = #{status} AND deleted = 0 ORDER BY due_date ASC")
    List<Task> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") String status);
    
    /**
     * 根据用户ID查询所有任务
     */
    @Select("SELECT * FROM task WHERE user_id = #{userId} AND deleted = 0 ORDER BY due_date ASC")
    List<Task> findByUserId(@Param("userId") Long userId);
    
    /**
     * 根据用户ID和日期范围查询任务
     */
    @Select("SELECT * FROM task WHERE user_id = #{userId} AND due_date BETWEEN #{start} AND #{end} AND deleted = 0 ORDER BY due_date ASC")
    List<Task> findByUserIdAndDueDateBetween(@Param("userId") Long userId, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
    
    /**
     * 统计用户某状态的任务数量
     */
    @Select("SELECT COUNT(*) FROM task WHERE user_id = #{userId} AND status = #{status} AND deleted = 0")
    long countByUserIdAndStatus(@Param("userId") Long userId, @Param("status") String status);
    
    /**
     * 统计用户逾期任务数量
     */
    @Select("SELECT COUNT(*) FROM task WHERE user_id = #{userId} AND due_date < #{now} AND status = 'PENDING' AND deleted = 0")
    long countOverdueTasks(@Param("userId") Long userId, @Param("now") LocalDateTime now);
}
