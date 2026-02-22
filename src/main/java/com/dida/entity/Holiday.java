package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * 节假日实体
 * 
 * <p>节假日表，存储中国节假日信息。</p>
 * 
 * <p>表名：holiday</p>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("holiday")
public class Holiday {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每个节假日</p>
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 节假日日期
     * <p>格式：yyyy-MM-dd</p>
     */
    private String date;
    
    /**
     * 节假日名称
     */
    private String name;
    
    /**
     * 节假日类型
     * <p>1-法定节假日，2-调休</p>
     */
    private Integer type;
    
    /**
     * 年份
     */
    private Integer year;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private String createdAt;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updatedAt;
    
    /**
     * 逻辑删除标识
     */
    @TableLogic
    private Integer deleted;
}