package com.induztek.backend.service;

import com.induztek.backend.exception.ConflictException;
import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Equipo;
import com.induztek.backend.repository.EquipoRepository;
import com.induztek.backend.repository.MedicionRepository;
import com.induztek.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EquipoService {

    private final EquipoRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final MedicionRepository medicionRepository;

    public EquipoService(
            EquipoRepository repository,
            UsuarioRepository usuarioRepository,
            MedicionRepository medicionRepository
    ) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.medicionRepository = medicionRepository;
    }

    @Transactional(readOnly = true)
    public List<Equipo> findAll() {
        return repository.findAllByOrderByIdDesc();
    }

    @Transactional(readOnly = true)
    public Equipo findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado: " + id));
    }

    @Transactional
    public Equipo create(Equipo equipo) {
        validarCliente(equipo.getClienteId());
        equipo.setId(null);
        return repository.save(equipo);
    }

    @Transactional
    public Equipo update(Integer id, Equipo data) {
        Equipo equipo = findById(id);
        validarCliente(data.getClienteId());
        equipo.setNombre(data.getNombre());
        equipo.setCodigo(data.getCodigo());
        equipo.setUbicacion(data.getUbicacion());
        equipo.setEstado(data.getEstado());
        equipo.setClienteId(data.getClienteId());
        equipo.setClienteNombre(data.getClienteNombre());
        return repository.save(equipo);
    }

    @Transactional
    public void delete(Integer id) {
        Equipo equipo = findById(id);
        if (medicionRepository.existsByEquipoId(id)) {
            throw new ConflictException("No se puede eliminar: el equipo tiene mediciones asociadas");
        }
        repository.delete(equipo);
    }

    private void validarCliente(Integer clienteId) {
        if (clienteId != null && clienteId > 0 && !usuarioRepository.existsById(clienteId)) {
            throw new ResourceNotFoundException("Cliente no encontrado: " + clienteId);
        }
    }
}
