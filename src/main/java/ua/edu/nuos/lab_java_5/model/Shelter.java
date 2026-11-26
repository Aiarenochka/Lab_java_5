package ua.edu.nuos.lab_java_5.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "shelters")
public class Shelter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shelter_id")
    private Integer id;

    @NotBlank(message = "Введіть назву")
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @NotBlank(message = "Введіть місто")
    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @NotBlank(message = "Введіть телефон")
    @Column(name = "phone", nullable = false, length = 20)
    private String phone;

    @NotBlank(message = "Введіть email")
    @Email(message = "Некоректний email")
    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "address")
    private String address;

    @Column(name = "registered_at", insertable = false, updatable = false)
    private LocalDateTime registeredAt;

    @OneToMany(mappedBy = "shelter")
    @OrderBy("name")
    private List<Pet> pets = new ArrayList<>();
}
