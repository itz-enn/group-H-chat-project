package com.groupH.chat.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Table(name = "messages")
public class Message {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String sender;

  @Column(nullable = false)
  private String receiver;

  @Column(nullable = false)
  private String content;

  @Enumerated(EnumType.STRING)
  private MessageStatus status;

  @Column(nullable = false)
  private LocalDateTime timestamp;
}


