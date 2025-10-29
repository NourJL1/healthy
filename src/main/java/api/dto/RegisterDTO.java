package api.dto;

import lombok.Data;

@Data
public class RegisterDTO {
    private String name;
    private String email;
    private String password;
    private int age;
    private String gender;
    private double height;
    private double weight;
    private String activityLevel;
    private String goal;
}
