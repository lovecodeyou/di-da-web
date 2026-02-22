package com.dida.client;

import com.dtflys.forest.annotation.*;
import com.dtflys.forest.http.ForestResponse;

import java.util.Map;

/**
 * 微信API客户端 - Forest示例
 * 用于发送微信模板消息提醒
 */
@BaseRequest(baseURL = "https://api.weixin.qq.com")
public interface WeChatApiClient {
    
    /**
     * 获取access_token
     * 
     * @param appId     微信AppID
     * @param appSecret 微信AppSecret
     * @return access_token信息
     */
    @Get("/cgi-bin/token")
    ForestResponse<Map<String, Object>> getAccessToken(
        @Query("grant_type") String grantType,
        @Query("appid") String appId,
        @Query("secret") String appSecret
    );
    
    /**
     * 发送模板消息
     * 
     * @param accessToken access_token
     * @param message     消息内容
     * @return 发送结果
     */
    @Post("/cgi-bin/message/template/send?access_token={accessToken}")
    ForestResponse<Map<String, Object>> sendTemplateMessage(
        @Var("accessToken") String accessToken,
        @JSONBody Map<String, Object> message
    );
    
    /**
     * 发送订阅消息
     * 
     * @param accessToken access_token
     * @param message     消息内容
     * @return 发送结果
     */
    @Post("/cgi-bin/message/subscribe/send?access_token={accessToken}")
    ForestResponse<Map<String, Object>> sendSubscribeMessage(
        @Var("accessToken") String accessToken,
        @JSONBody Map<String, Object> message
    );
}
