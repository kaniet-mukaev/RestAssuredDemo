package demo;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import entities.User;
import utils.ObjectConverter;

import java.util.List;

public class GorestDemo {

    @Test
    void demo1() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://gorest.co.in/");
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.accept(ContentType.JSON);

        Response response = requestSpecification.get("public/v2/users");
//        response.prettyPrint();
        List<User> users = ObjectConverter.convertJsonArrayToListOfObj(response.asPrettyString(), User[].class);
        users.forEach(user -> System.out.println(user.getName()));
    }

    @Test
    void createUserTest() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://gorest.co.in/");
        requestSpecification.header("Authorization",
                "Bearer 7101a24c16caf6dfa0ea6db79a80c514f1fe16a8b5472aa0950ccde89cfb0452");
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.accept(ContentType.JSON);
        User john = User.builder()
                .name("John")
                .email("john1234@gmail.com")
                .gender("male")
                .status("active")
                .build();
        requestSpecification.body(ObjectConverter.convertJavaObjectToJsonObject(john));

        Response response = requestSpecification.post("public/v2/users");
        response.prettyPrint();

        JsonPath jsonPath = response.jsonPath();
        int id = jsonPath.getInt("id");
        String name = jsonPath.getString("name");
        String email = jsonPath.getString("email");
        String gender = jsonPath.getString("gender");
        String status = jsonPath.getString("status");

        User user = ObjectConverter.convertJsonObjectToJavaObject(response.body().asPrettyString(), User.class);
        System.out.println(user);
    }
}

//Rest Assured has 2 main interface:
//1) RequestSpecification: тело запроса, URL, токены и т.д.
//2) Response: тело ответа, headers, time, request answer code
