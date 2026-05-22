package com.example.one2oneschoolmanag.Service;

import com.example.one2oneschoolmanag.Api.ApiException;
import com.example.one2oneschoolmanag.DTO.DTOIn.AddressDTOIn;
import com.example.one2oneschoolmanag.DTO.DTOOut.AddressDTOOut;
import com.example.one2oneschoolmanag.Model.Address;
import com.example.one2oneschoolmanag.Model.Teacher;
import com.example.one2oneschoolmanag.Repository.AddressRepository;
import com.example.one2oneschoolmanag.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addAddress(Integer teacherId, AddressDTOIn dto){

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher Not Found");
        }

        if(teacher.getAddress() != null){
            throw new ApiException("Teacher already has an address");
        }

        Address address = new Address();

        address.setArea(dto.getArea());
        address.setStreet(dto.getStreet());
        address.setBuildingNumber(dto.getBuildingNumber());

        address.setTeacher(teacher);
        teacher.setAddress(address);

        addressRepository.save(address);
    }

    public AddressDTOOut getAddress(Integer teacherId){

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher Not Found");
        }

        Address address = teacher.getAddress();

        if(address == null){
            throw new ApiException("Address Not Found");
        }

        return new AddressDTOOut(address.getArea(), address.getStreet(), address.getBuildingNumber());
    }

    public void updateAddress(Integer teacherId, AddressDTOIn dto){

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher Not Found");
        }

        Address oldAddress = teacher.getAddress();

        if(oldAddress == null){
            throw new ApiException("Address Not Found");
        }

        oldAddress.setArea(dto.getArea());
        oldAddress.setStreet(dto.getStreet());
        oldAddress.setBuildingNumber(dto.getBuildingNumber());

        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer teacherId){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher Not Found");
        }

        Address address = teacher.getAddress();

        if(address == null){
            throw new ApiException("Address Not Found");
        }

        address.setTeacher(null);
        teacher.setAddress(null);
        addressRepository.delete(address);
    }
}
