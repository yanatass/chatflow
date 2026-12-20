package com.example.chatflow.controller;

import com.example.chatflow.service.PresenceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/presence")
public class PresenceController {
    private final PresenceService presenceService;
    public PresenceController(PresenceService presenceService) {
        this.presenceService = presenceService;
    }

    @GetMapping
    public Set<String> getOnlineUsers() {
        return presenceService.getOnlineUsers();
    }

}
