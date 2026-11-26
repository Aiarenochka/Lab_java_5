package ua.edu.nuos.lab_java_5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.nuos.lab_java_5.model.Trait;

public interface TraitRepository extends JpaRepository<Trait, Integer> {
}
