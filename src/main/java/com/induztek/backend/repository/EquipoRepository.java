package com.induztek.backend.repository;

import com.induztek.backend.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {
    List<Equipo> findAllByOrderByIdDesc();
    boolean existsByClienteId(Integer clienteId);
}
