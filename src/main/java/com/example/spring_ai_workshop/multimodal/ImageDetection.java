package com.example.spring_ai_workshop.multimodal;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/images")
public class ImageDetection {

    private final ChatClient chatClient;
    @Value("classpath:/images/catHBD to messi.png")
    private Resource sampleImage;

    public ImageDetection(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/image-to-text")
    public String imageToText(){
        return chatClient.prompt()
                .user(u -> {
                    u.text("Please describe what you see in the following image?");
                    u.media(MimeTypeUtils.IMAGE_PNG,sampleImage);
                })
                .call()
                .content();
    }
}
