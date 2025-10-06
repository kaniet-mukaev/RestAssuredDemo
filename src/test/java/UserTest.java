import asserts.ApiAssert;
import config.ConfigurationManager;
import contoller.UserController;
import org.junit.jupiter.api.Test;
import entities.User;
import staticData.StatusCodes;

public class UserTest {

    @Test
    void getAllUsers() {
        UserController userController = new UserController(ConfigurationManager.getAppConfig().baseUrl());
        User[] users = userController.getUsers();
        for (User u : users) {
            System.out.println(u.getName());
        }
    }

    @Test
    void createUserWithValidData() {
        UserController userController = new UserController(ConfigurationManager.getAppConfig().baseUrl());
        User user = User.builder()
                .name("Sam")
                .email("sam17@gmail.com")
                .gender("male")
                .status("active")
                .build();

        User createdUser = userController.createUser(user);

        ApiAssert.assertThat(userController.getResponse())
                .isCorrectStatusCode(StatusCodes.HTTP_CREATED);
    }
}
