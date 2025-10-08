import asserts.ApiAssert;
import entities.Comment;
import entities.Post;
import entities.User;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import staticData.StatusCodes;
import utils.EntityGenerator;

import static io.qameta.allure.Allure.step;

public class E2ETest extends BaseApiTest {

    @Test
    @Tag("E2E")
    @Description("create new comment under the post")
    void createCommentUnderThePostTest() {

        User user = gorestApp.getUserController().createUser(EntityGenerator.generateUser());

        Post post = gorestApp.getPostController().createPost(EntityGenerator.generatePost(), user.getId());

        String commentName = "Kaniet";
        String commentEmail = "superemail@gmail.com";
        String commentBody = "Some text";

        Comment comment = gorestApp.getCommentController().createComment(Comment.builder()
                .name(commentName)
                .email(commentEmail)
                .body(commentBody)
                .build(), post.getId());

        step("Проверка поля name на null и на то чтобы не был пустым и соответствовал ожидаемому результату", () -> {
            Assertions.assertEquals(commentName, comment.getName(), "имена не совпадают, Актуальное: " + comment.getName());
        });

        step("Проверка поля email на null и на то чтобы не был пустым и соответствовал ожидаемому результату", () -> {
            Assertions.assertEquals(commentEmail, comment.getEmail(), "email не совпадают, Актуальное: " + comment.getEmail());
        });

        step("Проверка поля body на null и на то чтобы не был пустым и соответствовал ожидаемому результату", () -> {
            Assertions.assertEquals(commentBody, comment.getBody(), "body не совпадают, Актуальное: " + comment.getBody());
        });

        ApiAssert.assertThat(gorestApp.getCommentController().getResponse())
                .isCorrectStatusCode(StatusCodes.HTTP_CREATED);
    }
}
