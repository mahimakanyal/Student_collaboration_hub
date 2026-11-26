
package com.sch.studentcollaborationhub;
import com.sch.studentcollaborationhub.repository.ChatMessageRepository;
import java.util.List;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final ChatMessageRepository chatMessageRepository;

    public ChatController(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message) {
        ChatMessage savedMessage =
                chatMessageRepository.save(message);

        return savedMessage;
    }

    @MessageMapping("/history")
    @SendTo("/topic/history")
    public List<ChatMessage> getHistory() {
        return chatMessageRepository.findAllByOrderByIdAsc();
    }
}
