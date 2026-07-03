package org.veenx.springai.demo.web;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.veenx.springai.demo.model.TicketAnalysis;
import org.veenx.springai.demo.service.TicketClassifierService;

@RestController
@RequestMapping("/api/tickets")
public class ClassifierController {

    private final TicketClassifierService classifierService;

    public ClassifierController(TicketClassifierService classifierService) {
        this.classifierService = classifierService;
    }

    @PostMapping("/classify")
    public TicketAnalysis classify(@RequestBody String ticketText) {
        return classifierService.classify(ticketText);
    }
}
