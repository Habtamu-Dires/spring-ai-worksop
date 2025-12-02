package com.example.spring_ai_workshop.output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vacations")
public class VacationPlan {

    private final ChatClient chatClient;

    public VacationPlan(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/structured")
    public Itinerary structured(){
        return chatClient.prompt()
                .user("What are the top five cities in Ethiopia. Give me a list of things to do?")
                .call()
                .entity(Itinerary.class);
    }

}
