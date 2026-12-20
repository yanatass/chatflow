package com.example.chatflow.listener;

import com.example.chatflow.service.PresenceService;
import com.example.chatflow.dto.PresenceStatus;
import com.example.chatflow.dto.PresenceEventDto;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class PresenceEventListener {
    private final PresenceService presenceService;
    private final SimpMessagingTemplate messagingTemplate;
    public PresenceEventListener(PresenceService presenceService, SimpMessagingTemplate messagingTemplate) {
        this.presenceService = presenceService;
        this.messagingTemplate = messagingTemplate;
    }

    @EventListener
    public void handleConnect(SessionConnectedEvent event) {
        if(event.getUser() == null) {
            return;
        }
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        if(presenceService.userConnected(event.getUser().getName(), accessor.getSessionId())){
            PresenceEventDto dto = new PresenceEventDto();
            dto.setUsername(event.getUser().getName());
            dto.setStatus(PresenceStatus.ONLINE);
            messagingTemplate.convertAndSend("/topic/presence", dto);
        }
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {
        if(event.getUser() == null) {
            return;
        }
        if(presenceService.userDisconnected(event.getUser().getName(), event.getSessionId())){
            PresenceEventDto dto = new PresenceEventDto();
            dto.setUsername(event.getUser().getName());
            dto.setStatus(PresenceStatus.OFFLINE);
            messagingTemplate.convertAndSend("/topic/presence", dto);
        }
    }
    }



