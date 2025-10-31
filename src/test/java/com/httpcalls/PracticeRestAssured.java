package com.httpcalls;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class PracticeRestAssured {
	
	@Test(priority = 1)
	public void getRequest() {
		String baseURI = "https://reqres.in/";
		RestAssured.given()
				.baseUri(baseURI)
				.contentType("application/json")
				.header("x-api-key","reqres-free-v1")
		.when()
				.get("/api/users/2")
		.then()
				.log().all()
				.statusCode(200)
				.statusLine("HTTP/1.1 200 OK");	
	}
	
	@Test(priority = 2)
	public void getListOfUser() {
		String baseURI = "https://reqres.in/";
			RestAssured.given()
					.baseUri(baseURI)
					.contentType("application/json")
					.header("x-api-key","reqres-free-v1")
			.when()
					.get("api/users?page=2")
			.then()
					.log().all()
					.statusCode(200)
					.statusLine("HTTP/1.1 200 OK");
		
	}
	
	@Test(priority = 3)
	public void getUserNotFound() {
		String baseURI = "https://reqres.in/";
		  RestAssured.given()
							.baseUri(baseURI)
							.contentType("application/json")
							.header("x-api-key","reqres-free-v1")
					.when()
							.get("/api/users/23")
					.then()
							.log().all()
							.statusCode(404)
							.statusLine("HTTP/1.1 404 Not Found");
		
	}
	
	@Test(priority = 4)
	public void getListResources() {
		String baseURI = "https://reqres.in/";
		RestAssured.given()
							.baseUri(baseURI)
							.contentType("application/json")
							.header("x-api-key","reqres-free-v1")
					.when()
							.get("/api/unknown")
							
					.then()
							.log().all()
							.statusCode(200)
							.statusLine("HTTP/1.1 200 OK");		
	}
	
	@Test(priority = 5)
	public void singleResources() {
		String baseURI = "https://reqres.in";
		RestAssured.given()
							.baseUri(baseURI)
							.contentType("application/json")
							.header("x-api-key","reqres-free-v1")
					.when()
							.get("/api/unknown/2")
					
					.then()
							.log().all()
							.statusCode(200)
							.statusLine("HTTP/1.1 200 OK");						
	}
	
	@Test(priority = 6)
	public void SingleResouceNotFound() {
		String baseURI = "https://reqres.in";
		RestAssured.given()
							.baseUri(baseURI)
							.contentType("application/json")
							.header("x-api-key","reqres-free-v1")
					.when()
							.get("/api/unknown/23")
					.then()
							.log().all()
							.statusCode(404)
							.statusLine("HTTP/1.1 404 Not Found");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
