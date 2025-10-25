package test;


import dao.StudentDao;
import dao.StudentDaoImpl;
import model.Student;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class StudentDaoTest {

     private static StudentDao dao;
     @BeforeAll
     static void init()
     {

         dao= new StudentDaoImpl();
     }
     @Test
     @Order(1)
      void testAddStudent()
      {
          Student s=new Student(160,"sinjini",69,"History");
          assertTrue(dao.addStudent(s));
      }
      @Test
      @Order(2)
    void testUpdateStudent()
    {
        Student s=new Student(160,"simara",50,"Math");
        assertFalse(dao.updateStudent(s));
    }
    @Test
    @Order(3)
    void testGetStudentById()
    {
       assertTrue(dao.getStudentById(160)==dao.getStudentById(160));
    }
    @Test
    @Order(4)
    void testDeleteStudent()
    {
        assertTrue(dao.deleteStudent(160));
    }
    @Test
    @Order(5)
    void testGetAllStudents()
    {
        assertFalse(dao.getAllStudents().isEmpty());
    }


}
