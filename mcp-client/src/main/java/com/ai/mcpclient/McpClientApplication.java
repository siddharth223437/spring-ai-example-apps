package com.ai.mcpclient;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpClientApplication {

    static void main(String[] args) {
        SpringApplication.run(McpClientApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner( SyncMcpToolCallbackProvider toolCallbackProvider, ChatClient.Builder chatClientBuilder) {
        return args -> {
            ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
            ChatClient chatClient = chatClientBuilder.defaultToolCallbacks(toolCallbacks)
                    .build();

            String response = chatClient.prompt("Using add tool, calculate 2 + 2 ?")
                    .call()
                    .content();
            System.out.println(response);
        };
    }

}
