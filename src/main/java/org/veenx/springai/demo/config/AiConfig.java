package org.veenx.springai.demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class AiConfig {

    @Value("classpath:prompts/ticket-summary-system.st")
    private Resource ticketSummarySystemPrompt;

    @Bean
    public ChatClient ticketSummaryClient(ChatClient.Builder builder) throws IOException {
        return builder
                .defaultSystem(ticketSummarySystemPrompt.getContentAsString(StandardCharsets.UTF_8))
                .defaultOptions(ChatOptions.builder()
                                .temperature(0.2)
                                .maxTokens(512))
                .build();
    }
}
