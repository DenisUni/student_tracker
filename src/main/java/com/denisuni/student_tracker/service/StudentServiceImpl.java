package com.denisuni.student_tracker.service;

import com.denisuni.student_tracker.dao.StudentDAO;
import com.denisuni.student_tracker.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

//delegate the calls to the studentDAO
@Service
public class StudentServiceImpl implements StudentService{

    //set up construction injection
    private StudentDAO studentDAO;

    @Autowired
    public StudentServiceImpl(StudentDAO theStudentDAO){
        studentDAO = theStudentDAO;
    }

    @Override
    public List<Student> findAll() {
        return studentDAO.findAll();
    }
    @Transactional
    @Override
    public Student save(Student theStudent) {
        return studentDAO.save(theStudent);
    }

    @Override
    public Student findById(Integer id) {
        return studentDAO.findById(id);
    }

    @Transactional //-> When we modified a db
    @Override
    public void delete(Integer id) {
        studentDAO.delete(id);
    }


}
