package com.dida.controller;

import com.dida.entity.User;
import com.dida.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Tag(name = "文件上传", description = "文件上传相关接口")
@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class FileUploadController {
    
    @Value("${file.upload.path:./uploads}")
    private String configuredUploadPath;
    
    private String uploadPath;
    
    @Value("${file.upload.max-size:5242880}")
    private long maxFileSize;

    private final UserMapper userMapper;
    
    private static final String[] ALLOWED_IMAGE_TYPES = {"image/jpeg", "image/png", "image/gif", "image/webp"};
    
    @PostConstruct
    public void init() {
        File uploadDir = new File(configuredUploadPath);
        if (!uploadDir.isAbsolute()) {
            uploadPath = System.getProperty("user.dir") + File.separator + configuredUploadPath;
        } else {
            uploadPath = configuredUploadPath;
        }
        log.info("文件上传路径: {}", uploadPath);
        
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    @Operation(summary = "上传头像")
    @PostMapping("/avatar")
    public ResponseEntity<?> uploadAvatar(
            @RequestParam("file") MultipartFile file,
            @RequestAttribute Long userId) {
        
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "请选择要上传的文件"));
        }
        
        if (file.getSize() > maxFileSize) {
            return ResponseEntity.badRequest().body(Map.of("message", "文件大小超过限制（最大5MB）"));
        }
        
        String contentType = file.getContentType();
        if (!isAllowedImageType(contentType)) {
            return ResponseEntity.badRequest().body(Map.of("message", "不支持的文件类型，仅支持 JPG、PNG、GIF、WEBP 格式"));
        }
        
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = getFileExtension(originalFilename);
            String newFilename = "avatar_" + userId + "_" + UUID.randomUUID().toString().substring(0, 8) + extension;
            
            Path avatarDir = Paths.get(uploadPath, "avatars");
            if (!Files.exists(avatarDir)) {
                Files.createDirectories(avatarDir);
            }
            
            Path filePath = avatarDir.resolve(newFilename);
            file.transferTo(filePath.toAbsolutePath().toFile());
            
            String avatarUrl = "/uploads/avatars/" + newFilename;

            User user = userMapper.selectById(userId);
            if (user == null) {
                return ResponseEntity.notFound().build();
            }
            user.setAvatar(avatarUrl);
            userMapper.updateById(user);
            
            log.info("用户 {} 上传头像成功: {}", userId, avatarUrl);
            
            Map<String, Object> result = new HashMap<>();
            result.put("url", avatarUrl);
            result.put("filename", newFilename);
            result.put("message", "上传成功");
            
            return ResponseEntity.ok(result);
        } catch (IOException e) {
            log.error("上传头像失败", e);
            return ResponseEntity.internalServerError().body(Map.of("message", "上传失败，请稍后重试"));
        }
    }
    
    @Operation(summary = "上传通用文件")
    @PostMapping("/file")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestAttribute Long userId) {
        
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "请选择要上传的文件"));
        }
        
        if (file.getSize() > maxFileSize) {
            return ResponseEntity.badRequest().body(Map.of("message", "文件大小超过限制（最大5MB）"));
        }
        
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = getFileExtension(originalFilename);
            String newFilename = UUID.randomUUID().toString() + extension;
            
            Path uploadDir = Paths.get(uploadPath, "files");
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }
            
            Path filePath = uploadDir.resolve(newFilename);
            file.transferTo(filePath.toAbsolutePath().toFile());
            
            String fileUrl = "/uploads/files/" + newFilename;
            
            log.info("用户 {} 上传文件成功: {}", userId, fileUrl);
            
            Map<String, Object> result = new HashMap<>();
            result.put("url", fileUrl);
            result.put("filename", newFilename);
            result.put("originalFilename", originalFilename);
            result.put("message", "上传成功");
            
            return ResponseEntity.ok(result);
        } catch (IOException e) {
            log.error("上传文件失败", e);
            return ResponseEntity.internalServerError().body(Map.of("message", "上传失败，请稍后重试"));
        }
    }
    
    private boolean isAllowedImageType(String contentType) {
        if (contentType == null) {
            return false;
        }
        for (String allowedType : ALLOWED_IMAGE_TYPES) {
            if (allowedType.equalsIgnoreCase(contentType)) {
                return true;
            }
        }
        return false;
    }
    
    private String getFileExtension(String filename) {
        if (filename == null || filename.lastIndexOf(".") == -1) {
            return "";
        }
        return filename.substring(filename.lastIndexOf("."));
    }
}
