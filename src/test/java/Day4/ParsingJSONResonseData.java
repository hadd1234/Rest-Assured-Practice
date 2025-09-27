package Day4;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class ParsingJSONResonseData 
{
	@Test (priority = 1)
	void testJsonResponsData()
	{
		given()
			
		.when()
			.get("http://localhost:3000/store")
		.then()
			.statusCode(200)
			.body("products[2].brand", equalTo("Sony"))
		;
	}
	
	@Test (priority = 2)
	void testJsonResponsfromResponseObj()
	{
		Response response=given()
			
		.when()
			.get("http://localhost:3000/store");
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.header("Connection"), "keep-alive");
		String brand=response.jsonPath().get("products[2].brand").toString();
		assertEquals(brand, "Sony");
	}
	
	@Test (priority = 3)
	void testBodyUsingJSONObject()
	{
		Response res=given()
			
		.when()
			.get("http://localhost:3000/store");
		
		JSONObject jo = new JSONObject(res.asString()); //Convert respone into JSON Object.
		//Find particular brand
		boolean status=false;
		for(int i=0; i<jo.getJSONArray("products").length(); i++)
		{
			String brands=jo.getJSONArray("products").getJSONObject(i).get("brand").toString();
			//System.out.println("Brand=>"+i+"=>"+brands);
			if(brands.equals("Samsung"))
			{
				status=true;
				break;
			}
		}
		assertEquals(status, true);
		System.out.println("Brand found");
		
		//Chect total quantity of stock.
		int totalStock=0;
		for(int i=0;i<jo.getJSONArray("products").length();i++)
		{
			int stock=jo.getJSONArray("products").getJSONObject(i).getInt("stock");
			totalStock=totalStock+stock;
		}
		System.out.println("Total stock is "+totalStock);
		assertEquals(totalStock, 105);
	}
}
