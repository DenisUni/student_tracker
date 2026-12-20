package com.denisuni.student_tracker.rest;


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


        //check the studentId again list size

        if((studentId >= theStudents.size() || studentId < 0)){
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }
        return theStudents.get(studentId);
    }

    //add an exception handler using @ExeptionHandler

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){

        //create a StudentErrorResponse
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        //Return ResponseEntity


        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }


    //add another exception handler ... to catch any (catch all)

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception exc){

        //create a StudentErrorResponse
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        //Return ResponseEntity


        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }





    @GetMapping("/students")
    public List<Student> getStudents(){


        return theStudents;
    }
}








