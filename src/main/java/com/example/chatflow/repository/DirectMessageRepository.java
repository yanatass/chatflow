package com.example.chatflow.repository;

import com.example.chatflow.entity.DirectMessage;
import com.example.chatflow.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DirectMessageRepository extends JpaRepository<DirectMessage, Long> {
    @Query("SELECT m FROM DirectMessage m WHERE " + "(m.sender = :first AND m.receiver = :second) OR " + "(m.sender = :second AND m.receiver = :first)")
    Page<DirectMessage> getDirectMessages(@Param("first") User first, @Param("second") User second, Pageable pageable);
}
