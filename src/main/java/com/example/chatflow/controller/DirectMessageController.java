package com.example.chatflow.controller;

import com.example.chatflow.dto.DirectMessageDto;
import com.example.chatflow.service.DirectMessageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/direct-messages")
public class DirectMessageController {
    private final DirectMessageService directMessageService;
    public DirectMessageController(DirectMessageService directMessageService) {
        this.directMessageService = directMessageService;
    }

    @GetMapping("/{username}")
    public Page<DirectMessageDto> getHistory(@PathVariable String username, Principal principal, @PageableDefault Pageable pageable) {
        return directMessageService.getHistory(principal.getName(), username, pageable);
    }
}
