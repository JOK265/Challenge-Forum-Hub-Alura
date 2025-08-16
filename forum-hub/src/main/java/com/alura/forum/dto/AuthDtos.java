package com.alura.forum.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class AuthDtos {
  public record RegisterRequest(@NotBlank @Size(min=3, max=80) String username, @NotBlank @Size(min=6, max=120) String password) {}

  public record LoginRequest(@NotBlank String username, @NotBlank String password) {}

  public record AuthResponse(String token, String type) {}

}
