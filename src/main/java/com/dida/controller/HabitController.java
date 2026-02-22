package com.dida.controller;

import com.dida.entity.Habit;
import com.dida.entity.HabitCheckin;
import com.dida.entity.HabitTemplate;
import com.dida.service.HabitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 习惯控制器
 */
@Tag(name = "习惯管理", description = "习惯打卡相关接口")
@RestController
@RequestMapping("/api/habits")
@RequiredArgsConstructor
public class HabitController {
    
    private final HabitService habitService;
    
    @Operation(summary = "获取所有习惯")
    @GetMapping
    public ResponseEntity<List<Habit>> getAllHabits(@RequestParam Long userId) {
        return ResponseEntity.ok(habitService.findByUserId(userId));
    }
    
    @Operation(summary = "获取活跃习惯")
    @GetMapping("/active")
    public ResponseEntity<List<Habit>> getActiveHabits(@RequestParam Long userId) {
        return ResponseEntity.ok(habitService.findActiveByUserId(userId));
    }
    
    @Operation(summary = "获取单个习惯")
    @GetMapping("/{id}")
    public ResponseEntity<Habit> getHabit(@PathVariable Long id) {
        return habitService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "创建习惯")
    @PostMapping
    public ResponseEntity<Habit> createHabit(@RequestBody Habit habit) {
        return ResponseEntity.ok(habitService.create(habit));
    }
    
    @Operation(summary = "从模板创建习惯")
    @PostMapping("/from-template/{templateId}")
    public ResponseEntity<Habit> createFromTemplate(@PathVariable Long templateId, @RequestParam Long userId) {
        return ResponseEntity.ok(habitService.createFromTemplate(templateId, userId));
    }
    
    @Operation(summary = "更新习惯")
    @PutMapping("/{id}")
    public ResponseEntity<Habit> updateHabit(@PathVariable Long id, @RequestBody Habit habit) {
        habit.setId(id);
        return ResponseEntity.ok(habitService.update(habit));
    }
    
    @Operation(summary = "删除习惯")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHabit(@PathVariable Long id) {
        habitService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "习惯打卡")
    @PostMapping("/{id}/checkin")
    public ResponseEntity<HabitCheckin> checkin(
            @PathVariable Long id,
            @RequestParam Long userId,
            @RequestBody(required = false) Map<String, String> body) {
        String note = body != null ? body.get("note") : null;
        String mood = body != null ? body.get("mood") : null;
        return ResponseEntity.ok(habitService.checkin(id, userId, note, mood));
    }
    
    @Operation(summary = "获取打卡历史")
    @GetMapping("/{id}/history")
    public ResponseEntity<List<HabitCheckin>> getCheckinHistory(
            @PathVariable Long id,
            @RequestParam String start,
            @RequestParam String end) {
        return ResponseEntity.ok(habitService.getCheckinHistory(id, start, end));
    }
    
    @Operation(summary = "获取今日打卡")
    @GetMapping("/checkins/today")
    public ResponseEntity<List<HabitCheckin>> getTodayCheckins(@RequestParam Long userId) {
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        return ResponseEntity.ok(habitService.getUserCheckins(userId, today));
    }
    
    @Operation(summary = "获取日期范围打卡")
    @GetMapping("/checkins/range")
    public ResponseEntity<List<HabitCheckin>> getCheckinsByRange(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end) {
        return ResponseEntity.ok(habitService.getUserCheckins(userId, start, end));
    }
    
    @Operation(summary = "获取所有习惯模板")
    @GetMapping("/templates")
    public ResponseEntity<List<HabitTemplate>> getAllTemplates() {
        return ResponseEntity.ok(habitService.getAllTemplates());
    }
    
    @Operation(summary = "按分类获取习惯模板")
    @GetMapping("/templates/category/{category}")
    public ResponseEntity<List<HabitTemplate>> getTemplatesByCategory(@PathVariable String category) {
        return ResponseEntity.ok(habitService.getTemplatesByCategory(category));
    }
}
