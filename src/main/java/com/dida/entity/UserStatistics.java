package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户统计实体
 * 
 * <p>用户统计表，存储用户每日的统计数据汇总。</p>
 * 
 * <p>表名：user_statistics</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>每日任务完成统计</li>
 *   <li>每日习惯打卡统计</li>
 *   <li>每日专注时长统计</li>
 *   <li>支持历史数据查询和趋势分析</li>
 * </ul>
 * 
 * <p>约束：</p>
 * <ul>
 *   <li>user_id + stat_date 唯一约束</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("user_statistics")
public class UserStatistics {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每条统计记录</p>
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 所属用户ID
     * <p>关联user表的主键ID</p>
     */
    @TableField("user_id")
    private Long userId;
    
    /**
     * 统计日期
     * <p>统计数据的日期，如 2024-01-15</p>
     * <p>与user_id组成唯一约束</p>
     */
    @TableField("stat_date")
    private LocalDate statDate;
    
    /**
     * 当日任务总数
     * <p>当天创建或截止的任务总数</p>
     */
    @TableField("tasks_total")
    private Integer tasksTotal;
    
    /**
     * 当日完成任务数
     * <p>当天完成的任务数量</p>
     */
    @TableField("tasks_completed")
    private Integer tasksCompleted;
    
    /**
     * 当日习惯总数
     * <p>当天需要打卡的习惯总数</p>
     */
    @TableField("habits_total")
    private Integer habitsTotal;
    
    /**
     * 当日已打卡习惯数
     * <p>当天已打卡的习惯数量</p>
     */
    @TableField("habits_checked")
    private Integer habitsChecked;
    
    /**
     * 当日专注分钟数
     * <p>当天累计的专注时长，单位：分钟</p>
     * <p>支持小数，如25.5分钟</p>
     * <p>类型：DECIMAL(10,2)</p>
     */
    @TableField("focus_minutes")
    private BigDecimal focusMinutes;
    
    /**
     * 当日专注次数
     * <p>当天完成的番茄专注次数</p>
     */
    @TableField("focus_sessions")
    private Integer focusSessions;
    
    /**
     * 创建时间
     * <p>统计记录创建时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     * <p>统计记录最后更新时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
