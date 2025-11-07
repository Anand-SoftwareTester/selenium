package testNG_package;

import org.testng.annotations.Test;

public class Enabled_prgm {
	@Test(priority=3)
    public void abc() {
        System.out.println("method name is abc");
    }
  @Test(priority=2,enabled=false) // this method won't work because it is disabled disabled
    public void xyz() {
        System.out.println("method name is xyz");
    }
  @Test(priority=1)
    public void efg() {
        System.out.println("method name is efg");
  }

}
