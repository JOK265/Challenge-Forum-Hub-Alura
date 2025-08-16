package com.alura.forum.controller;


import com.alura.forum.dto.AuthDtos;
import com.alura.forum.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController @RequestMapping("/auth")
public class AuthController {
  private final AuthService authService;

  public AuthController(AuthService authService) {
      this.authService = authService;
  }

  @PostMapping("/register")
  public ResponseEntity<Void> register(@RequestBody @Valid AuthDtos.RegisterRequest req) {
      authService.register(req); return ResponseEntity.ok().build();
  }

  @PostMapping("/login")
  public ResponseEntity<AuthDtos.AuthResponse> login(@RequestBody @Valid AuthDtos.LoginRequest req) {
      String token = authService.login(req); return ResponseEntity.ok(new AuthDtos.AuthResponse(token, "Bearer"));
  }
}
