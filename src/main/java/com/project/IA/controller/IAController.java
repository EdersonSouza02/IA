package com.project.IA.controller;

import com.project.IA.service.Assistant;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class IAController {

    @Autowired
    OpenAiChatModel openAiChatModel;

    @Autowired
    Assistant assistant;


    @PostMapping("/chat-box")
    public String chatBox(@RequestBody String message){
        return openAiChatModel.chat(message);

    }

    @PostMapping("/assistant")
    public String assistant(@RequestBody String message){
        return assistant.chat(message);
    }



}
