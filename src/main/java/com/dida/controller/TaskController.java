package com.dida.controller;

import com.dida.entity.Task;
import com.dida.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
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
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam Long userId) {
        return ResponseEntity.ok(taskService.findByUserId(userId));
    }
    
    @Operation(summary = "获取单个任务")
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        return taskService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "根据状态获取任务")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam Long userId, @PathVariable String status) {
        return ResponseEntity.ok(taskService.findByUserIdAndStatus(userId, status));
    }
    
    @Operation(summary = "根据日期范围获取任务")
    @GetMapping("/range")
    public ResponseEntity<List<Task>> getTasksByRange(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end) {
        LocalDateTime startTime = LocalDateTime.parse(start);
        LocalDateTime endTime = LocalDateTime.parse(end);
        return ResponseEntity.ok(taskService.findByDueDateRange(userId, startTime, endTime));
    }
    
    @Operation(summary = "创建任务")
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.create(task));
    }
    
    @Operation(summary = "更新任务")
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
        task.setId(id);
        return ResponseEntity.ok(taskService.update(task));
    }
    
    @Operation(summary = "完成任务")
    @PutMapping("/{id}/complete")
    public ResponseEntity<Task> completeTask(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.complete(id));
    }
    
    @Operation(summary = "删除任务")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "获取任务统计")
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getTaskStats(@RequestParam Long userId) {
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
