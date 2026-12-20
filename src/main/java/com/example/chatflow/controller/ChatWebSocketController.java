package com.example.chatflow.controller;

import com.example.chatflow.service.MessageService;
import com.example.chatflow.dto.MessageDto;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageExceptionHandler;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class ChatWebSocketController {
    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatWebSocketController(MessageService messageService, SimpMessagingTemplate messagingTemplate) {
        this.messageService = messageService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/channels/{channelId}/messages")// отвечает за получение сообщение от клиента
    public void sendMessage(@DestinationVariable Long channelId, String content, Principal principal) {
        MessageDto dto = messageService.sendMessage(channelId, content, principal.getName());  //сохраняет сообщение в базе и не будет дубликата
        messagingTemplate.convertAndSend("/topic/channels/" + channelId, dto); //отправляет сообщение всем кто подписан на канал

    }
    @MessageExceptionHandler
    @SendToUser("/queue/errors")       //сообщение ошибки для юзера лично
    public String handleError(Exception e) {
        return e.getMessage();   // текст ошибки из исключения
    }
}
