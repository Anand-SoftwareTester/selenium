package testNG_package;

import org.testng.annotations.Test;

public class Dependsonmthd_prgm {
	
	@Test
    public void reg() {
        System.out.println("registration method ");
    }
  @Test(dependsOnMethods = "reg")
    public void log() {
        System.out.println("Login method ");
    }
  @Test(dependsOnMethods = {"reg","log"})
    public void home() {
        System.out.println("home method ");
  }

}
