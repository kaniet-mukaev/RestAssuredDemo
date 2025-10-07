package contoller;

import entities.Post;
import entities.User;
import io.qameta.allure.Step;
import lombok.Getter;
import request.ApiRequest;
import utils.ObjectConverter;

import static staticData.Endpoints.*;

@Getter
public class PostController extends ApiRequest {

    public PostController(String URL) {
        super(URL);
    }

    @Step("get all posts")
    public Post[] getPosts() {
        this.response = get(getEndpoint(PUBLIC, V2, POSTS));
         return this.response.as(Post[].class);
    }

    @Step("create new post {0}")
    public Post createPost(Post post, int userID) {
        this.response = post(getEndpoint(PUBLIC, V2, USERS, String.valueOf(userID), POSTS),
                ObjectConverter.convertJavaObjectToJsonObject(post));
        return this.response.as(Post.class);
    }
}
