package com.induztek.backend.service;

import com.induztek.backend.exception.ResourceNotFoundException;
import com.induztek.backend.model.Medicion;
import com.induztek.backend.repository.EquipoRepository;
import com.induztek.backend.repository.MedicionRepository;
import com.induztek.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MedicionService {

    private final MedicionRepository repository;
    private final EquipoRepository equipoRepository;
    private final UsuarioRepository usuarioRepository;

    public MedicionService(
            MedicionRepository repository,
            EquipoRepository equipoRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.repository = repository;
        this.equipoRepository = equipoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<Medicion> findAll() {
        return repository.findAllByOrderByIdDesc();
    }

    @Transactional(readOnly = true)
    public List<Medicion> findByEquipoId(Integer equipoId) {
        validarEquipo(equipoId);
        return repository.findAllByEquipoIdOrderByIdDesc(equipoId);
    }

    @Transactional(readOnly = true)
    public Medicion findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicion no encontrada: " + id));
    }

    @Transactional
    public Medicion create(Medicion medicion) {
        validarReferencias(medicion);
        medicion.setId(null);
        return repository.save(medicion);
    }

    @Transactional
    public Medicion update(Integer id, Medicion data) {
        Medicion medicion = findById(id);
        validarReferencias(data);
        medicion.setEquipoId(data.getEquipoId());
        medicion.setValor(data.getValor());
        medicion.setUnidad(data.getUnidad());
        medicion.setFecha(data.getFecha());
        medicion.setObservaciones(data.getObservaciones());
        medicion.setFotoUri(data.getFotoUri());
        medicion.setUsuarioId(data.getUsuarioId());
        medicion.setTecnicoNombre(data.getTecnicoNombre());
        return repository.save(medicion);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }

    private void validarReferencias(Medicion medicion) {
        validarEquipo(medicion.getEquipoId());
        Integer usuarioId = medicion.getUsuarioId();
        if (usuarioId != null && usuarioId > 0 && !usuarioRepository.existsById(usuarioId)) {
            throw new ResourceNotFoundException("Usuario no encontrado: " + usuarioId);
        }
    }

    private void validarEquipo(Integer equipoId) {
        if (equipoId == null || !equipoRepository.existsById(equipoId)) {
            throw new ResourceNotFoundException("Equipo no encontrado: " + equipoId);
        }
    }
}
