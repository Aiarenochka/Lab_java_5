package ua.edu.nuos.lab_java_5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ua.edu.nuos.lab_java_5.model.Shelter;
import ua.edu.nuos.lab_java_5.repository.ShelterRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShelterService {
    private final ShelterRepository shelterRepository;

    public List<Shelter> findAll() {
        return shelterRepository.findAll(Sort.by("name"));
    }

    public Optional<Shelter> findById(Integer id) {
        return shelterRepository.findById(id);
    }

    public void save(Shelter shelter) {
        if (shelter.getAddress() != null && shelter.getAddress().isBlank()) {
            shelter.setAddress(null);
        }
        shelterRepository.save(shelter);
    }

    public void delete(Integer id) {
        shelterRepository.deleteById(id);
    }
}
