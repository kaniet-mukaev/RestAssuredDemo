import asserts.ApiAssert;
import config.ConfigurationManager;
import contoller.UserController;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import entities.User;
import staticData.StatusCodes;

import static io.qameta.allure.Allure.step;

public class UserTest extends BaseApiTest{

    //вложен loop
    //проверка на не нал
    //проверка каждого поля на тип данных
    //gender и status могут состоять только из 2 предусмотренных вариантов
    @Test
    @Tag("smoke")
    @Description("get all user")
    void getAllUsers() {
        User[] users = gorestApp.getUserController().getUsers();
        Assertions.assertEquals(10, users.length, "number of users is not equals");
        for (User user : users) {
            step("Verify that user id is not null and id is digit", () -> {
                        Assertions.assertTrue(user.getId() > 0, "User ID must be positive");
                        Assertions.assertTrue(
                                String.valueOf(user.getId()).matches("\\d+"),
                                "User ID should contain only digits"
                        );
                    });

            step("Verify that user name is not null and not empty", () -> {
                        Assertions.assertTrue(
                                user.getName() != null && !user.getName().isEmpty(),
                                "User name must not be empty"
                        );
                    });

            step("Verify that user email is not null and not empty, also email contain '@', domain and TLD", () -> {
                        Assertions.assertTrue(
                                user.getEmail() != null && !user.getEmail().isEmpty(),
                                "Email must not be empty"
                        );

                        Assertions.assertTrue(
                                user.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[A-Za-z]{2,}$"),
                                "Email must be valid and contain '@', domain and TLD"
                        );
                    });


            Assertions.assertFalse(user.getGender().isEmpty(), "gender can not be null");

            Assertions.assertTrue(user.getGender().equals("male") ||
                    user.getGender().equals("female"), "gender must be only male or female");

            Assertions.assertFalse(user.getStatus().isEmpty(), "status can not be null");

            Assertions.assertTrue(user.getStatus().equals("active") ||
                    user.getStatus().equals("inactive"), "status must be only active or inactive");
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
