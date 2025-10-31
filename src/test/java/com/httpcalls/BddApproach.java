package com.httpcalls;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class BddApproach {
	
	
	
	
	@Test
	public void getListOfUser() {
		String 	baseURI = "https://reqres.in";
		RestAssured.given()
					  .baseUri("https://reqres.in/api/users?page=3")
					
					.when()
					  .get()
					
					.then()
					   .log().all()
					   .statusCode(200)
					    .statusLine("HTTP/1.1 200 OK")
					    .contentType("application/json; charset=utf-8");
		
	}
	
	@Test
	public void getSingleUser() {
		String baseURi = "https://reqres.in/api/users";
		RestAssured.given()
						.baseUri(baseURi)
						.header("x-api-key","reqres-free-v1")
				.when()
					.get("/2")
				.then()
				.log().all()
				.statusCode(404)
				.statusLine("HTTP/1.1 404 Not Found");	
	}
	
	
	@Test
	public void postCall() {
		RestAssured.given()
							.baseUri("https://reqres.in/api/users")
							.contentType("application/json")
							.header("x-api-key","reqres-free-v1")
							.body("{\r\n"
									+ "    \"name\": \"Dhanush\",\r\n"
									+"    \"Role\": \"QA\",\r\n"
									+"    \"Salary\": \"15LPA\",\r\n"
									+ "    \"job\": \"Testing\"\r\n"
									+ "}")
					
							.when()
								.post()
									
							.then()
							   	.statusCode(201)
							   	.statusLine("HTTP/1.1 201 Created")
							   	.log().all();	
	}
}
