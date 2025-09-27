package Day1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class HTTPRequest 
{
	int id;
	@Test(priority = 1)
	void getUsesr()
	{
		given()
		
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(200)
			.body("total", equalTo(12))
			.log().all();
	}
	
	@Test(priority = 2)
	void createUser()
	{
		HashMap data=new HashMap();
		data.put("name", "Harshad");
		data.put("job", "QA");
		
		id=given()
			.header("x-api-key","reqres-free-v1")
			.contentType(ContentType.JSON)
			.body(data)
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");
		
		/*	.then()
			.statusCode(201)
			.log().all(); */
	}
	
	@Test(priority = 3, dependsOnMethods = {"createUser"})
	void updateUser()
	{
		HashMap data=new HashMap();
		data.put("name", "Charu");
		data.put("job", "Analytics");
		
		given()
			.header("x-api-key","reqres-free-v1")
			.contentType(ContentType.JSON)
			.body(data)
		.when()
			.put("https://reqres.in/api/users/"+id)
					
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority = 4)
	void deleteUser()
	{
		given()
			.header("x-api-key","reqres-free-v1")
		.when()
			.delete("https://reqres.in/api/users/"+id)
		.then()
			.statusCode(204)
			.log().all();
	}
	
}
