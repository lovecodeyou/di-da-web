package com.dida.controller;

import com.dida.entity.Task;
import com.dida.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 任务控制器
 */
@Tag(name = "任务管理", description = "任务相关接口")
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    
    private final TaskService taskService;
    
    @Operation(summary = "获取所有任务")
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam Long userId, @RequestAttribute Long currentUserId) {
        // 验证权限：只能查看自己的任务
        if (!userId.equals(currentUserId)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(taskService.findByUserId(userId));
    }
    
    @Operation(summary = "获取单个任务")
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id, @RequestAttribute Long userId) {
        return taskService.findByIdAndUserId(id, userId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(403).build()); // 403表示无权限，而不是404
    }
    
    @Operation(summary = "根据状态获取任务")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam Long userId, @PathVariable String status, @RequestAttribute Long currentUserId) {
        // 验证权限
        if (!userId.equals(currentUserId)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(taskService.findByUserIdAndStatus(userId, status));
    }
    
    @Operation(summary = "根据日期范围获取任务")
    @GetMapping("/range")
    public ResponseEntity<List<Task>> getTasksByRange(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end,
            @RequestAttribute Long currentUserId) {
        // 验证权限
        if (!userId.equals(currentUserId)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(taskService.findByDueDateRange(userId, start, end));
    }
    
    @Operation(summary = "创建任务")
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task, @RequestAttribute Long userId) {
        // 验证权限：任务必须属于当前用户
        if (!task.getUserId().equals(userId)) {
            return ResponseEntity.status(403).body(Map.of("message", "无权限创建该任务"));
        }
        
        // 数据验证
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "任务标题不能为空"));
        }
        
        if (task.getTitle().length() > 100) {
            return ResponseEntity.badRequest().body(Map.of("message", "任务标题长度不能超过100个字符"));
        }
        
        if (task.getDescription() != null && task.getDescription().length() > 1000) {
            return ResponseEntity.badRequest().body(Map.of("message", "任务描述长度不能超过1000个字符"));
        }
        
        Task createdTask = taskService.create(task);
        return ResponseEntity.ok(createdTask);
    }
    
    @Operation(summary = "更新任务")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id, @RequestBody Task task, @RequestAttribute Long userId) {
        // 验证任务存在且属于当前用户
        Task existingTask = taskService.findById(id).orElse(null);
        if (existingTask == null) {
            return ResponseEntity.notFound().build();
        }
        if (!existingTask.getUserId().equals(userId)) {
            return ResponseEntity.status(403).body(Map.of("message", "无权限更新该任务"));
        }
        
        // 数据验证
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "任务标题不能为空"));
        }
        
        if (task.getTitle().length() > 100) {
            return ResponseEntity.badRequest().body(Map.of("message", "任务标题长度不能超过100个字符"));
        }
        
        if (task.getDescription() != null && task.getDescription().length() > 1000) {
            return ResponseEntity.badRequest().body(Map.of("message", "任务描述长度不能超过1000个字符"));
        }
        
        task.setId(id);
        Task updatedTask = taskService.update(task);
        return ResponseEntity.ok(updatedTask);
    }
    
    @Operation(summary = "完成任务")
    @PutMapping("/{id}/complete")
    public ResponseEntity<?> completeTask(@PathVariable Long id, @RequestAttribute Long userId) {
        // 验证任务存在且属于当前用户
        Task task = taskService.findById(id).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }
        if (!task.getUserId().equals(userId)) {
            return ResponseEntity.status(403).body(Map.of("message", "无权限操作该任务"));
        }
        
        Task completedTask = taskService.complete(id);
        return ResponseEntity.ok(completedTask);
    }
    
    @Operation(summary = "删除任务")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id, @RequestAttribute Long userId) {
        // 验证任务存在且属于当前用户
        Task task = taskService.findById(id).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }
        if (!task.getUserId().equals(userId)) {
            return ResponseEntity.status(403).body(Map.of("message", "无权限删除该任务"));
        }
        
        taskService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "获取任务统计")
    @GetMapping("/stats")
    public ResponseEntity<?> getTaskStats(@RequestParam Long userId, @RequestAttribute Long currentUserId) {
        // 验证权限
        if (!userId.equals(currentUserId)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(Map.of(
            "total", taskService.countByStatus(userId, Task.STATUS_PENDING) + 
                     taskService.countByStatus(userId, Task.STATUS_IN_PROGRESS) +
                     taskService.countByStatus(userId, Task.STATUS_COMPLETED),
            "pending", taskService.countByStatus(userId, Task.STATUS_PENDING),
            "inProgress", taskService.countByStatus(userId, Task.STATUS_IN_PROGRESS),
            "completed", taskService.countByStatus(userId, Task.STATUS_COMPLETED),
            "overdue", taskService.countOverdue(userId)
        ));
    }
}
