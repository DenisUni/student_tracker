package com.denisuni.student_tracker.dao;

import com.denisuni.student_tracker.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> //<Entity type, primary key type>
{
    // No need more code here
    //all crud func are included
}
