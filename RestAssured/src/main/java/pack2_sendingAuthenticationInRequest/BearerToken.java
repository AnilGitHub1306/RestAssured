package pack2_sendingAuthenticationInRequest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BearerToken {

	@Test
	public void bearerToken() {

		//"https://httpbin.org/bearer" -H "accept: application/json" -H "Authorization: abcdefghijkl1234567890"
		RequestSpecification requestSpe = RestAssured.given();

		requestSpe.baseUri("https://httpbin.org");
		requestSpe.basePath("/bearer");
		requestSpe.headers("Authorization", "abcdefghijkl1234567890");
		requestSpe.header("accept", "application/json");

		Response response = requestSpe.when().get();
		
		
		System.out.println("Response Status: " + response.getStatusLine());
		System.out.println(response.body().asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
