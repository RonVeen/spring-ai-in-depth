package org.veenx.springai.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.veenx.springai.demo.model.TicketAnalysis;

@Service
public class TicketClassifierService {

    private static final Logger log = LoggerFactory.getLogger(TicketClassifierService.class);

    private final ChatClient ticketClassifierClient;

    public TicketClassifierService(ChatClient ticketClassifierClient) {
        this.ticketClassifierClient = ticketClassifierClient;
    }

    public TicketAnalysis classify(String ticketText) {
        TicketAnalysis analysis = ticketClassifierClient
                .prompt()
                .user(ticketText)
                .call()
                .entity(TicketAnalysis.class);

        log.info("Ticket classified as {} ({}), order={}",
                analysis.category(), analysis.priority(), analysis.orderNumber());

        return analysis;
    }
}
