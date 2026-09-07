package org.veenx.springai.demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.veenx.springai.demo.order.OrderTools;

@Configuration
public class TicketChatConfig {

    @Bean
    public ChatClient ticketConversationClient(
            ChatClient.Builder builder,
            ChatMemory ticketChatMemory,
            OrderTools orderTools) {
        return builder
                .defaultSystem("""
                        You are a support assistant for BrightCart, an online retailer.
                        You are helping a support agent work through a ticket.
                        Use the available tools to look up real order data when relevant.
                        Refer back to earlier messages in the conversation as needed.
                        Be factual and concise.
                        """)
                .defaultOptions(ChatOptions.builder()
                        .temperature(0.2)
                        .maxTokens(512))
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(ticketChatMemory).build())
                .defaultTools(orderTools)
                .build();
    }
}
