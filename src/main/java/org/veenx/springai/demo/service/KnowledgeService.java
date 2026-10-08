package org.veenx.springai.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeService {

    private final ChatClient knowledgeChatClient;

    public KnowledgeService(ChatClient knowledgeChatClient) {
        this.knowledgeChatClient = knowledgeChatClient;
    }

    public String ask(String question) {
        return knowledgeChatClient.prompt().user(question).call().content();
    }
}
