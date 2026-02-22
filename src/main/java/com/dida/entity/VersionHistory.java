package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("version_history")
public class VersionHistory {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String version;
    
    private String releaseDate;
    
    private String title;
    
    private String content;
    
    private Integer type;
    
    private Integer status;
    
    @TableField(fill = FieldFill.INSERT)
    private String createdAt;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updatedAt;
    
    @TableLogic
    private Integer deleted;
}
