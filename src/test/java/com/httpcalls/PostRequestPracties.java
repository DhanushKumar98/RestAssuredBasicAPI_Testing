package com.httpcalls;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PostRequestPracties {
	@Test(priority = 1)
	public void postCall() {
		String baseURI = "https://reqres.in";
		RestAssured.given()
					.baseUri(baseURI)
					.contentType("application/json")
					.header("x-api-key", "reqres-free-v1")
				    .body("{\r\n" + "   \"name\": \"Sachin\",\r\n" + "    \"City\": \"Vellore\",\r\n"
						+ "     \"job\": \"SDET\"\r\n" + "}")
				    .when()
				    .post("/api/users")
				    .then().log().all()
				    .statusCode(201)
				    .statusLine("HTTP/1.1 201 Created");
	}

	@Test(priority = 2)
	public void postCallRegister() {
		String postCall = "https://reqres.in";
		RestAssured.given()
						.baseUri(postCall)
						.contentType("application/json")
						.header("x-api-key", "reqres-free-v1")
				        .body("{\r\n" + "    \"email\": \"eve.holt@reqres.in\",\r\n" + "    \"password\": \"pistol\"\r\n" + "}")
				        .when()
				        .post("/api/register")
				        .then()
				        .log().all()
				        .statusCode(200)
				        .statusLine("HTTP/1.1 200 OK");
	}

	@Test(priority = 3)
	public void postCallRegisterUnsuccessful() {
		String baseURI = "https://reqres.in";
		RestAssured.given().baseUri(baseURI).contentType("application/json").header("x-api-key", "reqres-free-v1")
				.body("{\r\n" + "    \"email\": \"sydney@fife\"\r\n" + "}").when().post("/api/register").then().log()
				.all().statusCode(400).statusLine("HTTP/1.1 400 Bad Request");
	}

	@Test(priority = 4)
	public void loginSuccessfullRequest() {
		String baseURI = "https://reqres.in";
		RestAssured.given().baseUri(baseURI).contentType("application/json").header("x-api-key", "reqres-free-v1")
				.body("{\r\n" + "    \"email\": \"eve.holt@reqres.in\",\r\n" + "    \"password\": \"cityslicka\"\r\n"
						+ "}")
				.when().post("/api/login").then().log().all().statusCode(200).statusLine("HTTP/1.1 200 OK");
	}

	@Test(priority = 5)
	public void getRequest() {
		String baseURI = "http://localhost:3000/students";	
		RestAssured.given()
							.baseUri(baseURI)
											.contentType("application/json")
					
						.when()
							.get()
						.then()
							.log().all()
							.statusCode(200)
							.statusLine("HTTP/1.1 200 OK");
		
		
		
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
