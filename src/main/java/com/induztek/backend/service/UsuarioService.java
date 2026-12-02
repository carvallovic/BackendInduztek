package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.exception.UnauthorizedException;
import com.induztek.backend.model.Usuario;
import com.induztek.backend.repository.EquipoRepository;
import com.induztek.backend.repository.MedicionRepository;
import com.induztek.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final EquipoRepository equipoRepository;
    private final MedicionRepository medicionRepository;

    public UsuarioService(
            UsuarioRepository repository,
            EquipoRepository equipoRepository,
            MedicionRepository medicionRepository
    ) {
        this.repository = repository;
        this.equipoRepository = equipoRepository;
        this.medicionRepository = medicionRepository;
    }

    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return repository.findAllByOrderByIdDesc();
    }

    @Transactional(readOnly = true)
    public Usuario findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public Usuario login(String correo, String contrasena) {
        return repository.findByCorreoIgnoreCaseAndContrasena(correo, contrasena)
                .orElseThrow(() -> new UnauthorizedException("Correo o contrasena incorrectos"));
    }

    @Transactional
    public Usuario create(Usuario usuario) {
        if (repository.existsByCorreoIgnoreCase(usuario.getCorreo())) {
            throw new ConflictException("El correo ya esta registrado: " + usuario.getCorreo());
        }
        usuario.setId(null);
        return repository.save(usuario);
    }

    @Transactional
    public Usuario update(Integer id, Usuario data) {
        Usuario usuario = findById(id);
        if (repository.existsByCorreoIgnoreCaseAndIdNot(data.getCorreo(), id)) {
            throw new ConflictException("El correo ya esta registrado: " + data.getCorreo());
        }
        usuario.setNombre(data.getNombre());
        usuario.setCorreo(data.getCorreo());
        usuario.setContrasena(data.getContrasena());
        usuario.setPerfil(data.getPerfil());
        return repository.save(usuario);
    }

    @Transactional
    public void delete(Integer id) {
        Usuario usuario = findById(id);
        if (equipoRepository.existsByClienteId(id) || medicionRepository.existsByUsuarioId(id)) {
            throw new ConflictException("No se puede eliminar: el usuario esta asociado a equipos o mediciones");
        }
        repository.delete(usuario);
    }
}
