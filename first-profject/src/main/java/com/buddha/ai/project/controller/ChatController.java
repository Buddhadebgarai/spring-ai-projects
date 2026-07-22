package com.buddha.ai.project.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping
public class ChatController {


    private ChatClient chatClient;



    public ChatController(ChatClient.Builder builder)
    {
        this.chatClient  = builder.build();
    }


    @GetMapping("/chat")
    public ResponseEntity<?> chat(@RequestParam(name = "q") String query)
    {
                log.info("Initiating Chat to LLM");
                var response = this.chatClient.prompt(query).call().content();
                return  ResponseEntity.ok(response);
    }
}