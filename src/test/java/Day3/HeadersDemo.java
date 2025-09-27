package Day3;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
public class HeadersDemo 
{
	@Test(priority = 1)
	void headerCheck()
	{
		given()
		
		.when()
			.get("https://www.google.com/")
		.then()
			.header("Content-Type", "text/html; charset=ISO-8859-1")
			.and()
			.header("Server","gws")
			.and()
			.header("X-Frame-Options", "SAMEORIGIN")
		;
	}
	
	@Test(priority = 2)
	void extractHeaders()
	{
		Response response=given()
		
		.when()
			.get("https://www.google.com/");
		
		//get single header value
			String contenttypevalue=response.getHeader("Content-Type");
			System.out.println(contenttypevalue);
		
		//get all headers key and value
		Headers myheader=response.headers();
		for(Header header:myheader)
		{
			System.out.println(header.getName()+" ==> "+header.getValue());
		}
	}
}
