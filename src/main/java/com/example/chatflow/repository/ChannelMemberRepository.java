package com.example.chatflow.repository;

import com.example.chatflow.entity.Channel;
import com.example.chatflow.entity.ChannelMember;
import com.example.chatflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChannelMemberRepository extends JpaRepository<ChannelMember, Long> {
    boolean existsByUserAndChannel(User user, Channel channel);
}
