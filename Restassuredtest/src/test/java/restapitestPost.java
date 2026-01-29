import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class restapitestPost {
	
	@Test
	public void test1()
	{
		JSONObject jsondata=new JSONObject();
		jsondata.put("userId", "10");
		jsondata.put("body", "Hello, world!");
		jsondata.put("title","My Post");
		
		RestAssured.baseURI="https://jsonplaceholder.typicode.com/posts";
		RestAssured.given().header("content-type", "application/json").	
		contentType(ContentType.JSON).
		body(jsondata.toString()).
		when().post().
		then().statusCode(201).log().all();
	}

}


