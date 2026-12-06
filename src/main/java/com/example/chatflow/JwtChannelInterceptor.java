package com.example.chatflow;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JwtChannelInterceptor implements ChannelInterceptor {
        private final JwtService jwtService;

        public JwtChannelInterceptor(JwtService jwtService) {
            this.jwtService = jwtService;
        }

        @Override
        public Message<?> preSend(Message<?> message, MessageChannel channel) {
            StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
            if (accessor != null && StompCommand.CONNECT.equals(accessor.getCommand())) {
                String authHeader = accessor.getFirstNativeHeader("Authorization");
                if(authHeader == null || !authHeader.startsWith("Bearer ")) {
                    throw new IllegalArgumentException("Invalid JWT token");
                }
                try {
                    String token = authHeader.substring("Bearer ".length());
                    String username = jwtService.extractUsername(token);
                    accessor.setUser(new UsernamePasswordAuthenticationToken(username, null, List.of()));
                }catch (Exception e) {
                    throw new IllegalArgumentException("Invalid JWT token");
                }
            }
            return message;
        }
    }

