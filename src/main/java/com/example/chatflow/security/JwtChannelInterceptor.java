package com.example.chatflow.security;

import com.example.chatflow.dto.CreateChannelRequest;
import com.example.chatflow.exception.NotChannelMemberException;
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
        private final CreateChannelRequest.ChannelService channelService;

        public JwtChannelInterceptor(JwtService jwtService, CreateChannelRequest.ChannelService channelService) {
            this.jwtService = jwtService;
            this.channelService = channelService;
        }

        @Override
        public Message<?> preSend(Message<?> message, MessageChannel channel) {
            StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
            if (accessor != null && (StompCommand.CONNECT.equals(accessor.getCommand()) || StompCommand.STOMP.equals(accessor.getCommand()))) {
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

            else if (accessor != null && StompCommand.SUBSCRIBE.equals(accessor.getCommand())) {
                String address = accessor.getDestination();
                if (accessor.getUser() == null) {
                    throw new IllegalArgumentException("User not logged in");
                }

                if (address == null) {
                    throw new IllegalArgumentException("Invalid destination");
                }

                if (address.equals("/user/queue/messages") || address.equals("/user/queue/errors") || address.equals("/topic/presence")) {
                    return message;
                }

                if (address.startsWith("/topic/channels/")) {
                    String id = address.substring("/topic/channels/".length());
                    Long channelId;
                    try {
                        channelId = Long.parseLong(id);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid channel ID");
                    }
                    String username = accessor.getUser().getName();
                    if (!channelService.isMember(channelId, username)) {
                        throw new NotChannelMemberException("Not a member of this channel");
                    }
                    return message;
                }
                throw new IllegalArgumentException("Access denied");
            }
            else if (accessor != null && StompCommand.SEND.equals(accessor.getCommand())) {
                String address = accessor.getDestination();
                if (accessor.getUser() == null) {
                    throw new IllegalArgumentException("User not logged in");
                }

                if (address == null) {
                    throw new IllegalArgumentException("Invalid destination");
                }

                if (address.equals("/app/direct/messages") || address.matches("/app/channels/\\d+/messages")) {
                    return message;
                }

                throw new IllegalArgumentException("Access denied");
            }
            return message;

        }


}






