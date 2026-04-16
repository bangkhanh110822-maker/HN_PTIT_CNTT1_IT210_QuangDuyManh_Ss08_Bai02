package com.example.bai02_ss08.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDto {

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be between 18 and 60")
    @Max(value = 60, message = "Age must be between 18 and 60")
    private Integer age;

    @NotBlank(message = "Email is required")
    @Email(message = "Email is invalid")
    private String email;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

