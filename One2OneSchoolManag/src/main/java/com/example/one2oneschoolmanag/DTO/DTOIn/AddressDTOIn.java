package com.example.one2oneschoolmanag.DTO.DTOIn;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOIn {

    @NotEmpty(message = "Area field cannot be left blank")
    @Size(min=5,max=25,message ="Area length must stay within 5 to 25 characters")
    private String area;

    @NotEmpty(message = "Street field cannot be left blank")
    @Size(min=5,max=25,message ="Street length must stay within 5 to 25 characters")
    private String street;

    @NotNull(message = "Building Number must be not empty")
    @Positive(message = "Building Number must be positive")
    private Integer buildingNumber;
}
