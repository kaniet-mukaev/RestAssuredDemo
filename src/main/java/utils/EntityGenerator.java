package utils;

import com.github.javafaker.Faker;
import entities.Comment;
import entities.Post;
import entities.User;

public class EntityGenerator {

    private static final Faker faker = new Faker();

    public static User generateUser() {
        return User.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .gender(faker.options().option("male", "female"))
                .status(faker.options().option("active", "inactive"))
                .build();
    }

    public static Post generatePost() {
        return Post.builder()
                .title(faker.book().title())
                .body(faker.book().author())
                .build();
    }

    public static Comment generateComment() {
        return Comment.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .body(faker.book().author())
                .build();
    }
}
