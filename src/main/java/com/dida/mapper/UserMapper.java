package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dida.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Optional;

/**
 * 用户Mapper
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    @Select("SELECT * FROM user WHERE username = #{username} AND deleted = 0")
    Optional<User> findByUsername(@Param("username") String username);
    
    @Select("SELECT * FROM user WHERE wechat_openid = #{wechatOpenid} AND deleted = 0")
    Optional<User> findByWechatOpenid(@Param("wechatOpenid") String wechatOpenid);
    
    @Select("SELECT COUNT(*) > 0 FROM user WHERE username = #{username} AND deleted = 0")
    boolean existsByUsername(@Param("username") String username);
}
