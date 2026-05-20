package br.com.saudecore.usuario.dto;

import br.com.saudecore.usuario.entity.PerfilUsuario;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private PerfilUsuario perfil;  // CORREÇÃO 3 — era String experiencia, não existia na entidade
}