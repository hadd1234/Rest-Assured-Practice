package Day6;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;

public class JSONSchemaValidation 
{
	@Test (priority = 1)
	void JSONSchemaValidator()
	{
		given()
		
		.when()
			.get("http://localhost:3000/store")
		.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("StoreJsonSchema.json"))
			.log().all()
		;
	}
	
	@Test (priority = 2)
	void XMLSchemaValidator()
	{
		given()
			.contentType(ContentType.XML)
		.when()
			.post("https://mocktarget.apigee.net/xml")
		.then()
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("root.xsd"))
			.log().all();
		;
	}
}
