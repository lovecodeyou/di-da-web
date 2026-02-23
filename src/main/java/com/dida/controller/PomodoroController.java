package com.dida.controller;

import com.dida.entity.PomodoroSession;
import com.dida.service.PomodoroService;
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
 * 番茄专注控制器
 */
@Tag(name = "番茄专注", description = "番茄钟相关接口")
@RestController
@RequestMapping("/api/pomodoro")
@RequiredArgsConstructor
public class PomodoroController {
    
    private final PomodoroService pomodoroService;
    
    @Operation(summary = "获取所有专注记录")
    @GetMapping
    public ResponseEntity<List<PomodoroSession>> getAllSessions(@RequestParam Long userId) {
        return ResponseEntity.ok(pomodoroService.findByUserId(userId));
    }
    
    @Operation(summary = "获取今日专注记录")
    @GetMapping("/today")
    public ResponseEntity<List<PomodoroSession>> getTodaySessions(@RequestParam Long userId) {
        return ResponseEntity.ok(pomodoroService.findByDate(userId, new SimpleDateFormat("yyyy-MM-dd").format(new Date())));
    }
    
    @Operation(summary = "获取指定日期专注记录")
    @GetMapping("/date")
    public ResponseEntity<List<PomodoroSession>> getSessionsByDate(
            @RequestParam Long userId,
            @RequestParam String date) {
        return ResponseEntity.ok(pomodoroService.findByDate(userId, date));
    }
    
    @Operation(summary = "获取指定日期专注统计")
    @GetMapping("/stats/date")
    public ResponseEntity<Map<String, Object>> getStatsByDate(
            @RequestParam Long userId,
            @RequestParam String date) {
        Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("focusMinutes", pomodoroService.getFocusMinutesByDate(userId, date));
        stats.put("sessions", pomodoroService.getCompletedSessionsByDate(userId, date));
        return ResponseEntity.ok(stats);
    }
    
    @Operation(summary = "获取单个专注记录")
    @GetMapping("/{id}")
    public ResponseEntity<PomodoroSession> getSession(@PathVariable Long id) {
        return pomodoroService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "开始专注")
    @PostMapping("/start/focus")
    public ResponseEntity<PomodoroSession> startFocus(
            @RequestParam Long userId,
            @RequestBody(required = false) Map<String, Object> body) {
        String taskName = body != null ? (String) body.get("taskName") : null;
        Long taskId = body != null && body.get("taskId") != null ? Long.valueOf(body.get("taskId").toString()) : null;
        Long habitId = body != null && body.get("habitId") != null ? Long.valueOf(body.get("habitId").toString()) : null;
        Integer duration = body != null && body.get("duration") != null ? ((Number) body.get("duration")).intValue() : null;
        String whiteNoise = body != null ? (String) body.get("whiteNoise") : null;
        return ResponseEntity.ok(pomodoroService.startFocus(userId, taskName, taskId, habitId, duration, whiteNoise));
    }
    
    @Operation(summary = "开始休息")
    @PostMapping("/start/break")
    public ResponseEntity<PomodoroSession> startBreak(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "false") boolean longBreak) {
        return ResponseEntity.ok(pomodoroService.startBreak(userId, longBreak));
    }
    
    @Operation(summary = "完成专注")
    @PutMapping("/{id}/complete")
    public ResponseEntity<PomodoroSession> completeSession(
            @PathVariable Long id,
            @RequestParam(required = false) Integer actualSeconds) {
        return ResponseEntity.ok(pomodoroService.complete(id, actualSeconds));
    }
    
    @Operation(summary = "取消专注")
    @PutMapping("/{id}/cancel")
    public ResponseEntity<PomodoroSession> cancelSession(@PathVariable Long id) {
        return ResponseEntity.ok(pomodoroService.cancel(id));
    }
    
    @Operation(summary = "获取今日专注统计")
    @GetMapping("/stats/today")
    public ResponseEntity<Map<String, Object>> getTodayStats(@RequestParam Long userId) {
        Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("focusMinutes", pomodoroService.getTodayFocusMinutes(userId));
        stats.put("sessions", pomodoroService.getTodayCompletedSessions(userId));
        return ResponseEntity.ok(stats);
    }
    
    @Operation(summary = "获取番茄钟设置")
    @GetMapping("/settings")
    public ResponseEntity<PomodoroService.PomodoroSettings> getSettings() {
        return ResponseEntity.ok(pomodoroService.getSettings());
    }
}
