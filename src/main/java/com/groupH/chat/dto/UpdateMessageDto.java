package com.groupH.chat.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateMessageDto {
  @NotBlank
  private String content;
}
