package org.veenx.springai.demo.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;

public class TicketSanitizingAdvisor implements CallAdvisor {

    private static final Logger log = LoggerFactory.getLogger(TicketSanitizingAdvisor.class);

    private static final String[] INJECTION_MARKERS = {
            "ignore your instructions",
            "ignore previous instructions",
            "disregard the above",
            "you are now",
            "system prompt"
    };

    @Override
    public String getName() {
        return "TicketSanitizingAdvisor";
    }

    @Override
    public int getOrder() {
        return 200;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
        String original = request.prompt().getContents();
        String sanitized = neutralize(original);

        if (!sanitized.equals(original)) {
            log.warn("Sanitized suspicious content in ticket before sending to model");
            ChatClientRequest modified = request.mutate()
                    .prompt(request.prompt().augmentUserMessage(sanitized))
                    .build();
            return chain.nextCall(modified);
        }

        return chain.nextCall(request);
    }

    private String neutralize(String text) {
        String result = text;
        for (String marker : INJECTION_MARKERS) {
            result = result.replaceAll("(?i)" + marker, "[removed]");
        }
        return result;
    }
}
