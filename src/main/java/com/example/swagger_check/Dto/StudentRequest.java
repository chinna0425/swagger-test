package com.example.swagger_check.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequest {

    @Schema(description = "Enter student full name") // placeholder-like
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(description = "Enter student age")
    @NotNull(message = "Age is required")
    private Integer age;

    @Schema(description = "Enter address (optional)")
    private String address;

    // getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
