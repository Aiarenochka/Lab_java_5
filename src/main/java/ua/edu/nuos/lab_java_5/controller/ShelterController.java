package ua.edu.nuos.lab_java_5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.edu.nuos.lab_java_5.model.Shelter;
import ua.edu.nuos.lab_java_5.service.ShelterService;

@Controller
@RequestMapping("/shelters")
@RequiredArgsConstructor
public class ShelterController {
    private final ShelterService shelterService;

    @GetMapping
    public String list(Model model) {
        fillModel(model, new Shelter());
        return "shelters";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        return shelterService.findById(id)
                .map(shelter -> {
                    model.addAttribute("shelter", shelter);
                    return "shelter";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("error", "Притулок з ID " + id + " не знайдено");
                    return "redirect:/shelters";
                });
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        return shelterService.findById(id)
                .map(shelter -> {
                    fillModel(model, shelter);
                    return "shelters";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("error", "Притулок з ID " + id + " не знайдено");
                    return "redirect:/shelters";
                });
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("shelter") Shelter shelter, BindingResult result,
                       Model model, RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                boolean isNew = shelter.getId() == null;
                shelterService.save(shelter);
                redirect.addFlashAttribute("message", isNew
                        ? "Притулок «" + shelter.getName() + "» додано"
                        : "Дані притулку «" + shelter.getName() + "» оновлено");
                return "redirect:/shelters";
            } catch (DataIntegrityViolationException e) {
                result.rejectValue("email", "duplicate", "Притулок з таким email уже існує");
            }
        }
        fillModel(model, shelter);
        return "shelters";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirect) {
        shelterService.findById(id).ifPresent(shelter -> {
            shelterService.delete(id);
            redirect.addFlashAttribute("message", "Притулок «" + shelter.getName() + "» видалено");
        });
        return "redirect:/shelters";
    }

    private void fillModel(Model model, Shelter shelter) {
        model.addAttribute("shelter", shelter);
        model.addAttribute("shelters", shelterService.findAll());
    }
}
