package com.chatbot;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @GetMapping
    public String chat(@RequestParam String message) {
        return ResponseGenerator.getResponse(message);
    }
}
