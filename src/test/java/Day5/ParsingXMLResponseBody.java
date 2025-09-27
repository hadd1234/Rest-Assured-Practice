package Day5;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
public class ParsingXMLResponseBody 
{
	@Test (priority = 1)
	void testXMLResponse()
	{
		given()
			
		.when()
			.get("https://mocktarget.apigee.net/xml")
		.then()
			.statusCode(200)
			.header("content-type","application/xml; charset=utf-8")
			.body("root.city", equalTo("San Jose"))
		;
		
	}
	
	@Test(priority = 2)
	void testXMLResposeObj()
	{
		Response res=given()
			
		.when()
			.get("https://mocktarget.apigee.net/xml");
		
		assertEquals(res.getStatusCode(), 200);
		assertEquals(res.getContentType(), "application/xml; charset=utf-8");
		String city=res.xmlPath().get("root.city");
		assertEquals(city, "San Jose");
		Headers headers =res.headers();
		for(Header header:headers)
		{
			System.out.println(header.getName()+" => "+header.getValue());
		}
	}
	
	@Test(priority = 3)
	void testXMLResponseUsingXMLPath()
	{
		Response res=given()
				
				.when()
					.get("https://mocktarget.apigee.net/xml");
		XmlPath xmlObj = new XmlPath(res.asString());
		List<String> root=xmlObj.getList("root");
		System.out.println(root.size());
	}
}
