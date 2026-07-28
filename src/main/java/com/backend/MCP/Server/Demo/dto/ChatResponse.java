package com.backend.MCP.Server.Demo.dto;

import lombok.Data;

@Data
public class ChatResponse {
    private String response;

    public ChatResponse(String reply) {
    }
}