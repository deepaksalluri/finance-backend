
package com.app.controller;

import org.springframework.web.bind.annotation.*;
import com.app.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

 @PostMapping("/login")
 public String login(@RequestParam String username){

  String role;

  if(username.equalsIgnoreCase("admin")){
   role = "ADMIN";
  } else if(username.equalsIgnoreCase("analyst")){
   role = "ANALYST";
  } else {
   role = "VIEWER";
  }

  return JwtUtil.generateToken(username, role);
 }
}