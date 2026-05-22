package com.example.one2oneschoolmanag.Repository;

import com.example.one2oneschoolmanag.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository  extends JpaRepository<Course, Integer> {

}
