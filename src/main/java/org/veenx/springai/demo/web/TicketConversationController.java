package org.veenx.springai.demo.web;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.veenx.springai.demo.service.TicketConversationService;

@RestController
@RequestMapping("/api/tickets")
public class TicketConversationController {

    private final TicketConversationService conversationService;

    public TicketConversationController(TicketConversationService conversationService) {
        this.conversationService = conversationService;
    }

    @PostMapping("/{ticketId}/messages")
    public String postMessage(
            @PathVariable String ticketId,
            @RequestBody String agentMessage) {
        return conversationService.reply(ticketId, agentMessage);
    }
}
