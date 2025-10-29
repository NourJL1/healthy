package api.dto;

import lombok.Data;

@Data
public class HealthResponseDTO {
    private double bmi;
    private double bmr;
    private double tdee;
    private double dailyCalories;
    private double proteinGoal; // g/day
    private double carbsGoal; // g/day
    private double fatGoal; // g/day
}
