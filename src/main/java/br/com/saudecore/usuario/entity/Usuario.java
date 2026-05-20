package br.com.saudecore.usuario.entity;

import br.com.saudecore.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "usuario")

public class Usuario extends BaseEntity implements UserDetails {
	
	private static final long serialVersionUID = 1L;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false,unique = true, length = 150)
	private String email;
	
	@Column(nullable = false, length = 255)
	private String senha;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private PerfilUsuario perfil;
	
	// -------------------------------------------------------
    // Implementação do UserDetails — contrato Spring Security
    // -------------------------------------------------------
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities(){
		// Converte o perfil em uma authority do Spring Security
		return List.of(new SimpleGrantedAuthority("ROLE_" + perfil.name()));
	}
	
	@Override
	public String getPassword() {
		return this.senha;
	}
	
	@Override
	public String getUsername() {
		return this.email; //usamos email como identificador
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}
	
	@Override
	public boolean isAccountNonLocked() {
		return true;
	}
	
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}
	
	@Override
    public boolean isEnabled() {
        return getAtivo(); // delega para o campo ativo da BaseEntity
    }
	
}
