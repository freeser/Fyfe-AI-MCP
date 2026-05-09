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

}
