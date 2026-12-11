package com.groupH.chat.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SendMessageDto {
  private String receiver;

  private String email;

  @NotBlank
  private String content;
}
