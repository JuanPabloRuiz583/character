package br.com.fiap.CharacterCreator.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    @Min(value = 3, message = "o minimo é 3 caracteres")
    @Max(value = 40, message = "o maximo é 40 caracteres")
    private String name;

    @NotNull
    private Species species;

    @NotNull
    @Min(value = 1, message = "o minimo 1")
    @Max(value = 60, message = "o maximo 100")
    private int startingLevel;

    @Max(value = 60, message = "maximo 60 caracteres")
    private String specialAbilities;

    @Max(value = 280, message = "maximo 280 caracteres")
    private String bio;


    @PastOrPresent(message = "nao pode ser no futuro")
    private LocalDate creationDate;
}
