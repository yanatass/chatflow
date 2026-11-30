package com.example.chatflow;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ChannelRepository extends JpaRepository<Channel, Long> {
    boolean existsByName(String name);
}
