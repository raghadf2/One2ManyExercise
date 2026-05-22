package com.example.one2oneschoolmanag.DTO.DTOIn;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseDTOIn {

    @NotEmpty(message = "Name field cannot be left blank")
    @Size(min = 3, max = 20,message ="Name length must stay within 3 to 20 characters")
    private String name;

    @NotBlank(message = "Course code can not be empty")
    private String code;

    @NotNull(message = "Credit hours can not be empty")
    @Min(value = 1)
    @Max(value = 6)
    private Integer creditHours;

    @NotBlank(message = "Description is required")
    private String description;
}
