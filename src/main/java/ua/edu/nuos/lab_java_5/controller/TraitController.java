package ua.edu.nuos.lab_java_5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.edu.nuos.lab_java_5.model.Trait;
import ua.edu.nuos.lab_java_5.service.TraitService;

@Controller
@RequestMapping("/traits")
@RequiredArgsConstructor
public class TraitController {
    private final TraitService traitService;

    @GetMapping
    public String list(Model model) {
        fillModel(model, new Trait());
        return "traits";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        return traitService.findById(id)
                .map(trait -> {
                    model.addAttribute("trait", trait);
                    return "trait";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("error", "Особливість з ID " + id + " не знайдено");
                    return "redirect:/traits";
                });
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        return traitService.findById(id)
                .map(trait -> {
                    fillModel(model, trait);
                    return "traits";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("error", "Особливість з ID " + id + " не знайдено");
                    return "redirect:/traits";
                });
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("trait") Trait trait, BindingResult result,
                       Model model, RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                boolean isNew = trait.getId() == null;
                traitService.save(trait);
                redirect.addFlashAttribute("message", isNew
                        ? "Особливість «" + trait.getName() + "» додано"
                        : "Особливість «" + trait.getName() + "» оновлено");
                return "redirect:/traits";
            } catch (DataIntegrityViolationException e) {
                result.rejectValue("name", "duplicate", "Особливість з такою назвою вже існує");
            }
        }
        fillModel(model, trait);
        return "traits";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirect) {
        traitService.findById(id).ifPresent(trait -> {
            traitService.delete(id);
            redirect.addFlashAttribute("message", "Особливість «" + trait.getName() + "» видалено");
        });
        return "redirect:/traits";
    }

    private void fillModel(Model model, Trait trait) {
        model.addAttribute("trait", trait);
        model.addAttribute("traits", traitService.findAll());
    }
}
