package br.com.fiap.CharacterCreator.service;

import br.com.fiap.CharacterCreator.model.Character;
import br.com.fiap.CharacterCreator.repository.CharacterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository characterRepository;

    public CharacterService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public List<Character> getAllCharacters() {
        return characterRepository.findAll();
    }

    public Character save(Character character) {
        return characterRepository.save(character);
    }
}