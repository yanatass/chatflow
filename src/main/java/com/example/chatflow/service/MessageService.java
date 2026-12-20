package com.example.chatflow.service;


import com.example.chatflow.dto.MessageDto;
import com.example.chatflow.entity.Channel;
import com.example.chatflow.entity.Message;
import com.example.chatflow.entity.User;
import com.example.chatflow.exception.NotChannelMemberException;
import com.example.chatflow.exception.NotFoundException;
import com.example.chatflow.repository.ChannelMemberRepository;
import com.example.chatflow.repository.ChannelRepository;
import com.example.chatflow.repository.MessageRepository;
import com.example.chatflow.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ChannelRepository channelRepository;
    private final ChannelMemberRepository channelMemberRepository;


    public MessageService(MessageRepository messageRepository, UserRepository userRepository, ChannelRepository channelRepository, ChannelMemberRepository channelMemberRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.channelRepository = channelRepository;
        this.channelMemberRepository = channelMemberRepository;
    }

    public MessageDto messageToDto(Message message) {
        MessageDto messageDto = new MessageDto();
        messageDto.setUsername(message.getUser().getUsername());
        messageDto.setId(message.getId());
        messageDto.setContent(message.getContent());
        messageDto.setCreatedAt(message.getCreatedAt());
        return messageDto;

    }

    @Transactional
    public MessageDto sendMessage(Long channelId, String content, String username){
       Channel channel = channelRepository.findById(channelId) .orElseThrow(() -> new NotFoundException("Channel not found"));
       User user = userRepository.findByUsername(username).orElseThrow(() -> new NotFoundException("User not found"));
       if(!channelMemberRepository.existsByUserAndChannel(user, channel)){
           throw new NotChannelMemberException("User is not a member of this channel");
       }
       Message message = new Message();
       message.setContent(content);
       message.setUser(user);
       message.setChannel(channel);
       messageRepository.saveAndFlush(message);
       return messageToDto(message);
    }

    @Transactional(readOnly = true)
    public Page<MessageDto> history(Long channelId, Pageable pageable){
        if(!channelRepository.existsById(channelId)){
            throw new NotFoundException("Channel not found");
        }
        return messageRepository.findByChannelId(channelId, pageable).map(this::messageToDto);

    }
}
