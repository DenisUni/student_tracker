package com.denisuni.student_tracker.rest;


import com.denisuni.student_tracker.dao.StudentDAO;
import com.denisuni.student_tracker.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private StudentDAO studentDAO;
    private List<Student> theStudents ;

    public StudentRestController(StudentDAO theStudentDAO){
        studentDAO = theStudentDAO;
    }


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


        //check the studentId again list size

        if((studentId >= theStudents.size() || studentId < 0)){
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }
        return theStudents.get(studentId);
    }


    @GetMapping("/students")
    public List<Student> getStudents(){
        return studentDAO.findAll();
    }
}








