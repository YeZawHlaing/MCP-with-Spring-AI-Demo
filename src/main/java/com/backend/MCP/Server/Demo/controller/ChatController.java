package com.backend.MCP.Server.Demo.controller;

import com.backend.MCP.Server.Demo.dto.ChatRequest;
import com.backend.MCP.Server.Demo.dto.ChatResponse;
import com.backend.MCP.Server.Demo.mcp.ProductMcpTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
@CrossOrigin(origins = "*") // Adjust CORS for your frontend
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder, ProductMcpTools productMcpTools) {
        // Register ProductMcpTools into the ChatClient execution pipeline
        var toolCallbacks = MethodToolCallbackProvider.builder()
                .toolObjects(productMcpTools)
                .build()
                .getToolCallbacks();

        this.chatClient = chatClientBuilder
                .defaultTools(toolCallbacks)
                .build();
    }

    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        // Construct system message passing user role context dynamically
        String systemPrompt = String.format(
                "You are an AI assistant for an e-commerce management system. " +
                        "The current active user context is [Role: %s]. " +
                        "Always pass this role into tool calls that require userRole validation.",
                request.getUserRole()
        );

        String reply = this.chatClient.prompt()
                .system(systemPrompt)
                .user(request.getPrompt())
                .call()
                .content();

        return ResponseEntity.ok(new ChatResponse(reply));
    }
}