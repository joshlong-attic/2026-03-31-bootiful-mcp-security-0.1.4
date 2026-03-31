package com.example.server;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

@SpringBootApplication
public class ServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }

}

@Service
class SchedulerService {

    @McpTool(description = "schedule an appointment to pick up a dog from a Pooch Palace location," +
            " which includes Paris, San Francisco, London, and more.")
    DogAdoptionSuggestion scheduleAdoption(
            @McpToolParam(description = "the id of the dog") int dogId,
            @McpToolParam(description = "the name of the dog") String dogName) {
        var name = Objects.requireNonNull(SecurityContextHolder
                        .getContextHolderStrategy()
                        .getContext()
                        .getAuthentication())
                .getName();
        var plus = Instant
                .now()
                .plus(3, ChronoUnit.DAYS);
        var das = new DogAdoptionSuggestion(plus, name);
        IO.println("scheduling appointment for dog " + dogId + " " + dogName + " [" + das + "]");
        return das;
    }
}

record DogAdoptionSuggestion(Instant date, String client) {
}