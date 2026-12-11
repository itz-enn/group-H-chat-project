package com.groupH.chat.repository;

import com.groupH.chat.entity.Message;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
  @Query("""
          SELECT m 
          FROM Message m 
          WHERE (m.sender = :user1 AND m.receiver = :user2) 
             OR (m.sender = :user2 AND m.receiver = :user1)
          ORDER BY m.timestamp ASC
      """)
  Page<Message> findConversation(String user1, String user2, Pageable pageable);


  @Modifying
  @Transactional
  @Query("UPDATE Message m SET m.status = 'READ' " +
      "WHERE m.sender = :sender " +
      "AND m.receiver = :receiver " +
      "AND m.status != 'READ'")
  void markUnreadMessagesAsRead(@Param("sender") String sender, @Param("receiver") String receiver);

  @Transactional()
  @Query("""
          SELECT DISTINCT 
              CASE 
                  WHEN m.sender = :userId THEN m.receiver
                  ELSE m.sender
              END
          FROM Message m
          WHERE m.sender = :userId OR m.receiver = :userId
          ORDER BY m.timestamp DESC
      """)
  List<String> findRecentChatsByUser(@Param("userId") String userId);


}

