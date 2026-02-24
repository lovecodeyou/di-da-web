package com.dida.controller;

import com.dida.entity.UserStatistics;
import com.dida.service.StatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 统计控制器
 */
@Tag(name = "数据统计", description = "统计相关接口")
@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
public class StatisticsController {
    
    private final StatisticsService statisticsService;
    
    @Operation(summary = "获取今日统计")
    @GetMapping("/today")
    public ResponseEntity<UserStatistics> getTodayStats(@RequestParam Long userId) {
        return ResponseEntity.ok(statisticsService.getTodayStats(userId));
    }
    
    @Operation(summary = "获取日期范围统计")
    @GetMapping("/range")
    public ResponseEntity<List<UserStatistics>> getStatsByRange(
            @RequestParam Long userId,
            @RequestParam String start,
            @RequestParam String end) {
        return ResponseEntity.ok(statisticsService.getStatsInRange(userId, start, end));
    }
    
    @Operation(summary = "获取统计概览")
    @GetMapping("/overview")
    public ResponseEntity<Map<String, Object>> getOverview(@RequestParam Long userId) {
        return ResponseEntity.ok(statisticsService.getOverview(userId));
    }
    
    @Operation(summary = "获取周趋势")
    @GetMapping("/trend/weekly")
    public ResponseEntity<List<Map<String, Object>>> getWeeklyTrend(@RequestParam Long userId) {
        return ResponseEntity.ok(statisticsService.getWeeklyTrend(userId));
    }
    
    @Operation(summary = "获取习惯日历")
    @GetMapping("/habit-calendar")
    public ResponseEntity<Map<String, Object>> getHabitCalendar(
            @RequestParam Long userId,
            @RequestParam int year,
            @RequestParam int month) {
        return ResponseEntity.ok(statisticsService.getHabitCalendar(userId, year, month));
    }
    
    @Operation(summary = "刷新统计（不传date为今天，传入则刷新指定日期）")
    @PostMapping("/refresh")
    public ResponseEntity<UserStatistics> refreshStats(
            @RequestParam Long userId,
            @RequestParam(required = false) String date,
            @RequestAttribute Long currentUserId) {
        if (!userId.equals(currentUserId)) {
            return ResponseEntity.status(403).build();
        }
        if (date == null || date.trim().isEmpty()) {
            return ResponseEntity.ok(statisticsService.calculateTodayStats(userId));
        }
        return ResponseEntity.ok(statisticsService.calculateStatsForDate(userId, date.trim(), true));
    }
}
