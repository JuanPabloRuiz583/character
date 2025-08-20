package br.com.fiap.CharacterCreator.repository;

import br.com.fiap.CharacterCreator.model.Character;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<Character, Long> {
}