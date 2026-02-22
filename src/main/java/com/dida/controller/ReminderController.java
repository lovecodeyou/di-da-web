package com.dida.controller;

import com.dida.entity.Reminder;
import com.dida.service.ReminderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 提醒控制器
 */
@Tag(name = "提醒管理", description = "提醒相关接口")
@RestController
@RequestMapping("/api/reminders")
@RequiredArgsConstructor
public class ReminderController {
    
    private final ReminderService reminderService;
    
    @Operation(summary = "获取所有提醒")
    @GetMapping
    public ResponseEntity<List<Reminder>> getAllReminders(@RequestParam Long userId) {
        return ResponseEntity.ok(reminderService.findByUserId(userId));
    }
    
    @Operation(summary = "获取单个提醒")
    @GetMapping("/{id}")
    public ResponseEntity<Reminder> getReminder(@PathVariable Long id) {
        return reminderService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "创建提醒")
    @PostMapping
    public ResponseEntity<Reminder> createReminder(@RequestBody Reminder reminder) {
        return ResponseEntity.ok(reminderService.create(reminder));
    }
    
    @Operation(summary = "创建任务提醒")
    @PostMapping("/task")
    public ResponseEntity<Reminder> createTaskReminder(
            @RequestParam Long userId,
            @RequestParam Long taskId,
            @RequestParam String reminderTime,
            @RequestParam(required = false) Integer advanceMinutes,
            @RequestParam(defaultValue = "false") boolean persistent) {
        LocalDateTime time = LocalDateTime.parse(reminderTime);
        return ResponseEntity.ok(reminderService.createTaskReminder(userId, taskId, time, advanceMinutes, persistent));
    }
    
    @Operation(summary = "创建艾宾浩斯提醒")
    @PostMapping("/ebbinghaus")
    public ResponseEntity<Reminder> createEbbinghausReminder(
            @RequestParam Long userId,
            @RequestParam String relatedType,
            @RequestParam Long relatedId,
            @RequestParam String baseDate) {
        LocalDate date = LocalDate.parse(baseDate);
        return ResponseEntity.ok(reminderService.createEbbinghausReminder(userId, relatedType, relatedId, date));
    }
    
    @Operation(summary = "更新提醒")
    @PutMapping("/{id}")
    public ResponseEntity<Reminder> updateReminder(@PathVariable Long id, @RequestBody Reminder reminder) {
        reminder.setId(id);
        return ResponseEntity.ok(reminderService.update(reminder));
    }
    
    @Operation(summary = "删除提醒")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReminder(@PathVariable Long id) {
        reminderService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "获取艾宾浩斯间隔")
    @GetMapping("/ebbinghaus/intervals")
    public ResponseEntity<int[]> getEbbinghausIntervals() {
        return ResponseEntity.ok(reminderService.getEbbinghausIntervals());
    }
}
