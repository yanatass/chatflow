package com.example.chatflow;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
    boolean existsByUserIdAndChannelId(Long userId, Long channelId);
    Page<Message> findByChannelId(Long channelId, Pageable pageable);
}
