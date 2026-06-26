package org.veenx.springai.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class TicketSummaryService {

    private static final Logger log = LoggerFactory.getLogger(TicketSummaryService.class);

    private final ChatClient ticketSummaryClient;

    public TicketSummaryService(ChatClient ticketSummaryClient) {
        this.ticketSummaryClient = ticketSummaryClient;
    }

    public String summarize(String ticketText, String loyaltyTier, String region) {
        ChatResponse response = ticketSummaryClient
                .prompt()
                .user(u -> u
                        .text("""
                                The customer is a {loyaltyTier} tier member in {region}.

                                Ticket:
                                {ticketText}
                                """)
                        .param("loyaltyTier", loyaltyTier)
                        .param("region", region)
                        .param("ticketText", ticketText))
                .call()
                .chatResponse();

        var usage = response.getMetadata().getUsage();
        log.info("Ticket summarized — tokens used: {} prompt, {} completion",
                usage.getPromptTokens(), usage.getCompletionTokens());

        var finishReason = response.getResult().getMetadata().getFinishReason();
        if (!"end_turn".equalsIgnoreCase(String.valueOf(finishReason))) {
            log.warn("Summary may be truncated — finish reason: {}", finishReason);
        }

        return response.getResult().getOutput().getText();
    }
}