package com.example.spring_ai_workshop.byod;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("byod")
public class ModelComparison {

    private final ChatClient chatClient;

    public ModelComparison(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/models")
    public String model(){
        return chatClient.prompt()
                .user("""
                        Can you give me up to date list of popular language models and 
                        their context window?
                        """)
                .call()
                .content();
    }

    @GetMapping("/models/stuff-the-prompt")
    public String modelStuffThePrompt(){
        return chatClient.prompt()
                .user("""
                        Can you give me up to date list of popular language models and 
                        their context window?
                        """)
                .call()
                .content();
    }
}
