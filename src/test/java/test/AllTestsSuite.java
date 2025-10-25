package test;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        StudentDaoTest.class,
        StudentParameterizedTest.class,
})
public class AllTestsSuite {


}


