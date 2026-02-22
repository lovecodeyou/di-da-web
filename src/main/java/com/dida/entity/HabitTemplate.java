package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * 习惯模板实体
 * 
 * <p>习惯模板表，存储系统预置的习惯模板，方便用户快速创建习惯。</p>
 * 
 * <p>表名：habit_template</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>提供预置习惯模板，如"早起"、"运动"、"阅读"等</li>
 *   <li>包含推荐的频率、图标、颜色等设置</li>
 *   <li>提供习惯养成的建议和指导</li>
 * </ul>
 * 
 * <p>使用场景：</p>
 * <ul>
 *   <li>用户创建习惯时可以从模板快速选择</li>
 *   <li>新用户引导时推荐常用习惯</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("habit_template")
public class HabitTemplate {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每个模板</p>
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 模板名称
     * <p>习惯模板的名称，如"早起"、"跑步"、"阅读"等</p>
     * <p>长度限制：100字符，必填</p>
     */
    private String name;
    
    /**
     * 图标标识
     * <p>习惯模板图标的标识符，用于前端显示</p>
     * <p>长度限制：50字符</p>
     */
    private String icon;
    
    /**
     * 颜色值
     * <p>习惯模板的推荐颜色，十六进制格式，如#FF5733</p>
     * <p>长度限制：20字符</p>
     */
    private String color;
    
    /**
     * 模板描述
     * <p>习惯模板的详细描述</p>
     * <p>类型：TEXT，无长度限制</p>
     */
    private String description;
    
    /**
     * 分类
     * <p>习惯模板的分类，便于筛选</p>
     * <p>可选值：</p>
     * <ul>
     *   <li>HEALTH - 健康</li>
     *   <li>LEARNING - 学习</li>
     *   <li>WORK - 工作</li>
     *   <li>LIFE - 生活</li>
     *   <li>EXERCISE - 运动</li>
     * </ul>
     * <p>长度限制：50字符</p>
     */
    private String category;
    
    /**
     * 推荐频率类型
     * <p>模板推荐的打卡频率</p>
     * <p>可选值：DAILY（每日）、WEEKLY（每周）、MONTHLY（每月）、CUSTOM（自定义）</p>
     * <p>长度限制：20字符</p>
     */
    @TableField("frequency_type")
    private String frequencyType;
    
    /**
     * 习惯建议
     * <p>习惯养成的建议和指导</p>
     * <p>类型：TEXT，无长度限制</p>
     */
    private String suggestion;
    
    /**
     * 排序序号
     * <p>模板在列表中的显示顺序，值越小越靠前</p>
     */
    @TableField("sort_order")
    private Integer sortOrder;
}
