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
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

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
    
    // 登录失败次数记录（实际项目中应该使用Redis等缓存）
    private final Map<String, Integer> loginFailures = new ConcurrentHashMap<>();
    private final Map<String, Long> lockUntil = new ConcurrentHashMap<>();
    
    // 用户名格式验证正则（3-20位字母数字下划线）
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9_]{3,20}$");
    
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
        // 验证用户名格式
        if (request.username() == null || !USERNAME_PATTERN.matcher(request.username()).matches()) {
            return ResponseEntity.badRequest().body(Map.of("message", "用户名格式不正确（3-20位字母数字下划线）"));
        }
        
        // 验证密码长度
        if (request.password() == null || request.password().length() < 6) {
            return ResponseEntity.badRequest().body(Map.of("message", "密码长度至少6位"));
        }
        
        // 验证用户名是否存在
        if (userMapper.existsByUsername(request.username())) {
            return ResponseEntity.badRequest().body(Map.of("message", "用户名已存在"));
        }
        
        // 创建用户
        User user = new User();
        user.setUsername(request.username());
        user.setPassword(SecureUtil.md5(request.password())); // TODO: 改为BCrypt
        user.setNickname(request.nickname() != null ? request.nickname() : request.username());
        user.setDeleted(0);
        userMapper.insert(user);
        
        // 生成Token（设置过期时间）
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
        String username = request.username();
        String password = request.password();
        
        // 检查是否被锁定
        Long lockTime = lockUntil.get(username);
        if (lockTime != null && System.currentTimeMillis() < lockTime) {
            long remaining = (lockTime - System.currentTimeMillis()) / 1000;
            return ResponseEntity.status(429).body(Map.of("message", "账户已被锁定，请" + remaining + "秒后重试"));
        }
        
        Optional<User> userOpt = userMapper.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(SecureUtil.md5(password))) {
                // 登录成功，清除失败记录
                loginFailures.remove(username);
                lockUntil.remove(username);
                
                // 生成Token（设置过期时间）
                String token = jwtUtil.generateToken(user.getId(), user.getUsername());
                
                user.setPassword(null);
                return ResponseEntity.ok(Map.of(
                    "user", user,
                    "token", token
                ));
            }
        }
        
        // 登录失败，记录失败次数
        int failures = loginFailures.getOrDefault(username, 0) + 1;
        loginFailures.put(username, failures);
        
        // 5次失败后锁定10分钟
        if (failures >= 5) {
            lockUntil.put(username, System.currentTimeMillis() + 10 * 60 * 1000);
            loginFailures.remove(username); // 重置失败次数
            return ResponseEntity.status(429).body(Map.of("message", "登录失败次数过多，账户已锁定10分钟"));
        }
        
        return ResponseEntity.status(401).body(Map.of("message", "用户名或密码错误（剩余尝试次数：" + (5 - failures) + "）"));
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
        existing.setNavMenu(user.getNavMenu());
        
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
