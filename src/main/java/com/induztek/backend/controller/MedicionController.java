package com.induztek.backend.controller;

import com.induztek.backend.model.Medicion;
import com.induztek.backend.service.MedicionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/mediciones")
public class MedicionController {

    private final MedicionService service;

    public MedicionController(MedicionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Medicion> getAll() {
        return service.findAll();
    }

    @GetMapping("/equipo/{equipoId}")
    public List<Medicion> getByEquipo(@PathVariable Integer equipoId) {
        return service.findByEquipoId(equipoId);
    }

    @GetMapping("/{id}")
    public Medicion getById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Medicion> create(@Valid @RequestBody Medicion medicion) {
        Medicion created = service.create(medicion);
        return ResponseEntity.created(URI.create("/api/mediciones/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Medicion update(@PathVariable Integer id, @Valid @RequestBody Medicion medicion) {
        return service.update(id, medicion);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
