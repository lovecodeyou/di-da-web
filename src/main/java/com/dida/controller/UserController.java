package com.dida.controller;

import cn.hutool.crypto.SecureUtil;
import com.dida.entity.User;
import com.dida.mapper.UserMapper;
import com.dida.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 用户控制器
 */
@Tag(name = "用户管理", description = "用户相关接口")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    
    @Operation(summary = "获取用户信息")
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id, @RequestAttribute Long userId) {
        // 只能查看自己的信息
        if (!id.equals(userId)) {
            return ResponseEntity.status(403).build();
        }
        return Optional.ofNullable(userMapper.selectById(id))
            .map(user -> {
                user.setPassword(null); // 不返回密码
                return ResponseEntity.ok(user);
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        // 验证用户名是否存在
        if (userMapper.existsByUsername(request.username())) {
            return ResponseEntity.badRequest().body(Map.of("message", "用户名已存在"));
        }
        
        // 创建用户
        User user = new User();
        user.setUsername(request.username());
        user.setPassword(SecureUtil.md5(request.password()));
        user.setNickname(request.nickname() != null ? request.nickname() : request.username());
        user.setDeleted(0);
        userMapper.insert(user);
        
        // 生成Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        
        user.setPassword(null);
        return ResponseEntity.ok(Map.of(
            "user", user,
            "token", token
        ));
    }
    
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<User> userOpt = userMapper.findByUsername(request.username());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(SecureUtil.md5(request.password()))) {
                // 生成Token
                String token = jwtUtil.generateToken(user.getId(), user.getUsername());
                
                user.setPassword(null);
                return ResponseEntity.ok(Map.of(
                    "user", user,
                    "token", token
                ));
            }
        }
        return ResponseEntity.status(401).body(Map.of("message", "用户名或密码错误"));
    }
    
    @Operation(summary = "获取当前用户信息")
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(@RequestAttribute Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }
    
    @Operation(summary = "更新用户信息")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @RequestBody User user,
            @RequestAttribute Long userId) {
        // 只能更新自己的信息
        if (!id.equals(userId)) {
            return ResponseEntity.status(403).body(Map.of("message", "无权限"));
        }
        
        User existing = userMapper.selectById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        
        // 只更新允许修改的字段
        existing.setNickname(user.getNickname());
        existing.setAvatar(user.getAvatar());
        existing.setEmail(user.getEmail());
        existing.setPhone(user.getPhone());
        
        userMapper.updateById(existing);
        existing.setPassword(null);
        return ResponseEntity.ok(existing);
    }
    
    @Operation(summary = "修改密码")
    @PutMapping("/{id}/password")
    public ResponseEntity<?> changePassword(
            @PathVariable Long id,
            @RequestBody ChangePasswordRequest request,
            @RequestAttribute Long userId) {
        // 只能修改自己的密码
        if (!id.equals(userId)) {
            return ResponseEntity.status(403).body(Map.of("message", "无权限"));
        }
        
        User user = userMapper.selectById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        
        // 验证旧密码
        if (!user.getPassword().equals(SecureUtil.md5(request.oldPassword()))) {
            return ResponseEntity.badRequest().body(Map.of("message", "原密码错误"));
        }
        
        // 更新密码
        user.setPassword(SecureUtil.md5(request.newPassword()));
        userMapper.updateById(user);
        
        return ResponseEntity.ok(Map.of("message", "密码修改成功"));
    }
    
    public record LoginRequest(String username, String password) {}
    
    public record RegisterRequest(String username, String password, String nickname) {}
    
    public record ChangePasswordRequest(String oldPassword, String newPassword) {}
}
