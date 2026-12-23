package com.denisuni.student_tracker.dao;

import com.denisuni.student_tracker.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


//@RepositoryRestResource(path="members") //-> custom URL (optional)
public interface StudentRepository extends JpaRepository<Student, Integer> //<Entity type, primary key type>
{
    // No need more code here
    //all crud func are included



}
