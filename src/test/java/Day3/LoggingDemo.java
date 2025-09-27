package Day3;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class LoggingDemo
{
	@Test()
	void loggin()
	{
		given()
		
		.when()
			.get("https://www.google.com/")
		.then()
			//.log().body() only body logged
			//.log().cookies() only cookies logged
			//.log().headers() only headers logged
			.log().all()
		;
	}
}
