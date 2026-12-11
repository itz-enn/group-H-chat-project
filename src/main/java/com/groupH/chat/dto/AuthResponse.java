package com.groupH.chat.dto;

import com.groupH.chat.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class AuthResponse {
  private String token;
  private User user;
}

