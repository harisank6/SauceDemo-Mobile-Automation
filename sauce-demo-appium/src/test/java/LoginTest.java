import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.LoginPage;

@Listeners(AppiumListeners.class)
public class LoginTest extends BaseTest {
    @Test(dataProvider = "getData")
    public void login(HashMap<String, String> input) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        LoginPage login = new LoginPage(driver, wait);
        login.performLogin(input.get("username"), input.get("password"));

    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getjsonData(
                "C:\\Users\\Hari\\Downloads\\NewAppiumProject\\sauce-demo-appium\\src\\test\\java\\data\\data.json");
        return new Object[][] { { data.get(0) } };

    }

}
