package ua.edu.nuos.lab_java_5.formatter;

import lombok.RequiredArgsConstructor;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;
import ua.edu.nuos.lab_java_5.model.Trait;
import ua.edu.nuos.lab_java_5.repository.TraitRepository;

import java.util.Locale;

@Component
@RequiredArgsConstructor
public class TraitFormatter implements Formatter<Trait> {
    private final TraitRepository traitRepository;

    @Override
    public Trait parse(String text, Locale locale) {
        return traitRepository.findById(Integer.valueOf(text)).orElse(null);
    }

    @Override
    public String print(Trait trait, Locale locale) {
        return String.valueOf(trait.getId());
    }
}
