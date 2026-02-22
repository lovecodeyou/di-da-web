package com.dida.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dida.entity.UserFeedback;
import com.dida.mapper.UserFeedbackMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserFeedbackService {
    
    private final UserFeedbackMapper userFeedbackMapper;
    
    public IPage<UserFeedback> getPage(int page, int size) {
        return userFeedbackMapper.selectPageWithUsername(new Page<>(page, size));
    }
    
    public IPage<UserFeedback> getPageByUserId(Long userId, int page, int size) {
        return userFeedbackMapper.selectPageByUserId(new Page<>(page, size), userId);
    }
    
    public List<UserFeedback> getByUserId(Long userId) {
        LambdaQueryWrapper<UserFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFeedback::getUserId, userId)
               .orderByDesc(UserFeedback::getCreatedAt);
        return userFeedbackMapper.selectList(wrapper);
    }
    
    public UserFeedback getById(Long id) {
        return userFeedbackMapper.selectById(id);
    }
    
    public boolean addFeedback(UserFeedback feedback) {
        return userFeedbackMapper.insert(feedback) > 0;
    }
    
    public boolean updateFeedback(UserFeedback feedback) {
        return userFeedbackMapper.updateById(feedback) > 0;
    }
    
    public boolean replyFeedback(Long id, String reply) {
        UserFeedback feedback = userFeedbackMapper.selectById(id);
        if (feedback != null) {
            feedback.setReply(reply);
            feedback.setStatus(2);
            return userFeedbackMapper.updateById(feedback) > 0;
        }
        return false;
    }
    
    public boolean deleteFeedback(Long id) {
        return userFeedbackMapper.deleteById(id) > 0;
    }
}
