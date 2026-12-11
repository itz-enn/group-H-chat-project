package com.groupH.chat.controller;

import com.groupH.chat.dto.SendMessageDto;
import com.groupH.chat.entity.Message;
import com.groupH.chat.entity.User;
import com.groupH.chat.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/message")
@RequiredArgsConstructor
public class MessageController {
  private final MessageService messageService;

  @PostMapping("/send")
  public ResponseEntity<?> sendMessage(@RequestBody SendMessageDto request) {
    try {
      Message message = messageService.sendMessage(request);
      System.out.println(message);
      return ResponseEntity.ok(Map.of("message", message));
    } catch (IllegalArgumentException ex) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(Map.of("error", ex.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("errorMessage", e.getMessage()));
    }
  }

  @GetMapping("/conversation")
  public ResponseEntity<?> getPaginatedConversation(
      @RequestParam String receiver,
      @RequestParam(defaultValue = "0") int page) {
    try {
      Page<Message> conversation = messageService.getPaginatedConversation(receiver, page);
      return ResponseEntity.ok(Map.of(
          "conversation", conversation.getContent(),
          "receiver", receiver,
          "currentPage", page,
          "totalPages", conversation.getTotalPages()
      ));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("errorMessage", e.getMessage()));
    }
  }

  @GetMapping("/recent-chats")
  public ResponseEntity<?> getRecentChats() {
    try {
      List<User> recentChats = messageService.getRecentChats();
      return ResponseEntity.ok(Map.of("recentChats", recentChats));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("errorMessage", e.getMessage()));
    }
  }

  @PostMapping("/delete/{messageId}")
  public ResponseEntity<?> deleteMessage(@PathVariable Long messageId) {
    try {
      messageService.deleteMessage(messageId);
      return ResponseEntity.ok(Map.of("successMessage", "Message deleted successfully."));
    } catch (IllegalArgumentException ex) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(Map.of("error", ex.getMessage()));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("errorMessage", e.getMessage()));
    }
  }
}

