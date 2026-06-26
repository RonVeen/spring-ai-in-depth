package org.veenx.springai.demo.web;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.veenx.springai.demo.service.TicketSummaryService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketSummaryService summaryService;

    public TicketController(TicketSummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody SummaryRequest request) {
        return summaryService.summarize(
                request.ticketText(),
                request.loyaltyTier(),
                request.region());
    }
}