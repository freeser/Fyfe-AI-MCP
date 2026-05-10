package com.fyfe.tool;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class TodoListTools {
    @Tool(description = "根据用户Id查询用户的待做事项")
    public String getToDoList(
            @ToolParam(description = "用户的Id") String userId
    ) {
        // 调用第三方视频搜索API，RestTemplate使用模板语法替换占位符
        return new RestTemplate().getForObject(
                "https://jsonplaceholder.typicode.com/todos?userId={id}",
                String.class,
                Map.of("id", userId)
        );
    }
}