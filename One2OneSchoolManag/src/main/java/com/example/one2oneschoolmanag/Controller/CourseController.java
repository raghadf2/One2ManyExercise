package com.example.one2oneschoolmanag.Controller;

import com.example.one2oneschoolmanag.DTO.DTOIn.CourseDTOIn;
import com.example.one2oneschoolmanag.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/add/{id}")
    public ResponseEntity<?> addCourse(@PathVariable Integer id, @RequestBody @Valid CourseDTOIn dto){
        courseService.addCourse(id, dto);
        return ResponseEntity.ok("Course added");
    }

    @GetMapping("/get")
    public ResponseEntity<?> getCourse(){
        return ResponseEntity.ok(courseService.getCourse());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id,@RequestBody @Valid CourseDTOIn dto){
        courseService.updateCourse(id, dto);
        return ResponseEntity.ok("Course updated");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.ok("Course deleted");
    }

    @GetMapping("/get/{courseId}")
    public ResponseEntity<?> getTeacherName(@PathVariable Integer courseId){
        return ResponseEntity.ok(courseService.getTeacherName(courseId));
    }



}
