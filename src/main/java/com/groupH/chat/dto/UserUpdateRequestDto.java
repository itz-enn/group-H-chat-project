package com.groupH.chat.dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateRequestDto {
  private String avatar;  // URL or Base64 encoded string

  private Boolean active;
}

