package com.alura.forum.service;


import com.alura.forum.domain.Usuario;
import com.alura.forum.dto.AuthDtos;
import com.alura.forum.repository.UsuarioRepository;
import com.alura.forum.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwt;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder encoder, AuthenticationManager authManager, JwtUtil jwt) {
        this.usuarioRepository = usuarioRepository;
        this.encoder = encoder;
        this.authManager = authManager;
        this.jwt = jwt;
    }

    public void register(AuthDtos.RegisterRequest req) {
        if(usuarioRepository.existsByUsername(req.username())) throw new IllegalArgumentException("Username já utilizado");

        var u = new Usuario(req.username(), encoder.encode(req.password()));
        usuarioRepository.save(u);
    }

    public String login(AuthDtos.LoginRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        return jwt.generateToken(req.username());
    }
}
