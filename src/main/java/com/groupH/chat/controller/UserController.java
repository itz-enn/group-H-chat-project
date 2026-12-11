package com.groupH.chat.controller;

import com.groupH.chat.dto.UserUpdateRequestDto;
import com.groupH.chat.entity.User;
import com.groupH.chat.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @GetMapping("/user")
  public String getProfile(Model model) {
    try {
      User profile = userService.getProfile();
      model.addAttribute("profile", profile);
      return "profile"; // Renders profile.html
    } catch (Exception e) {
      model.addAttribute("errorMessage", "Failed to load profile. Please try again.");
      return "error"; // Redirect to error page or show error message
    }
  }

  @PostMapping("/update")
  public String updateProfile(@Valid @ModelAttribute("profile") UserUpdateRequestDto request,
                              RedirectAttributes redirectAttributes) {
    try {
      User updatedProfile = userService.updateProfile(request);
      redirectAttributes.addFlashAttribute("successMessage", "Profile updated successfully!");
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("errorMessage", "Failed to update profile. Please try again.");
    }
    return "redirect:/profile"; // Redirect to the profile page
  }

}

