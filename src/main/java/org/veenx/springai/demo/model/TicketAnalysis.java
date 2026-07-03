package org.veenx.springai.demo.model;

public record TicketAnalysis(
        TicketCategory category,
        Priority priority,
        String orderNumber,
        String reason
) {}
