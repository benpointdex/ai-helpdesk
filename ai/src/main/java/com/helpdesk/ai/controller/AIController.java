package com.helpdesk.ai.controller;

import com.helpdesk.ai.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")

public class AIController {


    @Autowired
    private AiService aiService;
@PostMapping
    public ResponseEntity<String> getResponse(@RequestBody String query , @RequestHeader("conversationId") String conversationId){
        return ResponseEntity.ok(aiService.getResponseFromChat(query , conversationId));

    }
}
