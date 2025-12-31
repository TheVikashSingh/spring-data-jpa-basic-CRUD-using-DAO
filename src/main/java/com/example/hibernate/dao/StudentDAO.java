package com.example.hibernate.dao;

import com.example.hibernate.entity.Student;

import java.util.List;


public interface StudentDAO {

    void save(Student theStudent);

    Student findStudentById(Integer id);

    List<Student> findAllStudents();

    List<Student> findStudentsByLastName(String theLastName);

    void updateStudent(Student theStudent);

    void deleteStudentById(Integer id);

    int deleteAllStudents();
}
