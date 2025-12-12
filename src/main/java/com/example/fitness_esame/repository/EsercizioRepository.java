package com.example.fitness_esame.repository;

import com.example.fitness_esame.model.Esercizio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EsercizioRepository extends JpaRepository<Esercizio, Long> {
}

