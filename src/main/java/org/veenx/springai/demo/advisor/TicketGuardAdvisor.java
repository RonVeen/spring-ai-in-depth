package org.veenx.springai.demo.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;

public class TicketGuardAdvisor implements CallAdvisor {

    private static final Logger log = LoggerFactory.getLogger(TicketGuardAdvisor.class);

    private static final int MAX_TICKET_LENGTH = 5000;

    @Override
    public String getName() {
        return "TicketGuardAdvisor";
    }

    @Override
    public int getOrder() {
        return 300;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
        String content = request.prompt().getContents();

        if (content.length() > MAX_TICKET_LENGTH) {
            log.warn("Blocking oversized ticket ({} chars) before model call", content.length());
            return blockedResponse(request,
                    "This ticket is too long to process automatically and has been routed for manual review.");
        }

        return chain.nextCall(request);
    }

    private ChatClientResponse blockedResponse(ChatClientRequest request, String message) {
        ChatResponse chatResponse = new ChatResponse(
                java.util.List.of(new Generation(new AssistantMessage(message))));
        return ChatClientResponse.builder()
                .chatResponse(chatResponse)
                .context(request.context())
                .build();
    }
}
