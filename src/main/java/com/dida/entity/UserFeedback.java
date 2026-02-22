package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("user_feedback")
public class UserFeedback {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long userId;
    
    private String username;
    
    private String title;
    
    private String content;
    
    private String contact;
    
    private Integer type;
    
    private Integer priority;
    
    private Integer status;
    
    private String reply;
    
    private String replyAt;
    
    @TableField(fill = FieldFill.INSERT)
    private String createdAt;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updatedAt;
    
    @TableLogic
    private Integer deleted;
}
