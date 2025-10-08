package contoller;

import entities.Comment;
import entities.Post;
import io.qameta.allure.Step;
import lombok.Getter;
import request.ApiRequest;
import utils.ObjectConverter;

import static staticData.Endpoints.*;

@Getter
public class CommentController extends ApiRequest {

    public CommentController(String URL) {
        super(URL);
    }

    @Step("get all comments")
    public Comment[] getComments() {
        this.response = get(getEndpoint(PUBLIC, V2, COMMENTS));
         return this.response.as(Comment[].class);
    }

    @Step("create comment {0}")
    public Comment createComment(Comment comment, int postID) {
        this.response = post(getEndpoint(PUBLIC, V2, POSTS, String.valueOf(postID), COMMENTS),
                ObjectConverter.convertJavaObjectToJsonObject(comment));
        return this.response.as(Comment.class);
    }
}
