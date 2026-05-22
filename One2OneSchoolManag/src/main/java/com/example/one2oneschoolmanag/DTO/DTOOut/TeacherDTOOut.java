package com.example.one2oneschoolmanag.DTO.DTOOut;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTOOut {

    private Integer id;
    private String name;
    private Integer age;
    private String email;
    private Double salary;
    private Boolean isActive = true;
    private Boolean isOnLeave = false;
}
