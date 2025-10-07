import application.GorestApp;
import config.ConfigurationManager;
import org.junit.jupiter.api.BeforeAll;

public class BaseApiTest {

    protected static GorestApp gorestApp;

    @BeforeAll
    public static void setApp() {
        gorestApp = new GorestApp(ConfigurationManager.getAppConfig().baseUrl());
    }
}
