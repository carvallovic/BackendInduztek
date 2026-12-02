package com.induztek.backend.repository;

import com.induztek.backend.model.Medicion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicionRepository extends JpaRepository<Medicion, Integer> {
    List<Medicion> findAllByOrderByIdDesc();
    List<Medicion> findAllByEquipoIdOrderByIdDesc(Integer equipoId);
    boolean existsByEquipoId(Integer equipoId);
    boolean existsByUsuarioId(Integer usuarioId);
}
