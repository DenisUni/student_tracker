package com.denisuni.student_tracker;

import com.denisuni.student_tracker.dao.StudentDAO;
import com.denisuni.student_tracker.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class StudentTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentTrackerApplication.class, args);
	}

	/*@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner -> {
			//createStudent(studentDAO);
			createMultiplStudents(studentDAO);
			//readStudent(studentDAO);
			// queryForStudents(studentDAO);
			//queryForStudentsByLastName(studentDAO);
			// updateStudent(studentDAO);
			//deleteStudent(studentDAO);
			//deleteAllStudents(studentDAO);

			
		};
	}*/

    private void deleteAllStudents(StudentDAO studentDAO) {

		System.out.println("Deleting all Students");
		int numRowsDeleted = studentDAO.deleteAll();
		System.out.println("Deleted " + numRowsDeleted + " students");

    }

    private void deleteStudent(StudentDAO studentDAO) {
        int studentId = 3;

		System.out.println("Deleting student with id "+ studentId);

		studentDAO.delete(studentId);
    }

    private void updateStudent(StudentDAO studentDAO) {
        //retrieve student based on the id: primary key
		int studentId= 1;
		System.out.println("Getting student with id: "+studentId);
		Student myStudent =  studentDAO.findById(studentId);

		//change first name to "John"
		System.out.println("Updating student ...");
		myStudent.setFirstName("John");

		//update the student
		studentDAO.save(myStudent);

		//display the update student
		System.out.println("Updating student: "+myStudent);
    }

    private void queryForStudentsByLastName(StudentDAO studentDAO) {
        //get a list of students
		List<Student> theStudents = studentDAO.findByLastName("Zack");

		//display list of students
		for(Student tempStudent : theStudents){

			System.out.println(tempStudent);

		}

    }


    private void queryForStudents(StudentDAO studentDAO) {
       // get a list of students
		List<Student> theStudents = studentDAO.findAll();


		//display list of student
		for(Student tempStudent : theStudents){
            System.out.println(tempStudent);

		}

    }

    private void readStudent(StudentDAO studentDAO) {
        //create a student object
		Student tmpStudent1 = new Student("Denis", "Uni" , "denisuni@gmail.com");
		//save the student
		studentDAO.save(tmpStudent1);

		//display id of the saved student
		int theId = tmpStudent1.getId();
		System.out.println("Saved student. Generated id: " + theId);
		//retrieve student based ob the id:primary key
		System.out.println("Retrieving student with id: "+theId);
		Student myStudent = studentDAO.findById(theId);
		// display student
		System.out.println("Found out the Student: " + myStudent);

    }

    private void createMultiplStudents(StudentDAO studentDAO) {

		//create multiple students
		System.out.println("Creating 3 student objects ...");
		Student tmpStudent1 = new Student("Denis", "Uni" , "denisuni@gmail.com");
		Student tmpStudent2 = new Student("Danil", "Zack" , "Danil@gmail.com");
		Student tmpStudent3 = new Student("Habib", "Müller" , "Habib@gmail.com");

		// save the student objects
		System.out.println("Saving the student ...");
		studentDAO.save(tmpStudent1);
		studentDAO.save(tmpStudent2);
		studentDAO.save(tmpStudent3);
		//


    }

    private void createStudent(StudentDAO studentDAO) {
    	//create the student object
		System.out.println("Creating new student object ...");
		Student tmpStudent = new Student("Denis", "Uni" , "denisuni@gmail.com");
		//save the student object
		System.out.println("Saving the student ...");
		studentDAO.save(tmpStudent);
		//display id of the saved student
		System.out.println("Saved student . Generated id " +tmpStudent.getId());
    }


}
