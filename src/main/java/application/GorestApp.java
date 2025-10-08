package application;

import contoller.CommentController;
import contoller.PostController;
import contoller.UserController;
import lombok.Data;

@Data
public class GorestApp {

    private UserController userController;
    private PostController postController;
    private CommentController commentController;

    public GorestApp(String url) {
        this.userController = new UserController(url);
        this.postController = new PostController(url);
        this.commentController = new CommentController(url);
    }
}
