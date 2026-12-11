package com.groupH.chat.service;

import com.groupH.chat.dto.SendMessageDto;
import com.groupH.chat.entity.Message;
import com.groupH.chat.entity.MessageStatus;
import com.groupH.chat.entity.User;
import com.groupH.chat.repository.MessageRepository;
import com.groupH.chat.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageService {

  private final MessageRepository messageRepository;
  private final UserService userService;
  private final UserRepository userRepository;

  @Transactional
  public Message sendMessage(SendMessageDto request) {
    User loggedInUser = userService.getProfile();

    // If email is provided, create a new conversation
    if (request.getEmail() != null && !request.getEmail().isBlank()) {
      User newReceiver = userRepository.findByEmail(request.getEmail())
          .orElseThrow(() -> new IllegalArgumentException("User not found"));

      request.setReceiver(String.valueOf(newReceiver.getId()));
    }

    Message message = Message.builder()
        .sender(String.valueOf(loggedInUser.getId()))
        .receiver(request.getReceiver())
        .content(request.getContent())
        .status(MessageStatus.SENT)
        .timestamp(LocalDateTime.now())
        .build();

    return messageRepository.save(message);
  }

  @Transactional
  public Page<Message> getPaginatedConversation(String receiver, int page) {
    User loggedInUser = userService.getProfile();
    String sender = String.valueOf(loggedInUser.getId());

    messageRepository.markUnreadMessagesAsRead(sender, receiver);

    return messageRepository.findConversation(sender, receiver, PageRequest.of(page, 30, Sort.by(Sort.Direction.ASC, "timestamp")));
  }

  public List<User> getRecentChats() {
    String loggedInUserId = String.valueOf(userService.getProfile().getId());
    List<String> recentChatUserIds = messageRepository.findRecentChatsByUser(loggedInUserId);


    return recentChatUserIds.stream()
        .map(userService::getUserById)
        .collect(Collectors.toList());
  }

  @Transactional
  public void deleteMessage(Long messageId) {
    if (!messageRepository.existsById(messageId)) {
      throw new IllegalArgumentException("Message not found");
    }
    messageRepository.deleteById(messageId);
  }
}


