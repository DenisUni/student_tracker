package com.denisuni.student_tracker.service;

import com.denisuni.student_tracker.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> findAll();

    Student save(Student theStudent);

    Student findById(Integer id);

    void delete(Integer id);


}
