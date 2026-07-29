# MCP with Spring AI Demo

A demonstration repository showcasing integration between Spring AI and the Model Context Protocol (MCP). This project illustrates how to expose and consume AI tools, prompts, and resources using Spring Boot and the Spring AI framework over MCP transports (Stdio / SSE).

---
## Overview
The Model Context Protocol (MCP) is an open standard designed to seamlessly connect AI models with external data sources, tools, and context-providing services.

With Spring AI's MCP integration, Java and Spring Boot applications can act as:

- MCP Servers: Exposing localized tools (functions), structured prompts, and data resources.

- MCP Clients: Connecting LLM applications to remote or local MCP tools and resources dynamically.

---
## Key Features

- Spring AI MCP Server Setup: Configure and register custom tools and prompt templates using standard Spring Boot idioms.

- Spring AI MCP Client Integration: Seamlessly inject MCP tools into AI Chat Clients (ChatClient).

- Transport Layer Examples: Support for both STDIO (Standard Input/Output) and SSE (Server-Sent Events) communication channels.

- Modular Architecture: Clean separation of concern between AI model configuration, tool definitions, and MCP protocol handling.

---
## Prerequisites

Before running this project, ensure you have the following installed:

- Java Development Kit (JDK): Version 17 or higher (JDK 21 recommended)

- Build Tool: Maven 3.8+ or Gradle wrapper (included)

- AI API Key: OpenAI / Anthropic / Ollama API configuration depending on your selected provider

- Node.js / NPX (Optional): Required if connecting to external Node-based MCP servers (e.g., @modelcontextprotocol/server-filesystem or server-brave-search)
---

## Repository Structure
```text

MCP-with-Spring-AI-Demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/mcp/
│   │   │       ├── config/          # Spring AI & MCP Configuration
│   │   │       ├── tools/           # Custom MCP Tool Definitions (@Tool)
│   │   │       ├── service/         # Business & Chat Services
│   │   │       └── Application.java # Main Spring Boot Entry Point
│   │   └── resources/
│   │       ├── application.yml      # App configuration & API keys
│   │       └── mcp-servers.json     # MCP Client server definitions
│   └── test/                        # Unit and Integration tests
├── pom.xml                          # Maven configuration & dependencies
└── README.md

```
---
## License

#### This project is open-source and available under the MIT License.


