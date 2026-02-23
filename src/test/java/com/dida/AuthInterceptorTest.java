package com.dida;

import com.dida.config.AuthInterceptor;
import com.dida.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthInterceptorTest {

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AuthInterceptor authInterceptor;

    @Test
    public void testPreHandle_OptionsRequest_ShouldPass() throws Exception {
        when(request.getMethod()).thenReturn("OPTIONS");

        boolean result = authInterceptor.preHandle(request, response, null);

        assertTrue(result);
        verify(request, never()).getHeader(anyString());
    }

    @Test
    public void testPreHandle_NoToken_ShouldFail() throws Exception {
        when(request.getMethod()).thenReturn("GET");
        when(request.getHeader("Authorization")).thenReturn(null);
        when(request.getParameter("token")).thenReturn(null);

        boolean result = authInterceptor.preHandle(request, response, null);

        assertFalse(result);
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }

    @Test
    public void testPreHandle_ValidToken_ShouldSetAttributes() throws Exception {
        String token = "valid-token";
        Long userId = 1L;
        String username = "testuser";

        when(request.getMethod()).thenReturn("POST");
        when(request.getHeader("Authorization")).thenReturn("Bearer " + token);
        when(jwtUtil.validateToken(token)).thenReturn(true);
        when(jwtUtil.getUserId(token)).thenReturn(userId);
        when(jwtUtil.getUsername(token)).thenReturn(username);

        boolean result = authInterceptor.preHandle(request, response, null);

        assertTrue(result);
        verify(request).setAttribute("userId", userId);
        verify(request).setAttribute("currentUserId", userId);  // 验证新添加的属性
        verify(request).setAttribute("username", username);
    }
}