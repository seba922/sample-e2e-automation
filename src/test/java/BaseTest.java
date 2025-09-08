import com.microsoft.playwright.*;
import org.example.configuration.Configuration;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeAll
    void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setTimeout(30000));
    }

    @AfterAll
    void closeBrowser() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @BeforeEach
    void createContextAndPage(TestInfo testInfo) {
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1280, 800));
        page = context.newPage();
        page.setDefaultTimeout(20000);

        page.navigate(Configuration.getConfiguration().getUrl());
    }

    @AfterEach
    void closeContext() {
        if (context != null) context.close();
    }
}
