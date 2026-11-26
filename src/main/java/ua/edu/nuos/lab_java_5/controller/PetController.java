package ua.edu.nuos.lab_java_5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.edu.nuos.lab_java_5.model.Pet;
import ua.edu.nuos.lab_java_5.service.PetService;
import ua.edu.nuos.lab_java_5.service.ShelterService;
import ua.edu.nuos.lab_java_5.service.TraitService;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PetController {
    private final PetService petService;
    private final ShelterService shelterService;
    private final TraitService traitService;

    @GetMapping("/")
    public String index(Model model) {
        fillModel(model, new Pet(), petService.findAll());
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) Integer id, Model model) {
        if (id == null) {
            return "redirect:/";
        }
        List<Pet> found = petService.findById(id).map(List::of).orElse(List.of());
        if (found.isEmpty()) {
            model.addAttribute("error", "Тварину з ID " + id + " не знайдено");
        }
        model.addAttribute("searchId", id);
        fillModel(model, new Pet(), found);
        return "index";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        return petService.findById(id)
                .map(pet -> {
                    fillModel(model, pet, petService.findAll());
                    return "index";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("error", "Тварину з ID " + id + " не знайдено");
                    return "redirect:/";
                });
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("pet") Pet pet, BindingResult result,
                       Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            fillModel(model, pet, petService.findAll());
            return "index";
        }
        boolean isNew = pet.getId() == null;
        petService.save(pet);
        redirect.addFlashAttribute("message", isNew
                ? "Тварину «" + pet.getName() + "» додано"
                : "Дані тварини «" + pet.getName() + "» оновлено");
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirect) {
        petService.findById(id).ifPresent(pet -> {
            petService.delete(id);
            redirect.addFlashAttribute("message", "Тварину «" + pet.getName() + "» видалено");
        });
        return "redirect:/";
    }

    private void fillModel(Model model, Pet pet, List<Pet> pets) {
        model.addAttribute("pet", pet);
        model.addAttribute("pets", pets);
        model.addAttribute("shelters", shelterService.findAll());
        model.addAttribute("traits", traitService.findAll());
    }
}
