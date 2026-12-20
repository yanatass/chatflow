package com.example.chatflow;

import com.example.chatflow.dto.DirectMessageDto;
import com.example.chatflow.dto.DirectMessageRequest;
import com.example.chatflow.service.DirectMessageService;
import jakarta.validation.Valid;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class DirectMessageWebSocketController {
    private final SimpMessagingTemplate messagingTemplate;
    private final DirectMessageService directMessageService;
    public DirectMessageWebSocketController(SimpMessagingTemplate messagingTemplate, DirectMessageService directMessageService) {
        this.messagingTemplate = messagingTemplate;
        this.directMessageService = directMessageService;
    }
    @MessageMapping("/direct/messages")
    public void sendDirectMessage(@Valid DirectMessageRequest request, Principal principal ) {
        DirectMessageDto dto = directMessageService.sendMessage(principal.getName(), request);
        messagingTemplate.convertAndSendToUser(request.getReceiver(), "/queue/messages", dto);

    }
}
