package testngAnno;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

public class TestClass1 {

    @BeforeTest
    public void beforeTestMethod(){
        System.out.println("beforeTest");
    }

    @BeforeClass
    public void beforeTestClass(){
        System.out.println("beforeClass");
    }
}
