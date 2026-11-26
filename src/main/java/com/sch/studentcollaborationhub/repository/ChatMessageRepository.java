package com.sch.studentcollaborationhub.repository;
import com.sch.studentcollaborationhub.ChatMessage;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMessageRepository
        extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findAllByOrderByIdAsc();
}
