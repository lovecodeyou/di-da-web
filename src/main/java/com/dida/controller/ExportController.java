package com.dida.controller;

import com.dida.service.ExportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 数据导出控制器
 */
@Tag(name = "数据导出", description = "导出相关接口")
@RestController
@RequestMapping("/api/export")
@RequiredArgsConstructor
public class ExportController {
    
    private final ExportService exportService;
    
    @Operation(summary = "导出习惯列表")
    @GetMapping("/habits")
    public ResponseEntity<byte[]> exportHabits(@RequestParam Long userId) {
        try {
            byte[] data = exportService.exportHabits(userId);
            String filename = "habits_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".xlsx";
            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @Operation(summary = "导出打卡记录")
    @GetMapping("/checkins")
    public ResponseEntity<byte[]> exportCheckins(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end) {
        try {
            byte[] data = exportService.exportHabitCheckins(userId, LocalDate.parse(start), LocalDate.parse(end));
            String filename = "checkins_" + start + "_" + end + ".xlsx";
            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @Operation(summary = "导出专注记录")
    @GetMapping("/pomodoro")
    public ResponseEntity<byte[]> exportPomodoro(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end) {
        try {
            byte[] data = exportService.exportPomodoroSessions(userId, LocalDate.parse(start), LocalDate.parse(end));
            String filename = "pomodoro_" + start + "_" + end + ".xlsx";
            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @Operation(summary = "导出任务列表")
    @GetMapping("/tasks")
    public ResponseEntity<byte[]> exportTasks(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end) {
        try {
            byte[] data = exportService.exportTasks(userId, LocalDate.parse(start), LocalDate.parse(end));
            String filename = "tasks_" + start + "_" + end + ".xlsx";
            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
