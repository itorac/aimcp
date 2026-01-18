package org.example.web.mcp;

import lombok.RequiredArgsConstructor;
import org.example.mcpclient.AgentService;
import org.example.mcpclient.McpClient;
import org.example.mcpclient.McpDemoClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final McpDemoClient mcpDemoClient;

    private final McpClient mcpClient;

    private final AgentService agentService;

    @GetMapping("/chat")
    public Object chat(@RequestParam String input){
        try {
            return agentService.handleUserRequest(input);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/run")
    public Object run(@RequestParam String topic) {
        // 模拟 Agent 决策
        return mcpDemoClient.callTool(
                "create_video",
                Map.of(
                        "topic", topic,
                        "duration", 60
                )
        );
    }

    @GetMapping("/agent")
    public Object agent(@RequestParam String topic) {
        // 模拟 Agent 决策
        return mcpClient.callTool(
                "create_video",
                Map.of(
                        "topic", topic,
                        "duration", 60
                )
        );
    }

    @GetMapping("/demo")
    public Object demo() {
        // 1. 列出工具
        Object tools = mcpClient.listTools();

        // 2. 调用 create_video 工具
        Object video = mcpClient.callTool("create_video", Map.of(
                "topic", "育儿",
                "duration", 60
        ));

        // 3. 列出资源
        Object resources = mcpClient.listResources();

        // 4. 读取视频列表资源
        Object videoList = mcpClient.readResource("video://list");

        return Map.of(
                "tools", tools,
                "videoCall", video,
                "resources", resources,
                "videoList", videoList
        );
    }
}
