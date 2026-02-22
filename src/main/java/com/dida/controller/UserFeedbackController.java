package com.dida.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dida.entity.UserFeedback;
import com.dida.service.UserFeedbackService;
import com.dida.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
@Tag(name = "用户反馈管理", description = "用户反馈相关接口")
public class UserFeedbackController {
    
    private final UserFeedbackService userFeedbackService;
    private final JwtUtil jwtUtil;
    
    @Operation(summary = "获取反馈列表（分页）")
    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> getPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        IPage<UserFeedback> pageResult = userFeedbackService.getPage(page, size);
        Map<String, Object> result = new HashMap<>();
        result.put("records", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("pages", pageResult.getPages());
        result.put("current", pageResult.getCurrent());
        return ResponseEntity.ok(result);
    }
    
    @Operation(summary = "获取当前用户的反馈列表")
    @GetMapping("/my")
    public ResponseEntity<List<UserFeedback>> getMyFeedback(
            @RequestHeader("Authorization") String token) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        return ResponseEntity.ok(userFeedbackService.getByUserId(userId));
    }
    
    @Operation(summary = "获取当前用户的反馈列表（分页）")
    @GetMapping("/my/page")
    public ResponseEntity<Map<String, Object>> getMyFeedbackPage(
            @RequestHeader("Authorization") String token,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        IPage<UserFeedback> pageResult = userFeedbackService.getPageByUserId(userId, page, size);
        Map<String, Object> result = new HashMap<>();
        result.put("records", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("pages", pageResult.getPages());
        result.put("current", pageResult.getCurrent());
        return ResponseEntity.ok(result);
    }
    
    @Operation(summary = "根据ID获取反馈详情")
    @GetMapping("/{id}")
    public ResponseEntity<UserFeedback> getById(@PathVariable Long id) {
        return ResponseEntity.ok(userFeedbackService.getById(id));
    }
    
    @Operation(summary = "提交反馈")
    @PostMapping
    public ResponseEntity<Boolean> addFeedback(
            @RequestHeader("Authorization") String token,
            @RequestBody UserFeedback feedback) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        feedback.setUserId(userId);
        feedback.setStatus(1);
        return ResponseEntity.ok(userFeedbackService.addFeedback(feedback));
    }
    
    @Operation(summary = "更新反馈")
    @PutMapping
    public ResponseEntity<Boolean> updateFeedback(@RequestBody UserFeedback feedback) {
        return ResponseEntity.ok(userFeedbackService.updateFeedback(feedback));
    }
    
    @Operation(summary = "回复反馈")
    @PostMapping("/{id}/reply")
    public ResponseEntity<Boolean> replyFeedback(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String reply = body.get("reply");
        return ResponseEntity.ok(userFeedbackService.replyFeedback(id, reply));
    }
    
    @Operation(summary = "删除反馈")
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteFeedback(@PathVariable Long id) {
        return ResponseEntity.ok(userFeedbackService.deleteFeedback(id));
    }
}
