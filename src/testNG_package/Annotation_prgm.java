package testNG_package;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation_prgm {

    @BeforeTest
    public void setup() {
        System.out.println("before test");
    }

    @BeforeMethod
    public void mthd() {
        System.out.println("Before Method ");
    }

    @Test
    public void test1() {
        System.out.println("test 1");
    }

    @Test
    public void test2() {
        System.out.println("test 2");
    }

    @Test
    public void test3() {
        System.out.println("test 3");
    }
    @AfterMethod
    public void aftrmthd() {
        System.out.println("After method");
    }
    @AfterTest
    public void teardown() {
    	System.out.println("After test");
    }

}
