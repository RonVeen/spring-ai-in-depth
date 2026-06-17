package org.veenx.springai.demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
    @Bean
    public ChatClient ticketSummaryClient(ChatClient.Builder builder) {
        return builder
                .defaultSystem("""
                    You are a support ticket assistant for BrightCart, an online retailer.
                    Summarize customer tickets in 2-3 sentences for support agents.
                    Mention any order numbers verbatim.
                    Be factual. Do not speculate about causes or promise solutions.
                    """)
                .defaultOptions(
                        (ChatOptions.Builder) ChatOptions.builder()
                                .temperature(0.2)
                                .maxTokens(512))
                .build();
    }
}
