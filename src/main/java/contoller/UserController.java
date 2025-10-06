package contoller;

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

    public User[] getUsers() {
        this.response = get(getEndpoint(PUBLIC, V2, USERS));
         return this.response.as(User[].class);
    }

    public User createUser(User user) {
        this.response = post(getEndpoint(PUBLIC, V2, USERS), ObjectConverter.convertJavaObjectToJsonObject(user));
        return this.response.as(User.class);
    }
}
