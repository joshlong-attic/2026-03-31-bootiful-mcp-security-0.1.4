package com.example.client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import static org.springaicommunity.mcp.security.client.sync.config.McpClientOAuth2Configurer.mcpClientOAuth2;

@SpringBootApplication
public class ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    @Bean
    Customizer<HttpSecurity> httpSecurityCustomizer() {
        return http -> http
                .with(mcpClientOAuth2())
                .authorizeHttpRequests(a -> a.requestMatchers("/ask").permitAll());
    }
}

@Controller
@ResponseBody
class AgentController {

    private final ChatClient ai;

    AgentController(ChatClient.Builder ai, ToolCallbackProvider toolCallbackProvider) {
        this.ai = ai
                .defaultToolCallbacks(toolCallbackProvider)
                .build();
    }

    @GetMapping("/ask")
    String ask() {
        return this.ai
                .prompt()
                .user(" schedule an appointment for Prancer (dog Id #42) from the Paris Pooch Palace location?")
                .call()
                .content();
    }
}