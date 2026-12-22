package com.denisuni.student_tracker.service;

import com.denisuni.student_tracker.dao.StudentRepository;
import com.denisuni.student_tracker.entity.Student;
import com.denisuni.student_tracker.rest.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

//delegate the calls to the studentDAO
@Service
public class StudentServiceImpl implements StudentService{

    //set up construction injection
    private StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository theStudentRepository){
        studentRepository = theStudentRepository;
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }
    @Override
    public Student save(Student theStudent) {
        return studentRepository.save(theStudent);
    }

    @Override
    public Student findById(Integer id) {
        // Optional protects against NullPointerException
        Optional<Student> result = studentRepository.findById(id); //-> local variable

        Student theStudent = null;
        if(result.isPresent()) //if result has value
            theStudent = result.get();
        else
            throw new StudentNotFoundException("Did not find employee - " + id);

        return theStudent;
    }

    @Override
    public void delete(Integer id) {
        studentRepository.deleteById(id);
    }


}
