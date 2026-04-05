
package com.app.controller;

import org.springframework.web.bind.annotation.*;
import com.app.security.JwtUtil;

import com.app.model.User;
import com.app.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

 private final UserService userService;

 public AuthController(UserService userService){
  this.userService = userService;
 }

 @PostMapping("/login")
 public String login(@RequestParam String username){


  User user = userService.findByUsername(username);


  return JwtUtil.generateToken(
          user.getUsername(),
          user.getRole().name()
  );
 }
}