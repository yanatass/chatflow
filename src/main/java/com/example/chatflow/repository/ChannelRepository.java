package com.example.chatflow.repository;

import com.example.chatflow.entity.Channel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ChannelRepository extends JpaRepository<Channel, Long> {
    boolean existsByName(String name);
}
