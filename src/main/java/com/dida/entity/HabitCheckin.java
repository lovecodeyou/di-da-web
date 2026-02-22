package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 习惯打卡记录实体
 * 
 * <p>习惯打卡记录表，存储用户习惯的每日打卡记录。</p>
 * 
 * <p>表名：habit_checkin</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>记录每日打卡时间</li>
 *   <li>支持打卡备注和心情记录</li>
 *   <li>同一习惯每天只能打卡一次（唯一约束）</li>
 * </ul>
 * 
 * <p>约束：</p>
 * <ul>
 *   <li>habit_id + checkin_date 唯一约束</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("habit_checkin")
public class HabitCheckin {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每条打卡记录</p>
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 关联习惯ID
     * <p>关联habit表的主键ID，必填</p>
     */
    @TableField("habit_id")
    private Long habitId;
    
    /**
     * 所属用户ID
     * <p>关联user表的主键ID，便于快速查询用户打卡记录</p>
     */
    @TableField("user_id")
    private Long userId;
    
    /**
     * 打卡日期
     * <p>打卡的日期，如 2024-01-15</p>
     * <p>与habit_id组成唯一约束，同一习惯每天只能打卡一次</p>
     */
    @TableField("checkin_date")
    private LocalDate checkinDate;
    
    /**
     * 打卡时间
     * <p>打卡的具体时间，如 2024-01-15 08:30:00</p>
     */
    @TableField("checkin_time")
    private LocalDateTime checkinTime;
    
    /**
     * 打卡备注
     * <p>打卡时添加的备注信息</p>
     * <p>类型：TEXT，无长度限制</p>
     */
    private String note;
    
    /**
     * 心情
     * <p>打卡时的心情状态</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>HAPPY - 开心</li>
     *   <li>NORMAL - 一般</li>
     *   <li>TIRED - 疲惫</li>
     *   <li>SATISFIED - 满足</li>
     * </ul>
     * <p>长度限制：20字符</p>
     */
    private String mood;
    
    /**
     * 创建时间
     * <p>打卡记录创建时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
