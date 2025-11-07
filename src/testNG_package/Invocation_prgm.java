package testNG_package;

import org.testng.annotations.Test;

public class Invocation_prgm {
	@Test(priority=3,invocationCount = 2) //invocation count is used to execute the mthd by that count
    public void abc() {
        System.out.println("method name is abc");
    }
  @Test(priority=2)
    public void xyz() {
        System.out.println("method name is xyz");
    }
  @Test(priority=1)
    public void efg() {
        System.out.println("method name is efg");
  }

}
