package api.dto;



public class AuthResponseDTO {

    private String token;
    private String tokenType;

    // Default constructor (needed by Spring)
    public AuthResponseDTO() {
        this.tokenType = "Bearer";
    }

    // Constructor with token
    public AuthResponseDTO(String token) {
        this.token = token;
        this.tokenType = "Bearer";
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }
    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }
}
