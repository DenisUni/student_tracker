package com.denisuni.student_tracker.rest;


import com.denisuni.student_tracker.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {
    private List<Student> theStudents ;

    //define endpoint for "/stundets" - return a list of students

    @PostConstruct
    public void loadData(){

        theStudents = new ArrayList<>();
        theStudents.add(new Student("DDDenis" , "GGGG" , "ddddenisgggg@abc.com"));
        theStudents.add(new Student("Finn" , "LLL" , "finnLLL@abc.com"));
        theStudents.add(new Student("Ulrich" , "RRR" , "ulrichrrr@abc.com"));
    }

    //define endpoint or "/students/{studentId}" - return student at index

    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId){
        // just index into the list
        return theStudents.get(studentId);
    }



    @GetMapping("/students")
    public List<Student> getStudents(){


        return theStudents;
    }
}








