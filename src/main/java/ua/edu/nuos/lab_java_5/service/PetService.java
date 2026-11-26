package ua.edu.nuos.lab_java_5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ua.edu.nuos.lab_java_5.model.Pet;
import ua.edu.nuos.lab_java_5.repository.PetRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PetService {
    private final PetRepository petRepository;

    public List<Pet> findAll() {
        return petRepository.findAll(Sort.by("id"));
    }

    public Optional<Pet> findById(Integer id) {
        return petRepository.findById(id);
    }

    public void save(Pet pet) {
        if (pet.getBreed() == null || pet.getBreed().isBlank()) {
            pet.setBreed("метис");
        }
        if (pet.getDescription() != null && pet.getDescription().isBlank()) {
            pet.setDescription(null);
        }
        petRepository.save(pet);
    }

    public void delete(Integer id) {
        petRepository.deleteById(id);
    }
}
