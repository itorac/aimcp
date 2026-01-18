package org.example.llm;

import java.io.IOException;

public class TestDeepSeek {

    public static void main(String[] args) throws IOException {
        DeepSeekClient client = new DeepSeekClient();

        String prompt = "帮我写一个育儿短视频标题";
        String result = client.callLLM(prompt);

        System.out.println("DeepSeek 返回: " + result);
    }

}
