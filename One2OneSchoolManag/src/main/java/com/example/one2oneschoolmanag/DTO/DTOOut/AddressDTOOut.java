package com.example.one2oneschoolmanag.DTO.DTOOut;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOOut {
    private String area;
    private String street;
    private Integer buildingNumber;
}
