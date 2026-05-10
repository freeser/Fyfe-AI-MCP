package com.fyfe.config;

import com.fyfe.tool.TodoListTools;
import jakarta.annotation.Resource;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 工具回调配置类
 * 将@Tool注解标记的方法转换为MCP协议可调用的ToolCallback
 */
@Configuration
public class ToolCallBackConfig {

    @Resource
    private TodoListTools todoListTools;
    /**
     * 创建视频搜索工具的回调提供者
     */
    @Bean
    public ToolCallbackProvider getToolCallbackProvider(){
        return MethodToolCallbackProvider.builder()
                .toolObjects(todoListTools)  // 注册工具对象
                .build();
    }
}