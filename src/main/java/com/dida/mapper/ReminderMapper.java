package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.Reminder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提醒Mapper
 */
@Mapper
public interface ReminderMapper extends BaseMapper<Reminder> {
    
    /**
     * 查询用户活跃提醒
     */
    @Select("SELECT * FROM reminder WHERE user_id = #{userId} AND active = 1")
    List<Reminder> findActiveByUserId(@Param("userId") Long userId);
    
    /**
     * 根据关联类型和ID查询提醒
     */
    @Select("SELECT * FROM reminder WHERE related_type = #{relatedType} AND related_id = #{relatedId}")
    List<Reminder> findByRelatedTypeAndRelatedId(@Param("relatedType") String relatedType, @Param("relatedId") Long relatedId);
    
    /**
     * 查询时间段内的活跃提醒
     */
    @Select("SELECT * FROM reminder WHERE active = 1 AND reminder_time BETWEEN #{start} AND #{end} ORDER BY reminder_time ASC")
    List<Reminder> findActiveRemindersBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
    
    /**
     * 查询需要触发的持续提醒
     */
    @Select("SELECT * FROM reminder WHERE active = 1 AND persistent = 1 AND reminder_time <= #{now} AND (last_triggered_at IS NULL OR last_triggered_at < #{threshold})")
    List<Reminder> findPersistentRemindersToTrigger(@Param("now") LocalDateTime now, @Param("threshold") LocalDateTime threshold);
}
