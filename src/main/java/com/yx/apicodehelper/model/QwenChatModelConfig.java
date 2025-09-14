package com.yx.apicodehelper.model;


import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class QwenChatModelConfig {


    @Bean
    public ChatModel myQwenChatModel() {
        return QwenChatModel.builder()
                .apiKey("sk-65542149efb3409e817c790cfbf0273f")
                .modelName("qwen-max")
                .enableSearch(true)
                .temperature(0.7F)
                .maxTokens(4096)
                .stops(List.of("Hello"))
                .build();
    }
}
