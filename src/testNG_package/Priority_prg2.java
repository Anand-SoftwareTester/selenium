package testNG_package;

import org.testng.annotations.Test;

public class Priority_prg2 {
	@Test(priority=3)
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
