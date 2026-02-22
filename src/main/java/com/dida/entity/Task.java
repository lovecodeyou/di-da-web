package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 任务实体
 * 
 * <p>任务表，存储用户的待办任务信息，支持优先级、状态管理。</p>
 * 
 * <p>表名：task</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>任务创建和管理</li>
 *   <li>任务优先级设置（低、普通、高、紧急）</li>
 *   <li>任务状态流转（待办→进行中→已完成/已取消）</li>
 *   <li>任务截止日期设置</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName(value = "task", autoResultMap = true)
public class Task {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每个任务</p>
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
     * 任务标题
     * <p>任务简短描述，必填</p>
     * <p>长度限制：255字符</p>
     */
    private String title;
    
    /**
     * 任务详细描述
     * <p>任务的详细说明，可选</p>
     * <p>类型：TEXT，无长度限制</p>
     */
    private String description;
    
    /**
     * 优先级
     * <p>任务优先级，影响排序和提醒</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>LOW - 低优先级</li>
     *   <li>NORMAL - 普通优先级（默认）</li>
     *   <li>HIGH - 高优先级</li>
     *   <li>URGENT - 紧急</li>
     * </ul>
     * 
     * @see #PRIORITY_LOW
     * @see #PRIORITY_NORMAL
     * @see #PRIORITY_HIGH
     * @see #PRIORITY_URGENT
     */
    private String priority;
    
    /**
     * 状态
     * <p>任务当前状态</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>PENDING - 待办（默认）</li>
     *   <li>IN_PROGRESS - 进行中</li>
     *   <li>COMPLETED - 已完成</li>
     *   <li>CANCELLED - 已取消</li>
     * </ul>
     * 
     * @see #STATUS_PENDING
     * @see #STATUS_IN_PROGRESS
     * @see #STATUS_COMPLETED
     * @see #STATUS_CANCELLED
     */
    private String status;
    
    /**
     * 截止日期时间
     * <p>任务需要完成的最后期限</p>
     */
    @TableField("due_date")
    private LocalDateTime dueDate;
    
    /**
     * 完成时间
     * <p>任务标记为完成的时间</p>
     */
    @TableField("completed_at")
    private LocalDateTime completedAt;
    
    /**
     * 创建时间
     * <p>任务创建时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     * <p>任务信息最后修改时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
    
    /**
     * 逻辑删除标识
     * <p>0-未删除，1-已删除</p>
     */
    @TableLogic
    private Integer deleted;
    
    // ==================== 优先级常量 ====================
    
    /** 低优先级 */
    public static final String PRIORITY_LOW = "LOW";
    /** 普通优先级（默认） */
    public static final String PRIORITY_NORMAL = "NORMAL";
    /** 高优先级 */
    public static final String PRIORITY_HIGH = "HIGH";
    /** 紧急 */
    public static final String PRIORITY_URGENT = "URGENT";
    
    // ==================== 状态常量 ====================
    
    /** 待办状态（默认） */
    public static final String STATUS_PENDING = "PENDING";
    /** 进行中状态 */
    public static final String STATUS_IN_PROGRESS = "IN_PROGRESS";
    /** 已完成状态 */
    public static final String STATUS_COMPLETED = "COMPLETED";
    /** 已取消状态 */
    public static final String STATUS_CANCELLED = "CANCELLED";
}
