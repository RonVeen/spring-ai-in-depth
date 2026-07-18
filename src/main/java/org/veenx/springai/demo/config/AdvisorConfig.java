package org.veenx.springai.demo.config;

import org.springframework.ai.chat.client.ChatClientBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.veenx.springai.demo.advisor.TicketGuardAdvisor;
import org.veenx.springai.demo.advisor.TicketLoggingAdvisor;
import org.veenx.springai.demo.advisor.TicketSanitizingAdvisor;

@Configuration
public class AdvisorConfig {

    @Bean
    public ChatClientBuilderCustomizer ticketGuardRailsCustomizer() {
        return builder -> builder.defaultAdvisors(
                new TicketLoggingAdvisor(),
                new TicketSanitizingAdvisor(),
                new TicketGuardAdvisor());
    }
}