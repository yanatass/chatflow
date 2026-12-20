package com.example.chatflow.controller;

import com.example.chatflow.service.MessageService;
import com.example.chatflow.dto.MessageDto;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class MessageController {
    private final MessageService messageService;
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }


    @PostMapping("/api/channels/{channelId}/messages")
    @ResponseStatus(HttpStatus.CREATED)
    public MessageDto sendMessage(@PathVariable Long channelId, @RequestBody @Valid MessageDto messageDto, Authentication authentication) {
        return messageService.sendMessage(channelId, messageDto.getContent(), authentication.getName());
    }

    @GetMapping("/api/channels/{channelId}/messages")
    public Page<MessageDto> history(@PathVariable Long channelId, @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable ) {
        return messageService.history(channelId, pageable);
    }
}
