package com.backend.MCP.Server.Demo.dto;

import com.backend.MCP.Server.Demo.util.Role;
import lombok.Data;

@Data
public class ChatRequest {
    private String prompt;
    private Role userRole; // ADMIN, SALE_SUPERVISOR, ACCOUNTANT, CASHIER

}