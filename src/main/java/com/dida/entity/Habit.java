package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 习惯实体
 * 
 * <p>习惯表，存储用户的习惯养成计划，支持打卡统计和连续天数追踪。</p>
 * 
 * <p>表名：habit</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>习惯创建和管理</li>
 *   <li>打卡频率设置（每日、每周、每月、自定义）</li>
 *   <li>连续打卡天数统计</li>
 *   <li>习惯目标天数设置</li>
 *   <li>习惯提醒设置</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("habit")
public class Habit {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每个习惯</p>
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
     * 习惯名称
     * <p>习惯的简短描述，如"早起"、"跑步"等</p>
     * <p>长度限制：100字符，必填</p>
     */
    private String name;
    
    /**
     * 图标标识
     * <p>习惯图标的标识符，用于前端显示</p>
     * <p>长度限制：50字符</p>
     */
    private String icon;
    
    /**
     * 颜色值
     * <p>习惯卡片的颜色，十六进制格式，如#FF5733</p>
     * <p>长度限制：20字符</p>
     */
    private String color;
    
    /**
     * 习惯描述
     * <p>习惯的详细说明</p>
     * <p>类型：TEXT，无长度限制</p>
     */
    private String description;
    
    /**
     * 频率类型
     * <p>习惯打卡的频率</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>DAILY - 每日（默认）</li>
     *   <li>WEEKLY - 每周</li>
     *   <li>MONTHLY - 每月</li>
     *   <li>CUSTOM - 自定义</li>
     * </ul>
     * 
     * @see #FREQUENCY_DAILY
     * @see #FREQUENCY_WEEKLY
     * @see #FREQUENCY_MONTHLY
     * @see #FREQUENCY_CUSTOM
     */
    @TableField("frequency_type")
    private String frequencyType;
    
    /**
     * 频率配置
     * <p>自定义打卡规则的JSON配置</p>
     * <p>示例：每周一、三、五打卡则配置为 {"days":[1,3,5]}</p>
     * <p>类型：JSON</p>
     */
    @TableField("frequency_config")
    private String frequencyConfig;
    
    /**
     * 提醒时间
     * <p>每日提醒的时间点，如 08:00</p>
     * <p>类型：TIME</p>
     */
    @TableField("reminder_time")
    private LocalTime reminderTime;
    
    /**
     * 目标天数
     * <p>习惯养成的目标天数，默认21天</p>
     * <p>基于21天习惯养成理论</p>
     */
    @TableField("target_days")
    private Integer targetDays;
    
    /**
     * 当前连续打卡天数
     * <p>当前连续打卡的天数，断签后重置为0</p>
     */
    @TableField("current_streak")
    private Integer currentStreak;
    
    /**
     * 历史最长连续打卡天数
     * <p>历史记录中最长的连续打卡天数</p>
     */
    @TableField("longest_streak")
    private Integer longestStreak;
    
    /**
     * 累计打卡次数
     * <p>习惯创建以来的总打卡次数</p>
     */
    @TableField("total_checkins")
    private Integer totalCheckins;
    
    /**
     * 开始日期
     * <p>习惯开始执行的日期，必填</p>
     */
    @TableField("start_date")
    private LocalDate startDate;
    
    /**
     * 结束日期
     * <p>习惯计划结束的日期，可选</p>
     */
    @TableField("end_date")
    private LocalDate endDate;
    
    /**
     * 是否激活
     * <p>true-激活中，false-已停用</p>
     * <p>停用后不再出现在打卡列表中</p>
     */
    private Integer active;
    
    /**
     * 排序序号
     * <p>习惯在列表中的显示顺序，值越小越靠前</p>
     */
    @TableField("sort_order")
    private Integer sortOrder;
    
    /**
     * 创建时间
     * <p>习惯创建时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     * <p>习惯信息最后修改时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
    
    /**
     * 逻辑删除标识
     * <p>0-未删除，1-已删除</p>
     */
    @TableLogic
    private Integer deleted;
    
    // ==================== 频率类型常量 ====================
    
    /** 每日频率（默认） */
    public static final String FREQUENCY_DAILY = "DAILY";
    /** 每周频率 */
    public static final String FREQUENCY_WEEKLY = "WEEKLY";
    /** 每月频率 */
    public static final String FREQUENCY_MONTHLY = "MONTHLY";
    /** 自定义频率 */
    public static final String FREQUENCY_CUSTOM = "CUSTOM";
}
