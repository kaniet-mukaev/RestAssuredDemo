import asserts.ApiAssert;
import entities.ErrorResponse;
import entities.Post;
import io.qameta.allure.Description;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import entities.User;
import staticData.StatusCodes;
import utils.EntityGenerator;

import java.util.List;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static staticData.ErrorMessages.EMAIL_HAS_ALREADY_BEEN_TAKEN;
import static staticData.Fields.EMAIL;

public class UserTest extends BaseApiTest{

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
    @Tag("smoke")
    @Description("create user with valid data")
    void createUserWithValidData() {
        User user = EntityGenerator.generateUser();

        User createdUser = gorestApp.getUserController().createUser(user);

        ApiAssert.assertThat(gorestApp.getUserController().getResponse())
                .isCorrectStatusCode(StatusCodes.HTTP_CREATED);

        Assertions.assertEquals("cloudflare", gorestApp.getUserController()
                .getResponse().getHeader("Server"));


        Assertions.assertTrue(gorestApp.getUserController()
                .getResponse().getTime() <= 5000, "The server did not return the answer within 5000 m/seconds, Actual return time is: " + gorestApp.getUserController()
                .getResponse().getTime());

        Assertions.assertTrue(gorestApp.getUserController()
                .getResponse().getBody().asString().length() < 500, "Response size must be under 500 kb, Actual size is: " + gorestApp.getUserController()
                .getResponse().getBody().asString().length());

        Post post = gorestApp.getPostController().createPost(EntityGenerator.generatePost(), createdUser.getId());
    }

    @Test
    void createNewUserWithInvalidData() {
        User user = User.builder()
                .name("Kaniet")
                .email("test@test.com")
                .gender("male")
                .status("active")
                .build();

        Response response = gorestApp.getUserController().createUserNegative(user);

        ApiAssert.assertThat(gorestApp.getUserController().getResponse())
                .isCorrectStatusCode(StatusCodes.HTTP_SC_UNPROCESSABLE_ENTITY);


        step("проверка тела ошибки через entity", () -> {
            List<ErrorResponse> errors = response.as(new TypeRef<>() {});

            assertThat(errors)
                    .isNotEmpty()
                    .anySatisfy(error -> {
                        assertThat(error.getField()).isEqualTo(EMAIL);
                        assertThat(error.getMessage()).isEqualTo(EMAIL_HAS_ALREADY_BEEN_TAKEN);
                    });
        });
    }
}
