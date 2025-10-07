package contoller;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.Getter;
import utils.ObjectConverter;
import entities.User;
import request.ApiRequest;

import static staticData.Endpoints.*;
@Getter
public class UserController extends ApiRequest {

    public UserController(String URL) {
        super(URL);
    }

    @Step("get all users")
    public User[] getUsers() {
        this.response = get(getEndpoint(PUBLIC, V2, USERS));
         return this.response.as(User[].class);
    }

    @Step("create new user {0}")
    public User createUser(User user) {
        this.response = post(getEndpoint(PUBLIC, V2, USERS), ObjectConverter.convertJavaObjectToJsonObject(user));
        return this.response.as(User.class);
    }

    @Step("create new user negative case {0}")
    public Response createUserNegative(User user) {
        this.response = post(getEndpoint(PUBLIC, V2, USERS),
                ObjectConverter.convertJavaObjectToJsonObject(user));
        return this.response;
    }
}
