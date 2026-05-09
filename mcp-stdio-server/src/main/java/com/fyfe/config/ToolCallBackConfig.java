package com.fyfe.config;

import com.fyfe.tool.TodayStoryTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolCallBackConfig {
    // 作用就是将工具注册注册为适配MCP协议的工具
    // 借助SpringAi中针对McP协议的适配器MethodToolCallbackProvider
    public ToolCallbackProvider getToolCallBackConfig(TodayStoryTool todayStoryTool) {
        return MethodToolCallbackProvider.builder().toolObjects(todayStoryTool).build(); // 将工具注册到MCP协议的适配上去
    }
}
