package Day7;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Authentication 
{
	@Test(priority=1)
	void basicAuthentication()
	{
		given()
			.auth().basic("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.log().all()
		;		
	}
	@Test(priority = 2)
	void digestAuthentication()
	{
		given()
			.auth().digest("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.log().all()
		;		
	}
	@Test(priority = 3)
	void premptiveAuthentication()
	{
		given()
			.auth().preemptive().basic("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.log().all()
		;		
	}
	@Test (priority = 4)
	void bearerAuthentication() 
	{
		String bearertoken = "QpwL5tke4Pnpja7X4";
		given()
			.headers("Authorization",bearertoken)
		.when()
			.get("https://reqres.in/api/users/2")
		.then()
			.statusCode(200)
			.log().all();	
	}
	@Test (priority = 5)
	void oauth2Authorization() 
	{
		String bearertoken = "QpwL5tke4Pnpja7X4";
		given()
			.auth().oauth2(bearertoken)
		.when()
			.get("https://reqres.in/api/users/2")
		.then()
			.statusCode(200)
			.log().all();	
	}
	@Test (priority = 6)
	void testAPIKeyAuthentication()
	{
		
		given()
			.queryParam("apiid", "c60f066fbd6820088041d03cd40c9460")
		.when()
			.get("api.openweathermap.org/data/2.5/forecast/daily?q=London&units=metric&cnt=7")
		.then()
			.statusCode(200)
			.log().all();		
	}

}
