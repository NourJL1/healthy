package api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password; // BCrypt later

    private int age;
    private String gender;
    private double height; // cm
    private double weight; // kg
    private String activityLevel;
    private String goal;

    private LocalDateTime createdAt = LocalDateTime.now();
}