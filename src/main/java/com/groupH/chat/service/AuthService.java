package com.groupH.chat.service;

import com.groupH.chat.dto.AuthResponse;
import com.groupH.chat.dto.LoginDto;
import com.groupH.chat.dto.RegisterDto;
import com.groupH.chat.entity.User;
import com.groupH.chat.repository.UserRepository;
import com.groupH.chat.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final JwtUtils jwtUtils;
  private final PasswordEncoder passwordEncoder;

  public Void register(RegisterDto request) {
    if (userRepository.existsByEmail(request.getEmail())) {
      throw new IllegalArgumentException("Email is already in use.");
    }

    if (userRepository.existsByUsername(request.getUsername())) {
      throw new IllegalArgumentException("Username is already taken.");
    }

    User user = User.builder()
        .username(request.getUsername())
        .email(request.getEmail())
        .password(passwordEncoder.encode(request.getPassword()))
        .active(true)
        .build();

    userRepository.save(user);
    return null;
  }
  
  public AuthResponse login(LoginDto request) {
    Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

    if (userOptional.isEmpty()) {
      throw new IllegalArgumentException("Invalid email or password.");
    }

    User user = userOptional.get();

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
      throw new IllegalArgumentException("Invalid email or password.");
    }

    String token = jwtUtils.generateToken(user.getEmail());

    return new AuthResponse(token, user);
  }
}
