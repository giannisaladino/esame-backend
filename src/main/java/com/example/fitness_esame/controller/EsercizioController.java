package com.example.fitness_esame.controller;

import com.example.fitness_esame.model.Esercizio;
import com.example.fitness_esame.service.EsercizioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/esercizi")
public class EsercizioController {

    private final EsercizioService service;

    public EsercizioController(EsercizioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Esercizio> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Esercizio> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(esercizio -> ResponseEntity.ok(esercizio))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Esercizio> create(@Valid @RequestBody Esercizio esercizio) {
        Esercizio saved = service.save(esercizio);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Esercizio> update(@PathVariable Long id, @Valid @RequestBody Esercizio esercizio) {
        return service.getById(id).map(existing -> {
            // Aggiorna i campi
            existing.setNome(esercizio.getNome());
            existing.setGruppoMuscolare(esercizio.getGruppoMuscolare());
            existing.setStrumenti(esercizio.getStrumenti());
            existing.setDescrizione(esercizio.getDescrizione());
            existing.setDifficolta(esercizio.getDifficolta());
            existing.setTempoEsecuzione(esercizio.getTempoEsecuzione());
            Esercizio updated = service.save(existing);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.getById(id).map(existing -> {
            service.delete(id);
            return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
        }).orElse(ResponseEntity.notFound().build());
    }
}

