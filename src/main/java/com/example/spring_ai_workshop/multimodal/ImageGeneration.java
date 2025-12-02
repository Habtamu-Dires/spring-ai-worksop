package com.example.spring_ai_workshop.multimodal;

import org.springframework.ai.image.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/image-gen")
public class ImageGeneration {

//    private final ImageModel imageModel;
//
//
//    public ImageGeneration(ImageModel imageModel){
//        this.imageModel = imageModel;
//    }
//
//    @GetMapping("/generate-image")
//    public ResponseEntity<Map<String,String>> generateImage(
//            @RequestParam(defaultValue = "A beautiful sunset over mountains") String prompt
//    ){
//        ImageOptions imageOptions = ImageOptionsBuilder.builder()
//                .model("dall-e-3")
//                .height(1024)
//                .width(1024)
//                .N(1)
//                .style("vivid")
//                .build();
//
//        ImagePrompt imagePrompt = new ImagePrompt(prompt,imageOptions);
//        ImageResponse imageResponse = imageModel.call(imagePrompt);
//
//        String url = imageResponse.getResult()
//                .getOutput()
//                .getUrl();
//
//        return ResponseEntity.ok(Map.of(
//                "prompt", prompt,
//                "image", url
//        ));
//    }
}
