package Day2;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Arrays;
import java.util.HashMap;

public class PostMehtod 
{
	//1) post body using HashMap.
	//@Test(priority = 1)
/*	public void postBodyUsingHashMap()
	{
		HashMap hm=new HashMap();
		hm.put("id", 4);
		hm.put("name", "KKK");
		hm.put("location", "BBB");
		hm.put("phone", "952633668");
		String[] courses = {"enjoy", "timePass"};
		hm.put("courses", courses);
		given()
			.contentType(ContentType.JSON)
			.body(hm)
		.when()
			.post("http://localhost:3000/students/")
		.then()
			.statusCode(201)
			.body("courses[0]", equalTo("enjoy"))
			.body("courses[1]", equalTo("timePass"))
			.log().all();
	}*/
	
	//2)post body using org.json Liabrery
/*	@Test (priority = 1)
	public void postBodyUsingJsonLiabrery()
	{
		JSONObject data= new JSONObject();
		data.put("id", "4");
		data.put("name", "VVV");
		data.put("location", "BBB");
		data.put("phone", "952633668");
		//String[] courses = {"enjoy", "timePass"};
		data.put("courses1", Arrays.asList("enjoy", "timePass"));
		given()
			.contentType(ContentType.JSON)
			.body(data.toString())
		.when()
			.post("http://localhost:3000/students/")
		.then()
			.statusCode(201)
			.body("courses1[0]", equalTo("enjoy"))
			.body("courses1[1]", equalTo("timePass"))
			.log().all();		
	}	*/
/*	@Test(priority = 1)
	public void postBodyUsingPOJO()
	{
		POJORequestClass data= new POJORequestClass();
		data.setId("4");
		data.setName("Harshad");
		data.setLocation("Pune");
		data.setPhone("9852022336");
		String[] courses = {"enjoy", "timePass"};
		data.setCourses(courses);
		given()
			.contentType(ContentType.JSON)
			.body(data)
		.when()
			.post("http://localhost:3000/students/")
		.then()
			.statusCode(201)
			.body("courses[0]", equalTo("enjoy"))
			.body("courses[1]", equalTo("timePass"))
			.log().all();		
	}
*/
	@Test(priority = 1)
	public void postBodyUsingPOJO() throws FileNotFoundException
	{
		FileReader File = new FileReader(".//body.json");
		JSONTokener tokener = new JSONTokener(File);
		JSONObject data= new JSONObject(tokener);
		given()
			.contentType(ContentType.JSON)
			.body(data.toString())
		.when()
			.post("http://localhost:3000/students/")
		.then()
			.statusCode(201)
			.body("courses[0]", equalTo("enjoy"))
			.body("courses[1]", equalTo("timePass"))
			.log().all();		
	}
	
	@Test (priority = 2)
	public void deleteStudent()
	{
		given()
		
		.when()
			.delete("http://localhost:3000/students/4")
		.then()
			.statusCode(200);
	}
}
