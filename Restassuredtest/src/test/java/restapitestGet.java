import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import junit.framework.Assert;

public class restapitestGet {
	
	//https://api.restful-api.dev/objects/7
	//https://api.restful-api.dev/objects/7
    
	@Test
	void testcase1()
	{
		Response res=RestAssured.get("https://api.restful-api.");
		System.out.println(res.asString());
		System.out.println("Status code="+res.statusCode());
		System.out.println("Resp body="+res.getBody().asString());
		System.out.println("Resp time="+res.getTime());
		System.out.println("Resp header="+res.getHeader("Content-Type"));
		
		int actualstcd=res.getStatusCode();
		int expstcd=400;
		
		Assert.assertEquals(expstcd, actualstcd);
	}
	
	
	}

