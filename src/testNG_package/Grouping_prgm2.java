package testNG_package;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Grouping_prgm2 {
	@BeforeTest(alwaysRun = true)
	public void setup() {
		System.out.println("beforetest mthd");
	}
	@Test(priority=3,groups="sanity")
	public void test1() {
		System.out.println("test1");
	}
	@Test(priority=4,groups="sanity")
	public void test2() {
		System.out.println("test2");
	}
	@Test(priority=2,groups="smoke")
	public void test3() {
		System.out.println("test3");
	}
	@Test(priority=1,groups="smoke")
	public void test4() {
		System.out.println("test4");
	}
	@Test(priority=5,groups={"regression","smoke"})
	public void test5() {
		System.out.println("test5");
	}
	@AfterTest(alwaysRun = true)
	public void teardown() {
		System.out.println("aftertest");
	}
}
