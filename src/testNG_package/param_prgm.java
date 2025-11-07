package testNG_package;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class param_prgm {
	@Parameters("s")
	@Test
	public void display(String s) {
		System.out.println(s);
	}
		

}
