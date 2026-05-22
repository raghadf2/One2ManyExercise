package com.example.one2oneschoolmanag.Controller;

import com.example.one2oneschoolmanag.DTO.DTOIn.TeacherDTOIn;
import com.example.one2oneschoolmanag.Model.Teacher;
import com.example.one2oneschoolmanag.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid TeacherDTOIn dto){
        teacherService.addTeacher(dto);
        return ResponseEntity.ok("Teacher added");
    }

    @GetMapping("/get")
    public ResponseEntity<?> getTeachers(){
        return ResponseEntity.ok(teacherService.getTeachers());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer id,@RequestBody @Valid TeacherDTOIn dto){
        teacherService.updateTeacher(id, dto);
        return ResponseEntity.ok("Teacher updated");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.ok("Teacher deleted");
    }

    @GetMapping("/full-info/{id}")
    public ResponseEntity<?> getTeacherDetails(@PathVariable Integer id){
        return ResponseEntity.ok(teacherService.getTeacherDetails(id));
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<?> deactivateTeacher(@PathVariable Integer id){
        teacherService.deactivateTeacher(id);
        return ResponseEntity.ok("Teacher Deactivated Successfully");
    }

    @PutMapping("/increase-salary/{id}")
    public ResponseEntity<?> increaseSalary(@PathVariable Integer id,@RequestParam Double amount){
        teacherService.increaseSalary(id, amount);
        return ResponseEntity.ok("Salary Increased Successfully");
    }
}
