package com.example.chatflow;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChannelService {
    private final ChannelRepository channelRepository;
    private final UserRepository userRepository;
    private final ChannelMemberRepository channelMemberRepository;
    public ChannelService(ChannelRepository channelRepository, UserRepository userRepository, ChannelMemberRepository channelMemberRepository) {
        this.channelRepository = channelRepository;
        this.userRepository = userRepository;
        this.channelMemberRepository = channelMemberRepository;
    }

    public ChannelDto channelToDto(Channel channel) {
        ChannelDto channelDto = new ChannelDto();
        channelDto.setId(channel.getId());
        channelDto.setName(channel.getName());
        channelDto.setCreatedAt(channel.getCreatedAt());
        return channelDto;
    }

    public boolean isMember(Long channelId, String username){
        Optional<User> user = userRepository.findByUsername(username);
        Optional<Channel> channel = channelRepository.findById(channelId);
        if (user.isEmpty() || channel.isEmpty()) {
            return false;
        }
        return channelMemberRepository.existsByUserAndChannel(user.get(), channel.get());
    }

    @Transactional
    public ChannelDto createChannel(String name, String username) {
        if(channelRepository.existsByName(name)){
            throw new AlreadyExistsException("Channel with name " + name + " already exists");
        }
        User owner = userRepository.findByUsername(username) .orElseThrow(() -> new NotFoundException("User " + username + " not found"));

        Channel newChannel = new Channel();
        newChannel.setName(name);
        Channel savedChannel = channelRepository.save(newChannel);

        ChannelMember channelMember = new ChannelMember();
        channelMember.setUser(owner);
        channelMember.setChannel(savedChannel);
        channelMember.setRole(Role.OWNER);
        channelMemberRepository.saveAndFlush(channelMember);
        return channelToDto(savedChannel);

    }
    @Transactional
    public List<ChannelDto> getAllChannels(){
        List<Channel> channels = channelRepository.findAll();
        List<ChannelDto> dto = new ArrayList<>();
        for(Channel channel : channels){
            dto.add(channelToDto(channel));
        }
        return dto;
    }

    public ChannelDto getChannelById(Long id){
        Channel channel = channelRepository.findById(id).orElseThrow(() -> new NotFoundException("Channel ID " + id + " not found"));
        return channelToDto(channel);
    }

    @Transactional
    public String joinChannel(Long channelId, String username) {
        User members = userRepository.findByUsername(username).orElseThrow(() -> new NotFoundException("User not found"));
        Channel channelForMember = channelRepository.findById(channelId).orElseThrow(() -> new NotFoundException("Channel not found"));
        if(channelMemberRepository.existsByUserAndChannel(members, channelForMember)){
            throw new AlreadyExistsException("User " + members.getUsername() + " already exists in the channel " + channelForMember.getName());
        }
        ChannelMember member = new ChannelMember();
        member.setChannel(channelForMember);
        member.setUser(members);
        member.setRole(Role.MEMBER);
        channelMemberRepository.save(member);
        return "You joined the channel successfully";
    }








}
