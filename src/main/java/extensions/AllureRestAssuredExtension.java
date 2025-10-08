package extensions;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

/**
 * Extension для интеграции RestAssured + Allure.
 * Автоматически добавляет фильтр, который логирует все запросы и ответы в Allure.
 */
public class AllureRestAssuredExtension implements BeforeAllCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        // Подключаем глобальный фильтр один раз
        RestAssured.filters(new AllureRestAssured());
    }
}
