package com.dida.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dida.entity.Task;
import com.dida.mapper.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 任务服务
 */
@Service
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskMapper taskMapper;
    
    public List<Task> findByUserId(Long userId) {
        return taskMapper.findByUserId(userId);
    }
    
    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(taskMapper.selectById(id));
    }
    
    public Optional<Task> findByIdAndUserId(Long id, Long userId) {
        Task task = taskMapper.selectById(id);
        if (task != null && task.getUserId().equals(userId)) {
            return Optional.of(task);
        }
        return Optional.empty();
    }
    
    public List<Task> findByUserIdAndStatus(Long userId, String status) {
        return taskMapper.findByUserIdAndStatus(userId, status);
    }
    
    @Transactional
    public Task create(Task task) {
        if (StrUtil.isBlank(task.getStatus())) {
            task.setStatus(Task.STATUS_PENDING);
        }
        if (StrUtil.isBlank(task.getPriority())) {
            task.setPriority(Task.PRIORITY_NORMAL);
        }
        taskMapper.insert(task);
        return task;
    }
    
    @Transactional
    public Task update(Task task) {
        taskMapper.updateById(task);
        return task;
    }
    
    @Transactional
    public void delete(Long id) {
        taskMapper.deleteById(id);
    }
    
    @Transactional
    public Task complete(Long id) {
        Task task = taskMapper.selectById(id);
        if (task == null) {
            throw new RuntimeException("任务不存在");
        }
        task.setStatus(Task.STATUS_COMPLETED);
        task.setCompletedAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        taskMapper.updateById(task);
        return task;
    }
    
    public List<Task> findByDueDateRange(Long userId, String start, String end) {
        return taskMapper.findByUserIdAndDueDateBetween(userId, start, end);
    }
    
    public long countByStatus(Long userId, String status) {
        return taskMapper.countByUserIdAndStatus(userId, status);
    }
    
    public long countOverdue(Long userId) {
        return taskMapper.countOverdueTasks(userId, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
    }
}
