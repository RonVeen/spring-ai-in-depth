package org.veenx.springai.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MultiProviderService {

    private final ChatClient anthropicClient;
    private final ChatClient openAiClient;

    public MultiProviderService(
            ChatClient anthropicClient,
            @Qualifier("openai") ChatClient openAiClient) {
        this.anthropicClient = anthropicClient;
        this.openAiClient = openAiClient;
    }

    public String chat(String message) {
        return anthropicClient.prompt().user(message).call().content();
    }

    public String extract(String message) {
        return openAiClient.prompt().user(message).call().content();
    }
}
