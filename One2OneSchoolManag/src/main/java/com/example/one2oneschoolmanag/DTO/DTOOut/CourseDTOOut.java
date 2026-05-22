package com.example.one2oneschoolmanag.DTO.DTOOut;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseDTOOut {

    private Integer id;
    private String name;
    private String code;
    private Integer creditHours;
    private String description;
}
