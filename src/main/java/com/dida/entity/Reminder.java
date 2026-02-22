package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 提醒实体
 * 
 * <p>提醒表，存储用户的各类提醒设置，支持多种提醒类型和方式。</p>
 * 
 * <p>表名：reminder</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>支持任务、习惯、番茄钟关联提醒</li>
 *   <li>支持一次性、重复、艾宾浩斯记忆曲线、位置触发等多种提醒类型</li>
 *   <li>支持系统通知、邮件、微信等多种提醒方式</li>
 *   <li>支持持续提醒直到用户确认</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("reminder")
public class Reminder {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每条提醒</p>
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
     * 关联类型
     * <p>提醒关联的对象类型</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>TASK - 任务</li>
     *   <li>HABIT - 习惯</li>
     *   <li>POMODORO - 番茄钟</li>
     * </ul>
     * 
     * @see #RELATED_TASK
     * @see #RELATED_HABIT
     * @see #RELATED_POMODORO
     */
    @TableField("related_type")
    private String relatedType;
    
    /**
     * 关联对象ID
     * <p>关联对象的主键ID，如task_id、habit_id等</p>
     */
    @TableField("related_id")
    private Long relatedId;
    
    /**
     * 提醒类型
     * <p>提醒的触发方式</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>ONCE - 一次性提醒（默认）</li>
     *   <li>REPEAT - 重复提醒</li>
     *   <li>EBBINGHAUS - 艾宾浩斯记忆曲线提醒</li>
     *   <li>LOCATION - 位置触发提醒</li>
     * </ul>
     * 
     * @see #TYPE_ONCE
     * @see #TYPE_REPEAT
     * @see #TYPE_EBBINGHAUS
     * @see #TYPE_LOCATION
     */
    @TableField("reminder_type")
    private String reminderType;
    
    /**
     * 提醒时间
     * <p>提醒触发的具体时间</p>
     */
    @TableField("reminder_time")
    private LocalDateTime reminderTime;
    
    /**
     * 提前提醒分钟数
     * <p>在关联时间之前提前多少分钟提醒</p>
     * <p>如任务截止时间前30分钟提醒</p>
     */
    @TableField("advance_minutes")
    private Integer advanceMinutes;
    
    /**
     * 重复配置
     * <p>重复提醒的规则配置，JSON格式</p>
     * <p>示例：每周一至周五早上9点提醒 {"cron":"0 9 * * 1-5"}</p>
     * <p>类型：JSON</p>
     */
    @TableField("repeat_config")
    private String repeatConfig;
    
    /**
     * 提醒方式
     * <p>提醒的推送方式</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>NOTIFICATION - 系统通知（默认）</li>
     *   <li>EMAIL - 邮件</li>
     *   <li>WECHAT - 微信</li>
     *   <li>PERSISTENT - 持续提醒</li>
     * </ul>
     * 
     * @see #METHOD_NOTIFICATION
     * @see #METHOD_EMAIL
     * @see #METHOD_WECHAT
     * @see #METHOD_PERSISTENT
     */
    @TableField("reminder_method")
    private String reminderMethod;
    
    /**
     * 位置名称
     * <p>位置触发提醒的位置名称，如"公司"、"家"等</p>
     * <p>长度限制：255字符</p>
     */
    @TableField("location_name")
    private String locationName;
    
    /**
     * 位置纬度
     * <p>位置触发提醒的纬度坐标</p>
     * <p>类型：DECIMAL(10,7)</p>
     */
    @TableField("location_lat")
    private BigDecimal locationLat;
    
    /**
     * 位置经度
     * <p>位置触发提醒的经度坐标</p>
     * <p>类型：DECIMAL(10,7)</p>
     */
    @TableField("location_lng")
    private BigDecimal locationLng;
    
    /**
     * 位置触发半径
     * <p>位置触发提醒的半径范围，单位：米</p>
     * <p>默认值：500米</p>
     */
    @TableField("location_radius")
    private Integer locationRadius;
    
    /**
     * 艾宾浩斯记忆阶段
     * <p>艾宾浩斯记忆曲线的复习阶段</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>1 - 20分钟后复习</li>
     *   <li>2 - 1小时后复习</li>
     *   <li>3 - 9小时后复习</li>
     *   <li>4 - 1天后复习</li>
     *   <li>5 - 2天后复习</li>
     *   <li>6 - 6天后复习</li>
     *   <li>7 - 31天后复习</li>
     * </ul>
     */
    @TableField("ebbinghaus_stage")
    private Integer ebbinghausStage;
    
    /**
     * 艾宾浩斯记忆基准日期
     * <p>艾宾浩斯记忆曲线计算的基准日期</p>
     */
    @TableField("ebbinghaus_base_date")
    private LocalDate ebbinghausBaseDate;
    
    /**
     * 是否持续提醒
     * <p>true-持续提醒直到用户确认，false-单次提醒</p>
     * <p>适用于重要事项，如番茄钟专注结束</p>
     */
    private Integer persistent;
    
    /**
     * 是否激活
     * <p>true-激活中，false-已停用</p>
     */
    private Integer active;
    
    /**
     * 上次触发时间
     * <p>提醒上次被触发的时间</p>
     * <p>用于防止重复触发和统计</p>
     */
    @TableField("last_triggered_at")
    private LocalDateTime lastTriggeredAt;
    
    /**
     * 创建时间
     * <p>提醒创建时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     * <p>提醒信息最后修改时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
    
    // ==================== 关联类型常量 ====================
    
    /** 关联任务 */
    public static final String RELATED_TASK = "TASK";
    /** 关联习惯 */
    public static final String RELATED_HABIT = "HABIT";
    /** 关联番茄钟 */
    public static final String RELATED_POMODORO = "POMODORO";
    
    // ==================== 提醒类型常量 ====================
    
    /** 一次性提醒 */
    public static final String TYPE_ONCE = "ONCE";
    /** 重复提醒 */
    public static final String TYPE_REPEAT = "REPEAT";
    /** 艾宾浩斯记忆曲线提醒 */
    public static final String TYPE_EBBINGHAUS = "EBBINGHAUS";
    /** 位置触发提醒 */
    public static final String TYPE_LOCATION = "LOCATION";
    
    // ==================== 提醒方式常量 ====================
    
    /** 系统通知 */
    public static final String METHOD_NOTIFICATION = "NOTIFICATION";
    /** 邮件提醒 */
    public static final String METHOD_EMAIL = "EMAIL";
    /** 微信提醒 */
    public static final String METHOD_WECHAT = "WECHAT";
    /** 持续提醒 */
    public static final String METHOD_PERSISTENT = "PERSISTENT";
}
