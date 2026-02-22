package com.dida.service;

import cn.hutool.core.util.StrUtil;
import com.dida.client.WeChatApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 微信通知服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WeChatNotifyService {
    
    private final WeChatApiClient weChatApiClient;
    
    @Value("${wechat.appid:}")
    private String appId;
    
    @Value("${wechat.secret:}")
    private String appSecret;
    
    /**
     * 发送任务提醒
     */
    public void sendTaskReminder(String openId, String taskTitle, String dueTime) {
        if (StrUtil.hasBlank(appId, appSecret, openId)) {
            log.warn("微信配置不完整，跳过发送提醒");
            return;
        }
        
        try {
            // 获取access_token
            Map<String, Object> tokenResult = weChatApiClient.getAccessToken("client_credential", appId, appSecret).getResult();
            String accessToken = (String) tokenResult.get("access_token");
            
            if (StrUtil.isBlank(accessToken)) {
                log.error("获取微信access_token失败");
                return;
            }
            
            // 构建消息
            Map<String, Object> message = new HashMap<>();
            message.put("touser", openId);
            message.put("template_id", "your_template_id");
            message.put("page", "/pages/task/detail");
            
            Map<String, Object> data = new HashMap<>();
            data.put("thing1", Map.of("value", taskTitle));
            data.put("time2", Map.of("value", dueTime));
            data.put("thing3", Map.of("value", "任务即将到期，请及时处理"));
            message.put("data", data);
            
            // 发送消息
            weChatApiClient.sendSubscribeMessage(accessToken, message);
            log.info("微信任务提醒发送成功: openId={}", openId);
            
        } catch (Exception e) {
            log.error("发送微信提醒失败", e);
        }
    }
    
    /**
     * 发送习惯打卡提醒
     */
    public void sendHabitReminder(String openId, String habitName, String reminderTime) {
        if (StrUtil.hasBlank(appId, appSecret, openId)) {
            log.warn("微信配置不完整，跳过发送提醒");
            return;
        }
        
        try {
            Map<String, Object> tokenResult = weChatApiClient.getAccessToken("client_credential", appId, appSecret).getResult();
            String accessToken = (String) tokenResult.get("access_token");
            
            if (StrUtil.isBlank(accessToken)) {
                log.error("获取微信access_token失败");
                return;
            }
            
            Map<String, Object> message = new HashMap<>();
            message.put("touser", openId);
            message.put("template_id", "your_habit_template_id");
            message.put("page", "/pages/habit/index");
            
            Map<String, Object> data = new HashMap<>();
            data.put("thing1", Map.of("value", habitName));
            data.put("time2", Map.of("value", reminderTime));
            data.put("thing3", Map.of("value", "坚持就是胜利，快来打卡吧！"));
            message.put("data", data);
            
            weChatApiClient.sendSubscribeMessage(accessToken, message);
            log.info("微信习惯提醒发送成功: openId={}", openId);
            
        } catch (Exception e) {
            log.error("发送微信提醒失败", e);
        }
    }
}
