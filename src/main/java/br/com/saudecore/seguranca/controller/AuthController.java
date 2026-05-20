package br.com.saudecore.seguranca.controller;

import br.com.saudecore.seguranca.dto.LoginRequest;
import br.com.saudecore.seguranca.dto.TokenResponse;
import br.com.saudecore.seguranca.jwt.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Endpoints de login e geração de token JWT")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @Value("${saudecore.jwt.expiracao-ms}")
    private long expiracaoMs;

    @PostMapping("/login")
    @Operation(summary = "Realiza login e retorna token JWT")
    public ResponseEntity<TokenResponse> login(
            @Valid @RequestBody LoginRequest request) {

        // Autentica — lança exceção se email/senha inválidos
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getSenha()
                )
        );

        // Carrega o usuário e gera o token
        UserDetails userDetails = userDetailsService
                .loadUserByUsername(request.getEmail());

        String token = jwtUtil.gerarToken(userDetails);

        return ResponseEntity.ok(
                TokenResponse.of(token, request.getEmail(), expiracaoMs)
        );
    }
}