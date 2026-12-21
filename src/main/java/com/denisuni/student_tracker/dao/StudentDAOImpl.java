package com.denisuni.student_tracker.dao;

import com.denisuni.student_tracker.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO {

    //define field for entity manager
    private EntityManager entityManager;

    //inject entity manager using constructor injection
    @Autowired
    public StudentDAOImpl(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }


    //implement save method
    @Override
//    @Transactional -> in service layer
    public Student save(Student theStudent){
        //if new id == 0 then save/insert else update
        Student dbStudent = entityManager.merge(theStudent);

        //entityManager.persist(theStudent);
        return dbStudent;   //it has updated id from the database (in case of insert)
    }

    @Override
    public Student findById(Integer id) {
        return entityManager.find(Student.class, id);
    }


    @Override
    public List<Student> findAll() {

        //create query
        //From Student -> Student is the name of Java Class, don't table name.
        TypedQuery<Student>  theQuery = entityManager.createQuery("From Student order by id", Student .class);

        //return query results
        return theQuery.getResultList();
    }

    @Override
    public List<Student> findByLastName(String theLastName) {
        //create a query

        // JPQL Named Parameters are prefixed with a colon ":"
        TypedQuery<Student> theQuery = entityManager.createQuery(
                "From Student WHERE lastName =:theData", Student.class);

        // set query parameters
        theQuery.setParameter("theData", theLastName);

        //return query results
        return theQuery.getResultList();
    }


    @Override
   // @Transactional -> in service Layer
    public void delete(Integer id) {
        //retrieve the student
        Student theStudent = entityManager.find(Student.class, id);
        //delete one student -> For more specific students use query method
        entityManager.remove(theStudent);
    }

    @Override
    @Transactional
    public int deleteAll() {
        int numRowsDeleted = entityManager.createQuery(
                "DELETE FROM Student").executeUpdate();


        return numRowsDeleted;
    }


}
