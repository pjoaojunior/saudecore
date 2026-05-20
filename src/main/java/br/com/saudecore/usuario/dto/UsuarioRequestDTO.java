package br.com.saudecore.usuario.dto;

import br.com.saudecore.usuario.entity.PerfilUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRequestDTO {

    @NotBlank(message = "O nome é obrigatório!")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório!")
    @Email(message = "Formato de e-mail inválido")  // CORREÇÃO 1 — estava faltando
    @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres")
    private String email;

    @NotBlank(message = "A senha é obrigatória!")
    @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")  // CORREÇÃO 2 — sem tamanho mínimo qualquer senha era aceita
    private String senha;

    @NotNull(message = "O perfil é obrigatório!")  // CORREÇÃO 3 — era String experiencia, não existia na entidade
    private PerfilUsuario perfil;
}