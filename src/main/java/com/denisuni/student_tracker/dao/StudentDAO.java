package com.denisuni.student_tracker.dao;

import com.denisuni.student_tracker.entity.Student;

import java.util.List;

public interface StudentDAO {

    Student save(Student theStudent);

    Student findById(Integer id);

    void delete(Integer id);


    List<Student> findAll();

    List<Student> findByLastName(String theLastName);


    int deleteAll();

}
