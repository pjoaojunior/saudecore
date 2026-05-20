package br.com.saudecore.seguranca.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TokenResponse {

    private String token;
    private String tipo;
    private String email;
    private long expiracaoMs;

    // Construtor de conveniência
    public static TokenResponse of(String token, String email, long expiracaoMs) {
        return new TokenResponse(token, "Bearer", email, expiracaoMs);
    }
}