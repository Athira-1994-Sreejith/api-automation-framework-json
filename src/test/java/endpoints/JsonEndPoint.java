package endpoints;

import io.restassured.http.ContentType;
import models.UserRequest;
import models.UserResponse;
import static io.restassured.RestAssured.given;
		
public class JsonEndPoint {

    
    public static UserResponse endtoendexecution(String title, String body, int userId) {
        
        System.out.println(">>> Starting JSONPlaceholder POST Request...");
        
        	
        // utils.ExtentListener.test.info("Starting API POST Workflow");

        UserRequest payload = new UserRequest(title, body, userId);
        
        return given().log().all()
                .contentType(ContentType.JSON)
                .body(payload)
            .when()
                .post("posts")
            .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(UserResponse.class);
    }

    
    public static UserResponse getPostDetails(int postId) {
        
        System.out.println(">>> Starting JSONPlaceholder GET Request for ID: " + postId);
        
        // utils.ExtentListener.test.info("Starting API GET Workflow for ID: " + postId);

        return given().log().all()
            .when()
                .get("posts/" + postId)
            .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(UserResponse.class);
    }
}