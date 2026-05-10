package com.fyfe;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = StartApp.class)
public class StartAppTests {


    @Resource
    private ChatClient chatClient;

    @Test
    public void test01(){
        String content = chatClient.prompt()
                .user("获取今日热闹新闻")
                .call()
                .content();

        System.out.println(content);
    }

    /**
     * 测试MCP SSE方式调用外部工具
     * 执行流程：
     * 1. 用户发送问题"请帮我查找一下凡人修仙传这部动漫"
     * 2. AI判断需要调用视频搜索工具
     * 3. 通过SSE调用MCP Server的videoSearch工具
     * 4. 获取返回的视频列表数据
     * 5. AI整合工具返回结果，生成最终回答
     */
    @Test
    public void test02(){
        String result = chatClient.prompt()
                .user("请帮我查找一下凡人修仙传这部动漫")  // 用户问题
                .call()
                .content();
        System.out.println(result);
    }
}
