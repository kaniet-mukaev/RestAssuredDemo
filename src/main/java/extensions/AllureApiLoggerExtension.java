package extensions;

import io.qameta.allure.Allure;
import io.restassured.response.Response;
import org.junit.jupiter.api.extension.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import request.ApiRequest;

import java.util.Optional;

/**
 * Extension, который автоматически прикладывает логи запроса/ответа в Allure.
 */
public class AllureApiLoggerExtension implements BeforeTestExecutionCallback, AfterTestExecutionCallback {

    private static final Logger log = LoggerFactory.getLogger(AllureApiLoggerExtension.class);

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        log.info("➡️ Starting test: {}", context.getDisplayName());
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        log.info("⬅️ Finished test: {}", context.getDisplayName());

        // Попытка достать из тестового инстанса gorestApp или apiRequest
        Object testInstance = context.getRequiredTestInstance();

        try {
            // Ищем поле типа ApiRequest или содержащие его
            var fields = testInstance.getClass().getDeclaredFields();
            for (var field : fields) {
                field.setAccessible(true);
                Object value = field.get(testInstance);

                if (value instanceof ApiRequest apiRequest) {
                    Response response = apiRequest.getResponse();
                    if (response != null) {
                        attachResponse(response);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Failed to attach response to Allure", e);
        }
    }

    private void attachResponse(Response response) {
        String responseBody = Optional.ofNullable(response.getBody())
                .map(b -> b.asPrettyString())
                .orElse("<empty>");
        int statusCode = response.getStatusCode();
        Allure.addAttachment("Response (" + statusCode + ")", responseBody);
        log.info("Attached response with status {}", statusCode);
    }
}
