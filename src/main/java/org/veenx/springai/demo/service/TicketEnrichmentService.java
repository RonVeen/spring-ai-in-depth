package org.veenx.springai.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.veenx.springai.demo.order.OrderTools;

@Service
public class TicketEnrichmentService {

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public TicketEnrichmentService(ChatClient.Builder builder, OrderTools orderTools) {
        this.orderTools = orderTools;
        this.chatClient = builder
                .defaultSystem("""
                        You are a support assistant for BrightCart, an online retailer.
                        When a ticket references an order number, use the available tools
                        to look up the real order and compare it against what the customer
                        claims. Point out any discrepancies (for example, an order marked
                        delivered that the customer says never arrived).
                        Respond with a short, factual briefing for the support agent.
                        """)
                .defaultTools(orderTools)
                .build();
    }

    public String enrich(String ticketText) {
        return chatClient
                .prompt()
                .user(ticketText)
                .call()
                .content();
    }
}
