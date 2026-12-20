package com.example.chatflow.controller;

import com.example.chatflow.dto.ChannelDto;
import com.example.chatflow.dto.CreateChannelRequest;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/channels")
public class ChannelController {
    private final CreateChannelRequest.ChannelService channelService;
    public ChannelController(CreateChannelRequest.ChannelService channelService) {
        this.channelService = channelService;
    }

    @GetMapping
    public List<ChannelDto> getAllChannels() {
        return channelService.getAllChannels();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChannelDto createChannel(@RequestBody @Valid CreateChannelRequest request, Authentication authentication) {
        return channelService.createChannel(request.getName(), authentication.getName());
    }

    @PostMapping("/{channelId}/join")
    @ResponseStatus(HttpStatus.CREATED)
    public String joinChannel(@PathVariable Long channelId, Authentication authentication) {
        return channelService.joinChannel(channelId, authentication.getName());
    }

    @GetMapping("{channelId}/getInfo")
    public ChannelDto getChannelById(@PathVariable Long channelId) {
        return channelService.getChannelById(channelId);

    }





}
