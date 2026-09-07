package org.veenx.springai.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class TicketConversationService {

    private final ChatClient ticketConversationClient;

    public TicketConversationService(ChatClient ticketConversationClient) {
        this.ticketConversationClient = ticketConversationClient;
    }

    public String reply(String ticketId, String agentMessage) {
        return ticketConversationClient
                .prompt()
                .user(agentMessage)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, ticketId))
                .call()
                .content();
    }
}
