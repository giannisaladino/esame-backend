package com.example.fitness_esame.service;

import com.example.fitness_esame.model.Esercizio;
import com.example.fitness_esame.repository.EsercizioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EsercizioService {

    private final EsercizioRepository repository;

    public EsercizioService(EsercizioRepository repository) {
        this.repository = repository;
    }

    public List<Esercizio> getAll() {
        return repository.findAll();
    }

    public Optional<Esercizio> getById(Long id) {
        return repository.findById(id);
    }

    public Esercizio save(Esercizio esercizio) {
        return repository.save(esercizio);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
