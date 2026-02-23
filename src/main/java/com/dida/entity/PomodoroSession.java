package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * 番茄专注记录实体
 * 
 * <p>番茄专注记录表，存储用户的番茄钟专注记录。</p>
 * 
 * <p>表名：pomodoro_session</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>记录每次专注/休息的时间</li>
 *   <li>统计用户的专注时长和次数</li>
 *   <li>支持关联任务或手动输入任务名</li>
 *   <li>支持白噪音记录</li>
 * </ul>
 * 
 * <p>番茄钟工作法：</p>
 * <ul>
 *   <li>专注：25分钟（可自定义）</li>
 *   <li>短休息：5分钟</li>
 *   <li>长休息：每4个番茄后休息15-30分钟</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("pomodoro_session")
public class PomodoroSession {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每条专注记录</p>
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
     * 关联任务ID
     * <p>关联task表的主键ID，可选</p>
     * <p>专注可以关联已有任务，也可以独立进行</p>
     */
    @TableField("task_id")
    private Long taskId;
    
    /**
     * 关联习惯ID
     * <p>关联habit表的主键ID，可选</p>
     * <p>专注可以关联习惯，实现习惯与专注的联动</p>
     */
    @TableField("habit_id")
    private Long habitId;
    
    /**
     * 任务名称
     * <p>专注时输入的任务名称，不一定要关联已有任务</p>
     * <p>长度限制：255字符</p>
     */
    @TableField("task_name")
    private String taskName;
    
    /**
     * 会话类型
     * <p>本次会话的类型</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>FOCUS - 专注（默认）</li>
     *   <li>SHORT_BREAK - 短休息</li>
     *   <li>LONG_BREAK - 长休息</li>
     * </ul>
     * 
     * @see #TYPE_FOCUS
     * @see #TYPE_SHORT_BREAK
     * @see #TYPE_LONG_BREAK
     */
    @TableField("session_type")
    private String sessionType;
    
    /**
     * 计划时长（分钟）
     * <p>本次专注或休息的计划时长，单位：分钟</p>
     * <p>支持小数输入，如0.1分钟=6秒，方便测试</p>
     */
    @TableField("duration_minutes")
    private Integer durationMinutes;
    
    /**
     * 实际时长（秒）
     * <p>本次专注或休息的实际时长，单位：秒</p>
     * <p>可能因为提前结束或超时而与计划时长不同</p>
     */
    @TableField("actual_duration_seconds")
    private Integer actualDurationSeconds;
    
    /**
     * 开始时间
     * <p>本次会话开始的时间，必填</p>
     */
    @TableField("start_time")
    private String startTime;
    
    /**
     * 结束时间
     * <p>本次会话结束的时间</p>
     * <p>进行中的会话此字段为空</p>
     */
    @TableField("end_time")
    private String endTime;
    
    /**
     * 状态
     * <p>本次会话的当前状态</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>IN_PROGRESS - 进行中（默认）</li>
     *   <li>COMPLETED - 已完成</li>
     *   <li>CANCELLED - 已取消</li>
     * </ul>
     * 
     * @see #STATUS_IN_PROGRESS
     * @see #STATUS_COMPLETED
     * @see #STATUS_CANCELLED
     */
    private String status;
    
    /**
     * 白噪音类型
     * <p>专注时播放的白噪音类型</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>RAIN - 雨声</li>
     *   <li>FOREST - 森林</li>
     *   <li>CAFE - 咖啡厅</li>
     *   <li>WAVE - 海浪</li>
     *   <li>FIRE - 炉火</li>
     * </ul>
     * <p>长度限制：50字符</p>
     */
    @TableField("white_noise")
    private String whiteNoise;
    
    /**
     * 专注备注
     * <p>专注结束后的备注信息</p>
     * <p>类型：TEXT，无长度限制</p>
     */
    private String note;
    
    /**
     * 创建时间
     * <p>记录创建时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private String createdAt;
    
    // ==================== 会话类型常量 ====================
    
    /** 专注类型 */
    public static final String TYPE_FOCUS = "FOCUS";
    /** 短休息类型 */
    public static final String TYPE_SHORT_BREAK = "SHORT_BREAK";
    /** 长休息类型 */
    public static final String TYPE_LONG_BREAK = "LONG_BREAK";
    
    // ==================== 状态常量 ====================
    
    /** 进行中状态（默认） */
    public static final String STATUS_IN_PROGRESS = "IN_PROGRESS";
    /** 已完成状态 */
    public static final String STATUS_COMPLETED = "COMPLETED";
    /** 已取消状态 */
    public static final String STATUS_CANCELLED = "CANCELLED";
}
