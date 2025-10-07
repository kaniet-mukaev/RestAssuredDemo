package application;

import contoller.UserController;
import lombok.Data;

@Data
public class GorestApp {

    private UserController userController;

    public GorestApp(String url) {
        this.userController = new UserController(url);
    }
}
