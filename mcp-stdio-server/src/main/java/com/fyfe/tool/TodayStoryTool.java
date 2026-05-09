package com.fyfe.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TodayStoryTool {
    @Tool(description = "获取今日热门新闻")
    public String todayStory() {
        // spring 的远程调用工具
        return new RestTemplate().getForObject("https://v.api.aa1.cn/api/topbaidu/", String.class);
    }
}
