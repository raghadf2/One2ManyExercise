package com.example.one2oneschoolmanag.Controller;

import com.example.one2oneschoolmanag.DTO.DTOIn.AddressDTOIn;
import com.example.one2oneschoolmanag.Service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addAddress(@PathVariable Integer teacherId, @RequestBody @Valid AddressDTOIn dto){
        addressService.addAddress(teacherId, dto);
        return ResponseEntity.ok("Address added");
    }

    @GetMapping("/get/{teacherId}")
    public ResponseEntity<?> getAddress(@PathVariable Integer teacherId){
        return ResponseEntity.ok(addressService.getAddress(teacherId));
    }

    @PutMapping("/update/{teacherId}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer teacherId,@RequestBody @Valid AddressDTOIn dto){
        addressService.updateAddress(teacherId, dto);
        return ResponseEntity.ok("Address updated");
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer teacherId){
        addressService.deleteAddress(teacherId);
        return ResponseEntity.ok("Address deleted");
    }
}
