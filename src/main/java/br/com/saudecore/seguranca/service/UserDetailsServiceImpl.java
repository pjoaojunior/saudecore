package br.com.saudecore.seguranca.service;

import br.com.saudecore.usuario.entity.Usuario;
import br.com.saudecore.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuário não encontrado com o email: " + email
                ));

        // Log temporário para diagnóstico
        System.out.println("=== DIAGNÓSTICO USUARIO ===");
        System.out.println("Email: " + usuario.getEmail());
        System.out.println("Ativo: " + usuario.getAtivo());
        System.out.println("isEnabled: " + usuario.isEnabled());
        System.out.println("isAccountNonExpired: " + usuario.isAccountNonExpired());
        System.out.println("isAccountNonLocked: " + usuario.isAccountNonLocked());
        System.out.println("isCredentialsNonExpired: " + usuario.isCredentialsNonExpired());
        System.out.println("Authorities: " + usuario.getAuthorities());
        System.out.println("===========================");

        return usuario;
    }
}