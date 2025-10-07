package asserts;

import entities.BaseEntity;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;

@Slf4j
public class EntityAssert {
    protected BaseEntity entity;

    public EntityAssert(BaseEntity entity) {
        this.entity = entity;
    }

    public void isEquals(BaseEntity expectedEntity) {
        Assertions.assertThat(entity)
                .usingRecursiveComparison()
                .ignoringActualNullFields()
                .ignoringExpectedNullFields()
                .isEqualTo(expectedEntity);
        log.info("Actual entity is equal to expected, \nActual : {}, \nExpected : {}", entity, expectedEntity);
    }
}
