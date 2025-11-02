package testngAnno;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestClass2 {
    @Test
    public void beforeTestMethod(){
        System.out.println("TestMethod1");
    }

    @Test
    public void beforeTestClass(){
        System.out.println("TestMethod2");
    }

}
