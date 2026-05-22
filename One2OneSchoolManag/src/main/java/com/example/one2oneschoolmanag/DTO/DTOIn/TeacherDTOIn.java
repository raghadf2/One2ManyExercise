package com.example.one2oneschoolmanag.DTO.DTOIn;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOIn {

    @NotEmpty(message = "Name field cannot be left blank")
    @Size(min = 3, max = 20,message ="Name length must stay within 3 to 20 characters")
    private String name;

    @NotNull(message = "Age cannot be empty")
    @Min(22)
    @Max(65)
    private Integer age;

    @NotBlank(message = "Email address cannot be empty")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Salary must be not empty")
    @Positive(message = "Salary must be positive")
    private Double salary;

    private Boolean isActive = true;

    private Boolean isOnLeave = false;
}
