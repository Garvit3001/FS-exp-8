package com.experiment.backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api")
public class ApiController {

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        // Mock validation
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("Passwords do not match"));
        }
        if ("admin".equals(request.getUsername())) {
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("Username already taken."));
        }
        
        // Mock delay simulation
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return ResponseEntity.ok(new SuccessResponse("success", request.getUsername(), request.getEmail()));
    }
}

class RegisterRequest {
    private String username;
    private String email;
    private String password;
    private String confirmPassword;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}

class SuccessResponse {
    private String status;
    private UserData user;

    public SuccessResponse(String status, String username, String email) {
        this.status = status;
        this.user = new UserData(username, email);
    }
    public String getStatus() { return status; }
    public UserData getUser() { return user; }
}

class UserData {
    private String username;
    private String email;
    public UserData(String username, String email) { this.username = username; this.email = email; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}

class ErrorResponse {
    private ErrorDetail[] errors;
    public ErrorResponse(String message) {
        this.errors = new ErrorDetail[]{new ErrorDetail(message)};
    }
    public ErrorDetail[] getErrors() { return errors; }
}

class ErrorDetail {
    private String message;
    public ErrorDetail(String message) { this.message = message; }
    public String getMessage() { return message; }
}
