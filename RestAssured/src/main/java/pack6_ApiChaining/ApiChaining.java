package pack6_ApiChaining;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiChaining {

	int userId=1;
//	@Test (priority=1)
	public void creatUser() {
		
		Pojo pojoObj = new Pojo();
		pojoObj.setId(7);
		pojoObj.setCity("Noida");
		pojoObj.setFirst_name("Rohit");
		pojoObj.setLast_name("Sharma");
		pojoObj.setAvatar("https://reqres.in/img/faces/4-image.jpg");
		

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://localhost:3000/data");
		requestSpe.body(pojoObj);
		Response response = requestSpe.when().post();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 201);
		userId=response.getBody().jsonPath().getInt("id");
		System.out.println("userId : "+userId);
		
		System.out.println("----------------------------------");
	}
	
	
	@Test(priority=3)
	public void getUser() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://localhost:3000/data/"+userId);
		
		Response response = requestSpe.when().get();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority=4)
	public void updateUser() {
		Pojo pojoObj = new Pojo();
		pojoObj.setId(10);
		
		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://localhost:3000/data/"+userId);
		
		Response response = requestSpe.when().put();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=5)
	public void deleteUser() {

		RequestSpecification requestSpe = RestAssured.given();
		requestSpe.baseUri("http://localhost:3000/data/"+userId);
		
		Response response = requestSpe.when().delete();

		System.out.println(response.getBody().asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 204);
	}
}
