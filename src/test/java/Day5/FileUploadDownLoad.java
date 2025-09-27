package Day5;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;



public class FileUploadDownLoad
{
	@Test(priority = 1)
	void singlefileUpload()
	{
		File myfile=new File("D:\\Harshad\\Interview Preparation\\RestAssured\\day5_Parsing XML Response\\Text1.txt");
		given()
			.multiPart("file", myfile)
			.contentType(ContentType.MULTIPART)
		.when()
			.post("http://localhost:8080/uploadFile")
		.then()
			.statusCode(200)
			.body("fileName", equalTo("Text1.txt"))
			.log().all()
		;
	}

	@Test(priority = 2)
	void multiplefileUpload()
	{
		File myfile1=new File("D:\\Harshad\\Interview Preparation\\RestAssured\\day5_Parsing XML Response\\Text1.txt");
		File myfile2=new File("D:\\Harshad\\Interview Preparation\\RestAssured\\day5_Parsing XML Response\\Text2.txt");
		
		given()
			.multiPart("files", myfile1)
			.multiPart("files", myfile2)
			.contentType(ContentType.MULTIPART)
		.when()
			.post("http://localhost:8080/uploadMultipleFiles")
		.then()
			.statusCode(200)
			.body("fileName[0]", equalTo("Text1.txt"))
			.body("fileName[1]", equalTo("Text2.txt"))
		;
	}
	
	@Test(priority = 3)
	void downloadFile()
	{
		
		given()
			
		.when()
			.get("http://localhost:8080/downloadFile/Text1.txt")
		.then()
			.statusCode(200)
			.log().all()
		;
	}
	
}
