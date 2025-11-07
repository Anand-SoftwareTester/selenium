package junit_package;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class Annotation_prgm {
	@BeforeClass
	public static void mthd1() {
		System.out.println("@Before class annotation");
	}
	@Before
	public  void mthd2() {
		System.out.println("@Before annotation");
	}
	@Test
	public  void mthd3() {
		System.out.println("@Test1 annotation");
	}
	@Test
	public  void mthd4() {
		System.out.println("@Test2 annotation");
	}
	@After
	public  void mthd5() {
		System.out.println("@After annotation");
	}
	@AfterClass
	public static void mthd6() {
		System.out.println("@After class annotation");
	}

}
