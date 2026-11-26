package ua.edu.nuos.lab_java_5.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pets")
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id")
    private Integer id;

    @NotNull(message = "Оберіть притулок")
    @ManyToOne
    @JoinColumn(name = "shelter_id", nullable = false)
    private Shelter shelter;

    @NotBlank(message = "Введіть кличку")
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @NotBlank(message = "Оберіть вид")
    @Column(name = "species", nullable = false)
    private String species;

    @NotBlank(message = "Оберіть стать")
    @Column(name = "sex", nullable = false)
    private String sex;

    @Column(name = "breed", nullable = false, length = 100)
    private String breed;

    @NotNull(message = "Введіть вік")
    @Min(value = 0, message = "Вік не може бути від'ємним")
    @Column(name = "age_months", nullable = false)
    private Integer ageMonths;

    @Positive(message = "Вага має бути більшою за 0")
    @Column(name = "weight_kg")
    private Double weightKg;

    @Column(name = "description")
    private String description;

    @NotBlank(message = "Оберіть статус")
    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "added_at", insertable = false, updatable = false)
    private LocalDateTime addedAt;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "adopted_at")
    private LocalDate adoptedAt;

    @ManyToMany
    @JoinTable(name = "pet_traits",
            joinColumns = @JoinColumn(name = "pet_id"),
            inverseJoinColumns = @JoinColumn(name = "trait_id"))
    @OrderBy("name")
    private Set<Trait> traits = new LinkedHashSet<>();
}
