package testNG_package;

import org.testng.annotations.Test;

public class Priority_prg {
	  @Test
	    public void abc() {
	        System.out.println("method name is abc");
	    }
	  @Test
	    public void xyz() {
	        System.out.println("method name is xyz");
	    }
	  @Test
	    public void efg() {
	        System.out.println("method name is efg");   // it works second because if do not give the priority then it works by alphabetic order of the method
	    }

}
