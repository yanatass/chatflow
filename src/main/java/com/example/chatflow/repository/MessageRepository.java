package com.example.chatflow.repository;

import com.example.chatflow.entity.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
    boolean existsByUserIdAndChannelId(Long userId, Long channelId);
    Page<Message> findByChannelId(Long channelId, Pageable pageable);
}
