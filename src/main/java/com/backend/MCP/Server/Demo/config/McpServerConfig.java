package com.backend.MCP.Server.Demo.config;

import com.backend.MCP.Server.Demo.mcp.ProductMcpTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpServerConfig {

    @Bean
    public ToolCallbackProvider productTools(ProductMcpTools productMcpTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(productMcpTools)
                .build();
    }
}
