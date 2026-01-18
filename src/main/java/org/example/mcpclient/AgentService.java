package org.example.mcpclient;

import com.alibaba.fastjson.JSON;
import lombok.RequiredArgsConstructor;
import org.example.llm.DeepSeekClient;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AgentService {

    private final McpClient mcpClient;
    private final DeepSeekClient deepSeekClient;

    public Map<String,Object> handleUserRequest(String userInput) throws IOException {

        // 1️⃣ 准备 prompt 给 LLM
        StringBuilder sb = new StringBuilder();
        sb.append("你是短视频助手。\n");
        sb.append("用户输入: \"").append(userInput).append("\"\n");
        sb.append("MCP 工具: ").append(JSON.toJSONString(mcpClient.listTools())).append("\n");
        sb.append("MCP 资源: ").append(JSON.toJSONString(mcpClient.listResources())).append("\n");
        sb.append("请返回 JSON 数组，每个元素包含: action(tool/resource), name, arguments。");

        String prompt = sb.toString();

        // 2️⃣ 调用 DeepSeek LLM 获取决策
        String llmOutput = deepSeekClient.callLLM(prompt);

        // 3️⃣ 解析 LLM JSON 输出
        List<Map> actions = JSON.parseArray(llmOutput, Map.class);

        Map<String,Object> results = new LinkedHashMap<>();

        // 4️⃣ 根据 LLM 决策调用 MCP
        for(Map<String,Object> action : actions){
            String type = (String) action.get("action");
            String name = (String) action.get("name");
            Map<String,Object> arguments = (Map<String,Object>) action.getOrDefault("arguments", Map.of());

            Object result;
            if("tool".equals(type)){
                result = mcpClient.callTool(name, arguments);
            } else if("resource".equals(type)){
                result = mcpClient.readResource(name);
            } else {
                continue;
            }
            results.put(name, result);
        }

        return Map.of(
                "llmDecision", actions,
                "mcpResults", results
        );
    }
}