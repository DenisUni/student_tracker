package com.denisuni.student_tracker.rest;


import com.denisuni.student_tracker.dao.StudentDAO;
import com.denisuni.student_tracker.entity.Student;
import com.denisuni.student_tracker.service.StudentService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private StudentService studentService;

    private JsonMapper jsonMapper; // -> for PATCH


    @Autowired
    public StudentRestController(StudentService theStudentService, JsonMapper theJsonMapper){
        studentService = theStudentService;
        jsonMapper = theJsonMapper;
    }


    @GetMapping("/students/{studentId}") //{studentId} ==  int studentId
    public Student getStudent(@PathVariable int studentId){
        // just index into the list
        Student student = studentService.findById(studentId);

        //check the studentId again list size

        if( studentId < 0 || student == null ){
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }
        return studentService.findById(studentId);
    }


    @GetMapping("/students")
    public List<Student> getStudents(){
        return studentService.findAll();
    }


    //add mapping for POST /students - add new employee

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student theStudent){
        //also just in case they pass id in JSON ... set id to 0
        // this is to force a save of new item ... instead of update

        theStudent.setId(0);

        Student dbStudent = studentService.save(theStudent);

        return dbStudent;

    }


    // add mapping for PUT /students - update exist employee
    @PutMapping("/students")
    public Student updateStudent(@RequestBody Student theStudent){

        Student dbStudent = studentService.save(theStudent);

        return dbStudent;    // -> It has the latest updates from the database

    }

    @PatchMapping("/students/{studentId}")
    public Student patchStudent(@PathVariable int studentId,
                                @RequestBody Map<String, Object> patchPayload){

        Student tempStudent = studentService.findById(studentId);

        if(tempStudent == null){
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }
        //throw exception if request body contains "id" key
        if(patchPayload.containsKey("id"))
            throw new RuntimeException("Student id not allowed in request body");

        Student patchedStudent = jsonMapper.updateValue(tempStudent, patchPayload);

        Student dbStudent = studentService.save(patchedStudent);

        return dbStudent;

    }

    @DeleteMapping("/students/{studentId}")
    public String deleteStudent(@PathVariable int studentId){
        Student tempStudent = studentService.findById(studentId);

        // throw exception if null

        if(tempStudent == null){
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }

        studentService.delete(studentId);

        return "Deleted student id - " + studentId;


    }





}








