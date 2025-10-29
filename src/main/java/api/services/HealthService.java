package api.services;

import api.dto.HealthRequestDTO;
import api.dto.HealthResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponseDTO calculateGoals(HealthRequestDTO request) {
        HealthResponseDTO response = new HealthResponseDTO();

        // BMI: weight (kg) / (height (m)^2)
        double bmi = request.getWeight() / Math.pow(request.getHeight() / 100, 2);
        response.setBmi(bmi);

        // BMR (Harris-Benedict equation)
        double bmr;
        if (request.getGender().equalsIgnoreCase("male")) {
            bmr = 88.362 + (13.397 * request.getWeight()) + (4.799 * request.getHeight()) - (5.677 * request.getAge());
        } else {
            bmr = 447.593 + (9.247 * request.getWeight()) + (3.098 * request.getHeight()) - (4.330 * request.getAge());
        }
        response.setBmr(bmr);

        // Activity multiplier
        double multiplier = switch (request.getActivityLevel().toLowerCase()) {
            case "low" -> 1.2;
            case "medium" -> 1.55;
            case "high" -> 1.725;
            default -> 1.2;
        };

        double tdee = bmr * multiplier;
        response.setTdee(tdee);

        // Goal adjustment
        double dailyCalories = switch (request.getGoal().toLowerCase()) {
            case "lose" -> tdee - 500;
            case "gain" -> tdee + 500;
            default -> tdee;
        };
        response.setDailyCalories(dailyCalories);

        // Macronutrient distribution
        double proteinGoal = request.getWeight() * 2; // 2g per kg
        double fatGoal = request.getWeight() * 1; // 1g per kg
        double remainingCalories = dailyCalories - ((proteinGoal * 4) + (fatGoal * 9));
        double carbsGoal = remainingCalories / 4;

        response.setProteinGoal(proteinGoal);
        response.setFatGoal(fatGoal);
        response.setCarbsGoal(carbsGoal);

        return response;
    }
}