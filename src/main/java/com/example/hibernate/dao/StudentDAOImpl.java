package com.example.hibernate.dao;

import com.example.hibernate.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO{

    //define field for entity manager
    private EntityManager entityManager;

    //inject entity manager using constructor injection
    @Autowired
    public StudentDAOImpl(EntityManager entityManager){
        this.entityManager = entityManager;
    }

    //implement the save method
    @Transactional
    @Override
    public void save(Student theStudent) {
        entityManager.persist(theStudent);
    }

    @Override
    public Student findStudentById(Integer id) {
        return entityManager.find(Student.class, id);
    }

    @Override
    public List<Student> findAllStudents() {
        //create query (sorting)
        TypedQuery<Student> theQuery
                = entityManager
                .createQuery("SELECT s FROM Student s", Student.class);

//        If some sorting was needed
//        TypedQuery<Student> theQuery
//                = entityManager
//                .createQuery("SELECT s FROM Student s ORDER BY s.first_name", Student.class);

        //return query results
        return theQuery.getResultList();

    }

    @Override
    public List<Student> findStudentsByLastName(String theLastName) {
        //create Query where last name ends with the given string
        TypedQuery<Student> theLastStudentsQuery
                = entityManager
                .createQuery("SELECT s FROM Student s WHERE s.last_name LIKE :lastNaam", Student.class);

        //set the query parameters
        theLastStudentsQuery.setParameter("lastNaam", "%" + theLastName);

        //return the result list
        return theLastStudentsQuery.getResultList();
    }

    @Transactional
    @Override
    public void updateStudent(Student theStudent) {
        entityManager.merge(theStudent);
    }

    @Transactional
    @Override
    public void deleteStudentById(Integer id) {
        //retrieve the student
        Student theStudent = entityManager.find(Student.class,id);

        //delete the student
        entityManager.remove(theStudent);
    }

    @Override
    @Transactional
    public int deleteAllStudents() {
        int numRowsDeleted = entityManager.createQuery("DELETE FROM Student s").executeUpdate();
        entityManager.clear();
        return numRowsDeleted;
    }

}
