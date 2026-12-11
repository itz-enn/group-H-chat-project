package com.groupH.chat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
@RequiredArgsConstructor
public class ViewController {
  @GetMapping("/auth/register")
  public String showRegisterForm() {
    return "register"; // Points to register.html
  }

  @GetMapping("/auth/login")
  public String showLoginForm() {
    return "login"; // Renders login.html
  }

//  @GetMapping("/profile")
//  public String showProfileForm() {
//    return "profile";
//  }

  @GetMapping("/chat")
  public String showConversationForm() {
    return "conversation";
  }
}
