package com.dida;

import com.dida.controller.TaskController;
import com.dida.entity.Task;
import com.dida.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
public class TaskControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Test
    public void testGetAllTasks_MissingCurrentUserIdAttribute_ShouldReturnBadRequest() throws Exception {
        // 测试缺少currentUserId属性的情况
        mockMvc.perform(get("/api/tasks")
                .param("userId", "1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testGetTask_MissingUserIdAttribute_ShouldReturnBadRequest() throws Exception {
        // 测试缺少userId属性的情况
        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isBadRequest());
    }
}