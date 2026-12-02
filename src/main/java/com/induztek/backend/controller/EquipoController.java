package com.induztek.backend.controller;

import com.induztek.backend.model.Equipo;
import com.induztek.backend.service.EquipoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipo> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Equipo getById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Equipo> create(@Valid @RequestBody Equipo equipo) {
        Equipo created = service.create(equipo);
        return ResponseEntity.created(URI.create("/api/equipos/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Equipo update(@PathVariable Integer id, @Valid @RequestBody Equipo equipo) {
        return service.update(id, equipo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
