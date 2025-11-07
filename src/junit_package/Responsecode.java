package junit_package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Responsecode {
	 String url = "https://www.google.com/";

	    @Test
	    public void linktest() throws Exception {
	        URI ob = new URI(url);
	        URL link = ob.toURL();  // convert URI to URL
	        HttpURLConnection con = (HttpURLConnection) link.openConnection(); 
	      //  HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection(); 

	        int respcode = con.getResponseCode();  
	        System.out.println("Response Code: " + respcode);
	    }

}
