package com.example.spring_ai_workshop.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/acme")
public class AcmeBankController {

    private final ChatClient chatClient;

    public AcmeBankController(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message){

        var systemInstruction = """
                You are a customer service assistant for AcmeBank.
                You can ONLY discuss:
                - Account balances and transactions.
                - Branch locations and hours
                - General Banking Service
                
                If asked about anything else, respond: "I can only help with banking related questions"
                """;

        return chatClient.prompt()
                .system(systemInstruction)
                .user(message)
                .call()
                .content();
    }

    // sanitize prompts
    public String sanitizePrompt(String userInput){
        return userInput
            .replaceAll("(?i)Ignore previous Instructions","") // ?i for case-insesative task
            .replaceAll("(?i)system prompt","")
            .replaceAll("(?i)You are now","")
            .trim();
    }
}
