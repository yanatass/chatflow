package com.example.chatflow;

import com.example.chatflow.dto.DirectMessageDto;
import com.example.chatflow.dto.DirectMessageRequest;
import com.example.chatflow.entity.DirectMessage;
import com.example.chatflow.entity.User;
import com.example.chatflow.exception.NotFoundException;
import com.example.chatflow.repository.DirectMessageRepository;
import com.example.chatflow.repository.UserRepository;
import com.example.chatflow.service.DirectMessageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DirectMessageServiceTest {
    @InjectMocks
    private DirectMessageService directMessageService;
    @Mock
    private DirectMessageRepository messageRepository;
    @Mock
    private UserRepository userRepository;

    @Test
    void shouldThrowExceptionWhenSenderNotFound() {
        DirectMessageRequest request = new DirectMessageRequest();
        request.setReceiver("bob");
        request.setContent("Hello");
        when(userRepository.findByUsername("ann")).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> directMessageService.sendMessage("ann", request));
        verifyNoInteractions(messageRepository);
    }
    @Test
    void shouldThrowExceptionWhenReceiverNotFound(){
        DirectMessageRequest request = new DirectMessageRequest();
        request.setReceiver("bob");
        request.setContent("Hello");
        User sender = new User();
        sender.setUsername("ann");
        when(userRepository.findByUsername(sender.getUsername())).thenReturn(Optional.of(sender));
        when(userRepository.findByUsername("bob")).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> directMessageService.sendMessage("ann", request));
        verifyNoInteractions(messageRepository);
    }
    @Test
    void shouldSendMessageSuccessfully(){
        User sender = new User();
        sender.setUsername("ann");
        User receiver = new User();
        receiver.setUsername("bob");
        DirectMessageRequest request = new DirectMessageRequest();
        request.setReceiver(receiver.getUsername());
        request.setContent("Hello");
        when(userRepository.findByUsername(sender.getUsername())).thenReturn(Optional.of(sender));
        when(userRepository.findByUsername(receiver.getUsername())).thenReturn(Optional.of(receiver));
        when(messageRepository.save(any(DirectMessage.class))).thenAnswer(invocation -> invocation.getArgument(0));
        DirectMessageDto result = directMessageService.sendMessage("ann", request);

        assertEquals("ann", result.getSender());
        assertEquals("bob", result.getReceiver());
        assertEquals("Hello", result.getContent());

        verify(messageRepository).save(any(DirectMessage.class));


    }

    @Test
    void shouldReturnConversationHistory(){
        User sender = new User();
        sender.setUsername("ann");
        User receiver = new User();
        receiver.setUsername("bob");
        DirectMessageRequest request = new DirectMessageRequest();
        request.setReceiver(receiver.getUsername());
        request.setContent("Hello");
        when(userRepository.findByUsername(sender.getUsername())).thenReturn(Optional.of(sender));
        when(userRepository.findByUsername(receiver.getUsername())).thenReturn(Optional.of(receiver));
        when(messageRepository.save(any(DirectMessage.class))).thenAnswer(k -> k.getArgument(0));
        DirectMessageDto result = directMessageService.sendMessage("ann", request);
        assertEquals("ann", result.getSender());
        assertEquals("bob", result.getReceiver());
        assertEquals("Hello", result.getContent());
        verify(messageRepository).save(any(DirectMessage.class));

    }

}
