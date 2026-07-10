package org.veenx.springai.demo.web;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.veenx.springai.demo.service.TicketEnrichmentService;

@RestController
@RequestMapping("/api/tickets")
public class EnrichmentController {

    private final TicketEnrichmentService enrichmentService;

    public EnrichmentController(TicketEnrichmentService enrichmentService) {
        this.enrichmentService = enrichmentService;
    }

    @PostMapping("/enrich")
    public String enrich(@RequestBody String ticketText) {
        return enrichmentService.enrich(ticketText);
    }
}
