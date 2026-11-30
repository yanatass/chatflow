package com.example.chatflow;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/channels")
public class ChannelController {
    private final ChannelService channelService;
    public ChannelController(ChannelService channelService) {
        this.channelService = channelService;
    }

    @GetMapping
    public List<ChannelDto> getAllChannels() {
        return channelService.getAllChannels();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChannelDto createChannel(@RequestBody @Valid CreateChannelRequest request) {
        return channelService.createChannel(request.getName(), request.getUsername());
    }

    @PostMapping("/{channelId}/join")
    public String joinChannel(@PathVariable Long channelId, @RequestParam Long userId) {
        return channelService.joinChannel(channelId, userId);
    }

    @GetMapping("{channelId}/getInfo")
    public ChannelDto getChannelById(@PathVariable Long channelId) {
        return channelService.getChannelById(channelId);

    }





}
