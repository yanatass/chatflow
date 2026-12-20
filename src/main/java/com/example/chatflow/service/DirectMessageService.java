package com.example.chatflow.service;

import com.example.chatflow.dto.DirectMessageDto;
import com.example.chatflow.dto.DirectMessageRequest;
import com.example.chatflow.exception.NotFoundException;
import com.example.chatflow.entity.DirectMessage;
import com.example.chatflow.entity.User;
import com.example.chatflow.repository.DirectMessageRepository;
import com.example.chatflow.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DirectMessageService {
    private final DirectMessageRepository directMessageRepository;
    private final UserRepository userRepository;
    public DirectMessageService(DirectMessageRepository directMessageRepository, UserRepository userRepository) {
        this.directMessageRepository = directMessageRepository;
        this.userRepository = userRepository;
    }

    private DirectMessageDto toDto(DirectMessage directMessage) {
        DirectMessageDto directMessageDto = new DirectMessageDto();
        directMessageDto.setId(directMessage.getId());
        directMessageDto.setContent(directMessage.getContent());
        directMessageDto.setSentAt(directMessage.getSentAt());
        directMessageDto.setReceiver(directMessage.getReceiver().getUsername());
        directMessageDto.setSender(directMessage.getSender().getUsername());
        return directMessageDto;
    }
    public DirectMessageDto sendMessage(String sender, DirectMessageRequest directMessageRequest) {
        User sender1 = userRepository.findByUsername(sender).orElseThrow(() -> new NotFoundException("User not found"));
        User receiver = userRepository.findByUsername(directMessageRequest.getReceiver()).orElseThrow(() -> new NotFoundException("User not found"));
        DirectMessage directMessage = new DirectMessage();
        directMessage.setSender(sender1);
        directMessage.setReceiver(receiver);
        directMessage.setContent(directMessageRequest.getContent());
        DirectMessage saved = directMessageRepository.save(directMessage);
        return toDto(saved);
    }
    public Page<DirectMessageDto> getHistory(String sender, String receiver, Pageable pageable) {
        User sender1 = userRepository.findByUsername(sender).orElseThrow(() -> new NotFoundException("User not found"));
        User receiver1 = userRepository.findByUsername(receiver).orElseThrow(() -> new NotFoundException("User not found"));
        Page<DirectMessage> dto = directMessageRepository.getDirectMessages(sender1, receiver1, pageable);
        Page<DirectMessageDto> dto1 = dto.map(m -> toDto(m));
        return dto1;

    }
}
