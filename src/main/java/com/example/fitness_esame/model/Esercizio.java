package com.example.fitness_esame.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
public class Esercizio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome obbligatorio")
    @Size(min = 3, message = "Nome minimo 3 caratteri")
    private String nome;

    @NotBlank(message = "Gruppo muscolare obbligatorio")
    private String gruppoMuscolare;

    @ElementCollection
    @Size(min = 1, message = "Almeno uno strumento richiesto")
    private List<@NotBlank String> strumenti;

    @NotBlank(message = "Descrizione obbligatoria")
    @Size(min = 10, message = "Descrizione minimo 10 caratteri")
    private String descrizione;

    @Min(value = 1, message = "Difficoltà minima 1")
    @Max(value = 5, message = "Difficoltà massima 5")
    private int difficolta;

    @NotBlank(message = "Tempo di esecuzione obbligatorio")
    private String tempoEsecuzione;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGruppoMuscolare() {
        return gruppoMuscolare;
    }
    public void setGruppoMuscolare(String gruppoMuscolare) {
        this.gruppoMuscolare = gruppoMuscolare;
    }

    public List<String> getStrumenti() {
        return strumenti;
    }
    public void setStrumenti(List<String> strumenti) {
        this.strumenti = strumenti;
    }

    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public int getDifficolta() {
        return difficolta;
    }
    public void setDifficolta(int difficolta) {
        this.difficolta = difficolta;
    }

    public String getTempoEsecuzione() {
        return tempoEsecuzione;
    }
    public void setTempoEsecuzione(String tempoEsecuzione) {
        this.tempoEsecuzione = tempoEsecuzione;
    }
}
