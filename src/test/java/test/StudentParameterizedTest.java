package test;


import dao.StudentDao;
import dao.StudentDaoImpl;
import model.Student;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class StudentParameterizedTest {
    private final StudentDao dpo =new StudentDaoImpl();

    @ParameterizedTest
    @CsvSource(
            {
             "203,james,25,cse",
                    "205,john,26,Civil",
                    "207,limca,27,ECE"
            }
    )
    void testAddMultipleStudents(int id, String name, int age,String course) {
        assertTrue(dpo.addStudent(new Student(id,name,age,course)));
    }

}
