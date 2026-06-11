package org.veenx.springai.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.veenx.springai.demo.service.MultiProviderService;

@SpringBootApplication
public class SpringAiDemoApplication implements CommandLineRunner {

    private final MultiProviderService multiProviderService;

    public SpringAiDemoApplication(MultiProviderService service) {
        this.multiProviderService = service;
    }

    @Override
    public void run(String... args) {
        var response = "";
        if (args.length == 0) {
            response = multiProviderService.chat("What makes Spring AI different from using an LLM SDK directly?");
        } else {
            response = multiProviderService.extract("Extract the main points from the following text: " + String.join(" ", args));
        }
        System.out.println(response);
    }

    public static void main(String... args) {
        SpringApplication.run(SpringAiDemoApplication.class, args);
    }
}
