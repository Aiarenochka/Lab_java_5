package ua.edu.nuos.lab_java_5.formatter;

import lombok.RequiredArgsConstructor;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;
import ua.edu.nuos.lab_java_5.model.Shelter;
import ua.edu.nuos.lab_java_5.repository.ShelterRepository;

import java.util.Locale;

@Component
@RequiredArgsConstructor
public class ShelterFormatter implements Formatter<Shelter> {
    private final ShelterRepository shelterRepository;

    @Override
    public Shelter parse(String text, Locale locale) {
        return shelterRepository.findById(Integer.valueOf(text)).orElse(null);
    }

    @Override
    public String print(Shelter shelter, Locale locale) {
        return String.valueOf(shelter.getId());
    }
}
