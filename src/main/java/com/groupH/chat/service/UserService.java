package com.groupH.chat.service;

import com.groupH.chat.dto.UserUpdateRequestDto;
import com.groupH.chat.entity.User;
import com.groupH.chat.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;

  public User getProfile() {
    String currentUserEmail = getCurrentUserEmail();

    return userRepository.findByEmail(currentUserEmail)
        .orElseThrow(() -> new IllegalArgumentException("User not found."));
  }

  @Transactional
  public User updateProfile(UserUpdateRequestDto request) {
    String currentUserEmail = getCurrentUserEmail();
    User user = userRepository.findByEmail(currentUserEmail)
        .orElseThrow(() -> new IllegalArgumentException("User not found."));

    if (request.getAvatar() != null) {
      user.setAvatar(request.getAvatar());
    }

    if (request.getActive() != null) {
      user.setActive(request.getActive());
    }

    return userRepository.save(user);
  }

  public String getCurrentUserEmail() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication == null || !authentication.isAuthenticated()) {
      throw new IllegalStateException("Unauthorized access.");
    }
    return authentication.getName();
  }

  public User getUserById(String id) {
    return userRepository.findUserById(Long.parseLong(id))
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "User not found"
        ));
  }
}

