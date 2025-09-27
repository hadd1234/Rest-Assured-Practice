package Day8;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class GetUser 
{
	@Test
	public void getUser(ITestContext context)
	{
		int id= (int) context.getSuite().getAttribute("user_id");
		String bearerToken = "0507664d9f998a99dd58408992b76b97f8c70fa2bb1cbee75af717fcfa102a28";
		given()
			.header("Authorization", "Bearer "+bearerToken)
			.pathParam("id",id)
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(200)
			.log().all()
		;
	}
}
