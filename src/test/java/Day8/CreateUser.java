package Day8;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.http.ContentType;
public class CreateUser 
{
	@Test
	public void createUser(ITestContext context)
	{
		JSONObject jo= new JSONObject();
		Faker feaker= new Faker();
		jo.put("name", feaker.name().name());
		jo.put("email", feaker.internet().safeEmailAddress());
		jo.put("gender", "Male");
		jo.put("status", "Active");
		String bearerToken="0507664d9f998a99dd58408992b76b97f8c70fa2bb1cbee75af717fcfa102a28";
		int id;
		
		id=given()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer "+bearerToken)
			.body(jo.toString())
		.when()
			.post("https://gorest.co.in/public/v2/users")
			.jsonPath().getInt("id");
		
		System.out.println("Generated ID is "+id);
		//context.setAttribute("user_id", id); // set varibale at test level in testng xml
		context.getSuite().setAttribute("user_id", id); // set variable at suite level in testng xml
	}
}
