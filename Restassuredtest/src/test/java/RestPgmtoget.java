import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import junit.framework.Assert;

public class RestPgmtoget {
	
	@Test
	void testcase1() 
	{
       Response res=RestAssured.get("https://api.restful-api/object");
       System.out.println(res.asString());
       System.out.println(res.getBody().asString());
       System.out.println(res.getHeader("content-type"));
       System.out.println(res.getTime());
       
       Assert.assertEquals(201, res.getStatusCode());
	}

}
