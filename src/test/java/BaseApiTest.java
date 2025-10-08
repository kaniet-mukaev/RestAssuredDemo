import application.GorestApp;
import config.ConfigurationManager;
import extensions.AllureRestAssuredExtension;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({AllureRestAssuredExtension.class})
public class BaseApiTest {

    protected static GorestApp gorestApp;

    @BeforeAll
    public static void setApp() {
        gorestApp = new GorestApp(ConfigurationManager.getAppConfig().baseUrl());
    }
}
