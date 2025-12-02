package com.example.spring_ai_workshop.multimodal;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pdfs")
public class PdfReader {

    private final ChatClient chatClient;
    @Value("classpath:/pdfs/math_mcq_graphs.pdf")
    private Resource samplePdf;

    public PdfReader(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/answer")
    public String imageToText(){
        return chatClient.prompt()
                .user(u -> {
                    u.text("Please answer the following question with short explanation?");
                    u.media(new Media(new MimeType("application", "pdf"), samplePdf));
                })
                .call()
                .content();
    }
}
