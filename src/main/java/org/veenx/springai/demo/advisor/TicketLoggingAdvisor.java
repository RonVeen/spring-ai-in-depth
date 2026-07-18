package org.veenx.springai.demo.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;

public class TicketLoggingAdvisor implements CallAdvisor {

    private static final Logger log = LoggerFactory.getLogger(TicketLoggingAdvisor.class);

    @Override
    public String getName() {
        return "TicketLoggingAdvisor";
    }

    @Override
    public int getOrder() {
        return 100;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
        log.info("Incoming ticket prompt: {}", request.prompt().getContents());

        ChatClientResponse response = chain.nextCall(request);

        log.info("Model response: {}", response.chatResponse().getResult().getOutput().getText());
        return response;
    }
}
