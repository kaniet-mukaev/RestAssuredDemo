package asserts;

import entities.BaseEntity;
import entities.User;

public class UserAssert extends EntityAssert{

    public UserAssert(BaseEntity entity) {
        super(entity);
    }

    public static UserAssert assertThat(User user) {
        return new UserAssert(user);
    }
}
