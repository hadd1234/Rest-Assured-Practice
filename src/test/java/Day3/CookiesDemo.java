package Day3;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import groovy.util.MapEntry;
import io.restassured.response.Response;
public class CookiesDemo 
{
	@Test(priority = 1)
	void cooliesCheck()
	{
		given()
		
		.when()
			.get("https://www.google.com/")
		.then()
			.cookie("AEC", "AaJma5sh99wBkmMUjN7w3xE29IbdRgPAqxBQxVFVNOpH_eQQZyKv0UWqHA")
			.statusCode(200)
			.log().all()
		;
	}
	
	@Test(priority=2)
	void multipleCookies()
	{
		Response response =given()
		
		.when()
			.get("https://www.google.com/");
	//get single cookie
		String singleCookie=response.getCookie("AEC");
		System.out.println("Value of AES is: "+singleCookie);
	
	//get multiple cookies and print it
		Map<String,String> map=response.getCookies();
		System.out.println("All Cookies name: "+map.keySet());
		for(Map.Entry<String, String> entry: map.entrySet())
		{
			System.out.println(entry);
		}
	}
}
