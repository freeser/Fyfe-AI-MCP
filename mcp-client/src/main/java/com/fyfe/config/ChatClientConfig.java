package com.fyfe.config;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {
    @Resource
    private DashScopeChatModel dashScopeChatModel;

    @Resource
    private ToolCallbackProvider toolCallbackProvider; // 接口 规定MCP通信协议的接口

    @Bean
    public ChatClient getChatClient() {
        return ChatClient.builder(dashScopeChatModel)
                .defaultToolCallbacks(toolCallbackProvider) // 将MCP工具注册为默认工具，AI判断 是否发起调用
                .build();
    }
}
