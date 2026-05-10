package com.fyfe;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = StartAppTests.class)
public class MySSETest {
    @Resource
    private ChatClient client;

    @Test
    public void test() {
        String content = client.prompt().user("请帮我查询一下ID为9的用户的待做事项")
                .call()
                .content();
        System.out.println(content);
    }
}
