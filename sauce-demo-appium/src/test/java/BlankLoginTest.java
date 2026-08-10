import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.BlankLoginPage;

@Listeners(AppiumListeners.class)
public class BlankLoginTest extends BaseTest {
    @Test(dataProvider = "getData")
    public void blanklogin(HashMap<String, String> input) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        BlankLoginPage invalidLoginPage = new BlankLoginPage(driver, wait);
        invalidLoginPage.invalidlogin();
        String usernameError = invalidLoginPage.usernameErrorVerification(input.get("wrongusername"));
        String passwordError = invalidLoginPage.passwordErrorVerification(input.get("wrongpassword"));
        Assert.assertEquals(usernameError, "Username is required");
        Assert.assertEquals(passwordError, "Enter Password");
    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getjsonData(
                "C:\\Users\\Hari\\Downloads\\NewAppiumProject\\sauce-demo-appium\\src\\test\\java\\data\\data.json");
        return new Object[][] { { data.get(0) } };

    }

}
