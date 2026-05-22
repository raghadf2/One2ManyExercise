package com.example.one2oneschoolmanag.Service;

import com.example.one2oneschoolmanag.Api.ApiException;
import com.example.one2oneschoolmanag.DTO.DTOIn.TeacherDTOIn;
import com.example.one2oneschoolmanag.DTO.DTOOut.TeacherDTOOut;
import com.example.one2oneschoolmanag.Model.Teacher;
import com.example.one2oneschoolmanag.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public void addTeacher(TeacherDTOIn dto) {
        Teacher teacher = teacherRepository.findTeacherByEmail(dto.getEmail());

        if(teacher != null){
            throw new ApiException("teacher already exists");
        }
        Teacher t = new Teacher();

        t.setName(dto.getName());
        t.setAge(dto.getAge());
        t.setEmail(dto.getEmail());
        t.setSalary(dto.getSalary());
        t.setIsActive(dto.getIsActive());
        t.setIsOnLeave(dto.getIsOnLeave());

        teacherRepository.save(t);
    }

    public List<TeacherDTOOut> getTeachers() {
        List<Teacher> teachers = teacherRepository.findAll();

        List<TeacherDTOOut> dtoList = new ArrayList<>();

        for (Teacher t : teachers) {
            dtoList.add(new TeacherDTOOut(t.getId(), t.getName(), t.getAge(), t.getEmail(), t.getSalary(), t.getIsActive(), t.getIsOnLeave()));
        }

        return dtoList;
    }

    public void updateTeacher(Integer id, TeacherDTOIn dto){

        Teacher oldTeacher = teacherRepository.findTeacherById(id);

        if(oldTeacher == null){
            throw new ApiException("Teacher Not found");
        }

        if(!oldTeacher.getIsActive()){
            throw new ApiException("Cannot Update Inactive Teacher");
        }

        Teacher existing = teacherRepository.findTeacherByEmail(dto.getEmail());
        if(existing != null && !existing.getId().equals(id)){
            throw new ApiException("Email already in use");
        }

        oldTeacher.setName(dto.getName());
        oldTeacher.setAge(dto.getAge());
        oldTeacher.setEmail(dto.getEmail());
        oldTeacher.setSalary(dto.getSalary());
        oldTeacher.setIsActive(dto.getIsActive());
        oldTeacher.setIsOnLeave(dto.getIsOnLeave());

        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){

        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        teacherRepository.delete(teacher);
    }

    //=========-=========

    public TeacherDTOOut getTeacherDetails(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null ){
            throw new ApiException("Teacher Not Found");
        }

        return new TeacherDTOOut(teacher.getId(), teacher.getName(), teacher.getAge(), teacher.getEmail(), teacher.getSalary(), teacher.getIsActive(), teacher.getIsOnLeave());
    }

    public void deactivateTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher Not Found");
        }

        teacher.setIsActive(false);
        teacherRepository.save(teacher);
    }

    public void increaseSalary(Integer id, Double amount){

        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher Not Found");
        }

        if(!teacher.getIsActive()){
            throw new ApiException("Cannot Update Inactive Teacher");
        }

        teacher.setSalary(teacher.getSalary() + amount);
        teacherRepository.save(teacher);
    }
}
