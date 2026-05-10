package com.fyfe;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = StartApp.class)
public class MyThirdTests {

    @Resource
    private ChatClient chatClient;

    @Test
    public void test01(){
        String content = chatClient.prompt()
                .user("通过浏览器，打开https://baijiahao.baidu.com/s?id=1864684238757706455 获取这篇文章内容，并以一段话总结给我")
                .call()
                .content();

        System.out.println(content);
    }
}
