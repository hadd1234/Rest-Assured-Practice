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
public class UpdateUser 
{
	@Test
	public void updateUser(ITestContext context)
	{
		JSONObject jo= new JSONObject();
		Faker feaker= new Faker();
		jo.put("name", feaker.name().name());
		jo.put("email", feaker.internet().safeEmailAddress());
		jo.put("gender", "Female");
		jo.put("status", "Inactive");
		String bearerToken="0507664d9f998a99dd58408992b76b97f8c70fa2bb1cbee75af717fcfa102a28";
		int id=(int) context.getSuite().getAttribute("user_id");
		
		given()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer "+bearerToken)
			.body(jo.toString())
			.pathParam("id",id)
		.when()
			.put("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
