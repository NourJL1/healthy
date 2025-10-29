package api.dto;

import lombok.Data;

@Data
public class HealthRequestDTO {
    private double height; // in cm
    private double weight; // in kg
    private int age;
    private String gender; // "male" or "female"
    private String activityLevel; // "low", "medium", "high"
    private String goal; // "lose", "maintain", "gain"
}
