package com.example.chatflow;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ChannelMemberRepository extends JpaRepository<ChannelMember, Long> {
    boolean existsByUserAndChannel(User user, Channel channel);
}
