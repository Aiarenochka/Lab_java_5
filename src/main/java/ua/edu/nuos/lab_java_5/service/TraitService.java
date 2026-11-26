package ua.edu.nuos.lab_java_5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ua.edu.nuos.lab_java_5.model.Trait;
import ua.edu.nuos.lab_java_5.repository.TraitRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TraitService {
    private final TraitRepository traitRepository;

    public List<Trait> findAll() {
        return traitRepository.findAll(Sort.by("name"));
    }

    public Optional<Trait> findById(Integer id) {
        return traitRepository.findById(id);
    }

    public void save(Trait trait) {
        if (trait.getDescription() != null && trait.getDescription().isBlank()) {
            trait.setDescription(null);
        }
        traitRepository.save(trait);
    }

    public void delete(Integer id) {
        traitRepository.deleteById(id);
    }
}
