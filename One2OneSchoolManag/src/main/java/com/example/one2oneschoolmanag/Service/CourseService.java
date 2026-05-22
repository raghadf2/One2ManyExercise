package com.example.one2oneschoolmanag.Service;

import com.example.one2oneschoolmanag.Api.ApiException;
import com.example.one2oneschoolmanag.DTO.DTOIn.CourseDTOIn;
import com.example.one2oneschoolmanag.DTO.DTOOut.CourseDTOOut;
import com.example.one2oneschoolmanag.Model.Course;
import com.example.one2oneschoolmanag.Model.Teacher;
import com.example.one2oneschoolmanag.Repository.CourseRepository;
import com.example.one2oneschoolmanag.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<CourseDTOOut> getCourse() {
        List<Course> courses = courseRepository.findAll();
        List<CourseDTOOut> dtoList = new ArrayList<>();

        for (Course c : courses) {
            dtoList.add(new CourseDTOOut(c.getId(), c.getName(), c.getCode(), c.getCreditHours(), c.getDescription()));
        }

        return dtoList;
    }

    public void addCourse(Integer teacherId, CourseDTOIn dto) {

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher Not Found");
        }

        Course course = new Course();

        course.setName(dto.getName());
        course.setCode(dto.getCode());
        course.setCreditHours(dto.getCreditHours());
        course.setDescription(dto.getDescription());

        course.setTeacher(teacher);

        courseRepository.save(course);
    }

    public void updateCourse(Integer id, CourseDTOIn dto) {
        Course course = courseRepository.findById(id).orElse(null);

        if (course == null) {
            throw new ApiException("Course Not Found");
        }

        course.setName(dto.getName());
        course.setCode(dto.getCode());
        course.setCreditHours(dto.getCreditHours());
        course.setDescription(dto.getDescription());

        courseRepository.save(course);
    }

    public void deleteCourse(Integer id) {
        Course course = courseRepository.findById(id).orElse(null);

        if (course == null) {
            throw new ApiException("Course Not Found");
        }

        courseRepository.delete(course);
    }

    public String getTeacherName(Integer courseId) {
        Course course = courseRepository.findById(courseId).orElse(null);

        if (course == null) {
            throw new ApiException("Course Not Found");
        }

        if (course.getTeacher() == null) {
            throw new ApiException("Teacher Not Assigned");
        }

        return course.getTeacher().getName();
    }
}
