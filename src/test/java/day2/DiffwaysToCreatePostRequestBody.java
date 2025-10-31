package day2;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import java.util.HashMap;

/* Different ways to create POST request body
 * 1) Post request body using Hashmap
 * 2) Post request body creation using org.JSON
 * 3) Post request body creation using POJO Class
 * 4) Post request using external json file data
*/

public class DiffwaysToCreatePostRequestBody {

	//1) Post request body using Hashmap
	
		@Test(priority = 1)
		 void testPostusingHashMap() {
			 
			 HashMap data = new HashMap();
			 
			 
			 data.put("name","Scott");
			 data.put("location","France");
			 data.put("phone","123456");
			 
			 
			 String courseArr[] = {"C","C++"};
			 
			 data.put("courses", courseArr);
			 
			 
			 RestAssured.given()
			 		.contentType("application/json")
			 		.body(data)
			 .when()
			 		.post("http://localhost:3000/students")
			 .then()
			 		.statusCode(201)
			 		.statusLine("HTTP/1.1 201 Created")
			 		.body("name",equalTo("Scott"))
			 		.body("location",equalTo("France"))
			 		.body("phone",equalTo("123456"))
			 		.body("courses[0]",equalTo("C"))
			 		.body("courses[1]",equalTo("C++"))
			 		.header("Content-Type","application/json")
			 		.log().all();
		 }
		
		
		@Test(priority =2)
		void testDelete() {
			 
			RestAssured.given()
	
			.when()
					.delete("http://localhost:3000/students/4")
			.then()
					.statusCode(200);		
		}
	
	
	

}
