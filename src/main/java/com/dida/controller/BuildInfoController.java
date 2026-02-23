package com.dida.controller;

import com.dida.entity.BuildInfo;
import com.dida.service.BuildInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/build")
@RequiredArgsConstructor
@Tag(name = "构建信息", description = "应用构建信息相关接口")
public class BuildInfoController {
    
    private final BuildInfoService buildInfoService;
    
    @Operation(summary = "获取构建信息")
    @GetMapping("/info")
    public ResponseEntity<BuildInfo> getBuildInfo() {
        return ResponseEntity.ok(buildInfoService.getBuildInfo());
    }
    
    @Operation(summary = "获取构建信息（Map格式）")
    @GetMapping("/info/map")
    public ResponseEntity<Map<String, Object>> getBuildInfoMap() {
        return ResponseEntity.ok(buildInfoService.getBuildInfoMap());
    }
}
