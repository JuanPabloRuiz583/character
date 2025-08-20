package br.com.fiap.CharacterCreator.Controller;

import br.com.fiap.CharacterCreator.model.Character;
import br.com.fiap.CharacterCreator.service.CharacterService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.context.MessageSource;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CharacterController {
    private final CharacterService characterService;
    private final MessageSource messageSource;

    public CharacterController(CharacterService characterService, MessageSource messageSource) {
        this.characterService = characterService;
        this.messageSource = messageSource;
    }

    @GetMapping("/character/new")
    public String newCharacterForm(Model model) {
        model.addAttribute("character", new Character());
        return "characterForm";
    }

    @GetMapping("/characters")
    public String listCharacters(Model model) {
        var characters = characterService.getAllCharacters();
        model.addAttribute("characters", characters);
        return "characterList";
    }

    @PostMapping("/character")
    public String save(@Valid @ModelAttribute("character") Character character, BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) return "characterForm";
        characterService.save(character);
        var message = messageSource.getMessage("character.create.success", null, org.springframework.context.i18n.LocaleContextHolder.getLocale());
        redirect.addFlashAttribute("message", message);
        return "redirect:/characters";
    }
}