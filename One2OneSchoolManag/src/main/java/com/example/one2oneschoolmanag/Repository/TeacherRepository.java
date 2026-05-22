package com.example.one2oneschoolmanag.Repository;

import com.example.one2oneschoolmanag.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher,Integer> {
    Teacher findTeacherById(Integer id);
    Teacher findTeacherByEmail(String email);
}
