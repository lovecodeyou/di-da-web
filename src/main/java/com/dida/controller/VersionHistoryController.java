package com.dida.controller;

import com.dida.entity.VersionHistory;
import com.dida.service.VersionHistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/versions")
@RequiredArgsConstructor
@Tag(name = "版本历史管理", description = "版本历史相关接口")
public class VersionHistoryController {
    
    private final VersionHistoryService versionHistoryService;
    
    @Operation(summary = "获取所有版本历史")
    @GetMapping
    public ResponseEntity<List<VersionHistory>> getAllVersions() {
        return ResponseEntity.ok(versionHistoryService.getAllVersions());
    }
    
    @Operation(summary = "获取最新版本")
    @GetMapping("/latest")
    public ResponseEntity<VersionHistory> getLatestVersion() {
        return ResponseEntity.ok(versionHistoryService.getLatestVersion());
    }
    
    @Operation(summary = "根据ID获取版本详情")
    @GetMapping("/{id}")
    public ResponseEntity<VersionHistory> getById(@PathVariable Long id) {
        return ResponseEntity.ok(versionHistoryService.getById(id));
    }
    
    @Operation(summary = "添加版本历史")
    @PostMapping
    public ResponseEntity<Boolean> addVersion(@RequestBody VersionHistory version) {
        return ResponseEntity.ok(versionHistoryService.addVersion(version));
    }
    
    @Operation(summary = "更新版本历史")
    @PutMapping
    public ResponseEntity<Boolean> updateVersion(@RequestBody VersionHistory version) {
        return ResponseEntity.ok(versionHistoryService.updateVersion(version));
    }
    
    @Operation(summary = "删除版本历史")
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteVersion(@PathVariable Long id) {
        return ResponseEntity.ok(versionHistoryService.deleteVersion(id));
    }
}
