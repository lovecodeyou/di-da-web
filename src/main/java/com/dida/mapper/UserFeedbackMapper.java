package com.dida.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dida.entity.UserFeedback;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserFeedbackMapper extends BaseMapper<UserFeedback> {
    
    @Select("SELECT f.*, u.username as username FROM user_feedback f " +
            "LEFT JOIN user u ON f.user_id = u.id " +
            "WHERE f.deleted = 0 " +
            "ORDER BY f.created_at DESC")
    IPage<UserFeedback> selectPageWithUsername(Page<UserFeedback> page);
    
    @Select("SELECT f.*, u.username as username FROM user_feedback f " +
            "LEFT JOIN user u ON f.user_id = u.id " +
            "WHERE f.user_id = #{userId} AND f.deleted = 0 " +
            "ORDER BY f.created_at DESC")
    IPage<UserFeedback> selectPageByUserId(Page<UserFeedback> page, @Param("userId") Long userId);
}
