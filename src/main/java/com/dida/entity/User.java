package com.dida.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * 用户实体
 * 
 * <p>用户表，存储系统用户的基本信息，包括登录凭证、个人资料等。</p>
 * 
 * <p>表名：user</p>
 * 
 * <p>主要功能：</p>
 * <ul>
 *   <li>用户登录认证（用户名+密码）</li>
 *   <li>微信登录（通过wechatOpenid）</li>
 *   <li>用户个人资料管理</li>
 * </ul>
 * 
 * @author dida
 * @since 1.0
 */
@Data
@TableName("user")
public class User {
    
    /**
     * 主键ID
     * <p>自增长，唯一标识每个用户</p>
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 用户名
     * <p>用户登录标识，唯一约束，不可重复</p>
     * <p>长度限制：50字符</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private String username;
    
    /**
     * 密码
     * <p>加密存储，使用BCrypt等安全算法</p>
     * <p>长度限制：255字符</p>
     */
    private String password;
    
    /**
     * 昵称
     * <p>用户显示名称，可重复</p>
     * <p>长度限制：100字符</p>
     */
    private String nickname;
    
    /**
     * 头像URL地址
     * <p>用户头像图片的访问地址</p>
     * <p>长度限制：500字符</p>
     */
    private String avatar;
    
    /**
     * 邮箱地址
     * <p>用于邮箱验证和找回密码</p>
     * <p>长度限制：100字符</p>
     */
    private String email;
    
    /**
     * 手机号码
     * <p>用于手机验证和找回密码</p>
     * <p>长度限制：20字符</p>
     */
    private String phone;
    
    @TableField("nav_menu")
    private String navMenu;
    
    /**
     * 微信OpenID
     * <p>微信开放平台唯一标识，用于微信登录</p>
     * <p>长度限制：100字符</p>
     */
    @TableField("wechat_openid")
    private String wechatOpenid;
    
    /**
     * 创建时间
     * <p>用户注册时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT)
    private String createdAt;
    
    /**
     * 更新时间
     * <p>用户信息最后修改时间，自动填充</p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updatedAt;
    
    /**
     * 逻辑删除标识
     * <p>0-未删除，1-已删除</p>
     * <p>使用逻辑删除保留数据，支持数据恢复</p>
     */
    @TableLogic
    private Integer deleted;
}
