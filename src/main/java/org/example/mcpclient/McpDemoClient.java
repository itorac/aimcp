package org.example.mcpclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class McpDemoClient {

    private final WebClient webClient = WebClient.create("http://localhost:8080");

    public Map<?,?> callTool(String tool, Map<String, Object> params) {
        return webClient.post()
                .uri("/mcp/call")
                .bodyValue(Map.of(
                        "tool", tool,
                        "params", params
                ))
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }
}
