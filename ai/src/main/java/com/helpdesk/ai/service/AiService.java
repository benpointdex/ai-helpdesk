package com.helpdesk.ai.service;

import com.helpdesk.ai.tools.TicketTools;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@Data
@RequiredArgsConstructor

public class AiService {
    @Autowired
    private final TicketTools ticketTools;
    @Autowired
    private final ChatClient chatClient;

    @Value("classpath:/helpdesk-system.st")
    private Resource systemPromptResource;


        public String getResponseFromChat(String query , String conversationId){

            return this.chatClient
                    .prompt()
                    .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,conversationId))
                    .tools(ticketTools)
                    .system(systemPromptResource)
                    .user(query)
                    .call()
                    .content();

            }

}
