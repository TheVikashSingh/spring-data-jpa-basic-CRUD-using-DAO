package com.example.hibernate;

import com.example.hibernate.dao.StudentDAO;
import com.example.hibernate.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HibernateApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateApplication.class, args);
	}


    @Bean
    public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
        return runner -> {
//              createStudent(studentDAO);
//              createMultipleStudents(studentDAO);
//              readStudentById(studentDAO);
              showAllStudents(studentDAO);
//              showStudentByLastName(studentDAO);
//              updateStudent(studentDAO);
//              deleteStudent(studentDAO);
//              deleteAllStudent(studentDAO);

        };
    }

    private void deleteAllStudent(StudentDAO studentDAO) {
        System.out.println("Deleting All Students:-");
        int rowsDeleted = studentDAO.deleteAllStudents();
        System.out.println(rowsDeleted + " rows deleted");
    }

    private void deleteStudent(StudentDAO studentDAO) {
        //pass a student id to delete that
        studentDAO.deleteStudentById(1008);

        System.out.println("Successfully Deleted");
        showAllStudents(studentDAO);
    }


    private void updateStudent(StudentDAO studentDAO) {

        //retrieve student based on an id
        int studentId = 1010;
        Student theStudent = studentDAO.findStudentById(studentId);

        //add Mrs. to first name of the student
        theStudent.setFirst_name("Mrs. " + theStudent.getFirst_name());

        //update the student
        studentDAO.updateStudent(theStudent);

        //display the updated student
        System.out.println(theStudent);
    }


    private void showStudentByLastName(StudentDAO studentDAO) {
        for (Student student: studentDAO.findStudentsByLastName("Ji")){
            System.out.println(student);
        }
    }


    private void showAllStudents(StudentDAO studentDAO) {
        //get a list of students
        List<Student> allStudents = studentDAO.findAllStudents();

        //display a list of students
        for (Student tempStudent : allStudents) {
            System.out.println(tempStudent);
        }
    }

    private void createMultipleStudents(StudentDAO studentDAO) {
        Student tempStudent1 = new Student("Anaya","Ji","Anaya@gmail.com");
        Student tempStudent2 = new Student("Slavyana","Ji","Slavyana@gmail.com");

        studentDAO.save(tempStudent1);
        studentDAO.save(tempStudent2);

        System.out.println("The id of "+tempStudent1+" is: "+tempStudent1.getId());
        System.out.println("The id of "+tempStudent2+" is: "+tempStudent2.getId());
    }

    private void createStudent(StudentDAO studentDAO) {
        //create the student object
        System.out.println("Creating a new Student Object");
        Student tempStudent = new Student("Gwen","Tennyson","gwen.beauty@gmail.com");

        //save the student object
        System.out.println("Saving the Student Object");
        studentDAO.save(tempStudent);

        //display id of the saved student
        System.out.println(tempStudent.getId());
    }

    private void readStudentById(StudentDAO studentDAO){
        System.out.println("Creating a new Student");
        Student tempStudent = new Student("Bruce","Wayne","Wayne@gmail.com" );
        studentDAO.save(tempStudent);

        System.out.println("The saved Student's ID is "+ tempStudent.getId());

        System.out.println("His email found by using PRIMARY KEY IS "+
                studentDAO.findStudentById(tempStudent.getId()).getEmail());

        System.out.println("And the Student is "+
                studentDAO.findStudentById(tempStudent.getId()).getFirst_name()
        );
    }

}
