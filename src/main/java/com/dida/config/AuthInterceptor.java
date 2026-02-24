package com.dida.config;

import cn.hutool.core.util.StrUtil;
import com.dida.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 认证拦截器
 */
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {
    
    private final JwtUtil jwtUtil;
    
    private static final String TOKEN_HEADER = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行OPTIONS请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 1. Swagger/Knife4j 文档自测后门
        // 如果请求头包含 swaggerAuth 且值为 123456aBB，则绕过 Token 校验
        String swaggerAuth = request.getHeader("swaggerAuth");
        if ("123456aBB".equals(swaggerAuth)) {
            // 设置默认的测试用户ID（假设为1，管理员）
            // 注意：请确保数据库中存在 ID 为 1 的用户，否则部分业务逻辑可能报错
            request.setAttribute("userId", 1L);
            request.setAttribute("currentUserId", 1L);
            request.setAttribute("username", "SwaggerAdmin");
            return true;
        }
        
        String token = request.getHeader(TOKEN_HEADER);
        
        if (StrUtil.isBlank(token)) {
            // 检查查询参数中的token（用于某些场景）
            token = request.getParameter("token");
        }
        
        if (StrUtil.isNotBlank(token) && token.startsWith(TOKEN_PREFIX)) {
            token = token.substring(TOKEN_PREFIX.length());
        }
        
        if (StrUtil.isBlank(token) || !jwtUtil.validateToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"message\":\"未登录或登录已过期\"}");
            return false;
        }
        
        // 将用户信息存入请求属性
        Long userId = jwtUtil.getUserId(token);
        request.setAttribute("userId", userId);
        request.setAttribute("currentUserId", userId);  // 兼容不同控制器的命名习惯
        request.setAttribute("username", jwtUtil.getUsername(token));
        
        return true;
    }
}
