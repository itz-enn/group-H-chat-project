package com.groupH.chat.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
//@Builder
@Getter
@Setter
@NoArgsConstructor  // Generates a no-args constructor
@AllArgsConstructor
public class LoginDto {

  @NotBlank
  private String email;

  @NotBlank
  private String password;
}

