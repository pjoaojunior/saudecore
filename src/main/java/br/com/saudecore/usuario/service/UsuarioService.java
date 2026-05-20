package br.com.saudecore.usuario.service;

import br.com.saudecore.usuario.dto.UsuarioRequestDTO;
import br.com.saudecore.usuario.dto.UsuarioResponseDTO;
import br.com.saudecore.usuario.entity.PerfilUsuario;
import br.com.saudecore.usuario.entity.Usuario;
import br.com.saudecore.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // -------------------------------------------------------
    // Cadastrar
    // -------------------------------------------------------
    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("E-mail já cadastrado!");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(dto.getPerfil() != null
                ? dto.getPerfil()
                : PerfilUsuario.RECEPCIONISTA);

        Usuario salvo = usuarioRepository.save(usuario);
        return toDTO(salvo);
    }

    // -------------------------------------------------------
    // Listar todos
    // -------------------------------------------------------
    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // -------------------------------------------------------
    // Buscar por ID
    // -------------------------------------------------------
    public UsuarioResponseDTO buscarPorId(Long id) {
        Usuario usuario = buscarOuLancarErro(id);
        return toDTO(usuario);
    }

    // -------------------------------------------------------
    // Atualizar
    // -------------------------------------------------------
    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = buscarOuLancarErro(id);

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());

        // Só atualiza a senha se uma nova for informada
        if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
            usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        }

        if (dto.getPerfil() != null) {
            usuario.setPerfil(dto.getPerfil());
        }

        Usuario salvo = usuarioRepository.save(usuario);
        return toDTO(salvo);
    }

    // -------------------------------------------------------
    // Soft delete — marca ativo = false
    // -------------------------------------------------------
    public void desativar(Long id) {
        Usuario usuario = buscarOuLancarErro(id);
        usuario.setAtivo(false);
        usuarioRepository.save(usuario);
    }

    // -------------------------------------------------------
    // Utilitários privados
    // -------------------------------------------------------

    // Busca o usuário ou lança exceção se não encontrar
    private Usuario buscarOuLancarErro(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Usuário não encontrado com id: " + id));
    }

    // Converte entidade para DTO — evita repetição de código
    private UsuarioResponseDTO toDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil()
        );
    }
}