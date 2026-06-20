package RestAssuredTest;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestAssuredTest {

    @Test
    public void postRequest() {

       
        JSONObject request = new JSONObject();
        request.put("name", "Tony");
        request.put("job", "Tester");

       
        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(request.toString())
                .post("https://reqbin.com/echo/post/json");

      
        System.out.println("Status Code: " + response.getStatusCode());

        System.out.println("Response:");
        System.out.println(response.asPrettyString());

        System.out.println("Response Body:");
        System.out.println(response.getBody().asPrettyString());

        System.out.println("Status Line: " + response.getStatusLine());

        System.out.println("Content Type: " + response.getContentType());

        System.out.println("Response Time: " + response.getTime() + " ms");
    }
}