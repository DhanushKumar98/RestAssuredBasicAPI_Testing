package day2;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

/* Different ways to create POST request body
 * 1) Post request body using Hashmap
 * 2) Post request body creation using org.JSON
 * 3) Post request body creation using POJO Class
 * 4) Post request using external json file data
*/

public class DiffwaysToCreatePostRequestBody {

	// 1) Post request body using Hashmap

	// @Test(priority = 1)
	void testPostusingHashMap() {

		HashMap data = new HashMap();

		data.put("name", "Scott");
		data.put("location", "France");
		data.put("phone", "123456");

		String courseArr[] = { "C", "C++" };

		data.put("courses", courseArr);

		RestAssured.given().contentType("application/json").body(data).when().post("http://localhost:3000/students")
				.then().statusCode(201).statusLine("HTTP/1.1 201 Created").body("name", equalTo("Scott"))
				.body("location", equalTo("France")).body("phone", equalTo("123456")).body("courses[0]", equalTo("C"))
				.body("courses[1]", equalTo("C++")).header("Content-Type", "application/json").log().all();
	}

	// Deleting student record
	//@Test(priority = 1)
	void testDelete() {
		given()
				.when().delete("http://localhost:3000/students/7787").then().statusCode(200);
	}

	
	
	// 2) Post request body creation using org.JSON Libray
	//@Test
	void testPostusingJsonLibrary() { 
		
		JSONObject data = new JSONObject();
		
		data.put("name","Scott");
		data.put("location","France");
		data.put("phone", "123456");
		
		String coursesArr[] = {"C","C++"};
		data.put("courses",coursesArr);
		
		given() 
				.contentType("application/json")
				.body(data.toString())
		      .when()
		      		.post("http://localhost:3000/students") 
		   
		             .then()
		             	.body("name",equalTo("Scott"))
		             	.body("location",equalTo("France"))
		             	.body("phone",equalTo("123456"))
		             	.body("courses[0]",equalTo("C"))
		             	.body("courses[1]",equalTo("C++"))
		             	.header("Content-Type","application/json")
		             	.statusCode(201)
		             	.statusLine("HTTP/1.1 201 Created")
		             	.log().all();	
	}
	
	
	// 3) Post request body creation using POJO Class
	
	//@Test
	void testPostUsingPOJO() {
		
		Pojo_PostRequest data = new Pojo_PostRequest();
		
			data.setName("Scott");
			data.setLocation("France");
			data.setPhone("123456");
			String coursesArr[] = {"C","C++"};
			data.setCourses(coursesArr);
			
			given()
					.contentType("application/json")
					.body(data)
		
			.when()
					.post("http://localhost:3000/students")

			
			.then()
					.statusCode(201)
					.statusLine("HTTP/1.1 201 Created")
					.header("Content-Type","application/json")
					.log().all();	
	}
	
	
	// 4) Post request using external json file data
	
	@Test
	void  testPostUsingExternalJsonFile() throws FileNotFoundException {
		
		File file = new File(".\\body.json");
		
		FileReader fr = new FileReader(file);
		
		JSONTokener jt = new JSONTokener(fr);
		
		JSONObject data = new JSONObject(jt);
		
		
		
		given()
				.contentType("application/json")
				.body(data.toString())
		
		.when()
				.post("http://localhost:3000/students")
		
		.then()
				.statusCode(201)
				.statusLine("HTTP/1.1 201 Created")
				.header("Content-Type","application/json")
				.log().all()
				.body("name",equalTo("Scott"))
				.body("location",equalTo("France"))
				.body("courses[0]",equalTo("C"))
				.body("courses[1]",equalTo("C++"));
				
				
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
