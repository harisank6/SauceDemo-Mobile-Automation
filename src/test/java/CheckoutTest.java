import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckoutPage;

@Listeners(AppiumListeners.class)
public class CheckoutTest extends BaseTest {
    @Test(dataProvider = "getData")
    public void checkOut(HashMap<String, String> input) {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.addProductToCart();

        String ProductName = checkout.getProductName();
        checkout.cartButtonClick();
        String cartProductName = checkout.getCartProductName();
        Assert.assertEquals(ProductName, cartProductName);

        int cartBadge = checkout.getCartBadeNumber();
        int totalItems = checkout.getTotalItems();
        Assert.assertEquals(cartBadge, totalItems);
        checkout.proceedToCheck();

        checkout.login(input.get("username"), input.get("password"));

        checkout.completeCheckout(input.get("address1"),
                input.get("address2"), input.get("city"), input.get("state"), input.get("zipcode"),
                input.get("country"), input.get("cardnumber"), input.get("expdate"), input.get("securitycode"),
                input.get("fullname"));

        String CheckoutCompleteText = checkout.getCheckoutCompleteText();
        Assert.assertEquals(CheckoutCompleteText, "Checkout Complete");

        checkout.clickContinueShopping();

    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getjsonData(
                "C:\\Users\\Hari\\Downloads\\NewAppiumProject\\sauce-demo-appium\\src\\test\\java\\data\\data.json");
        return new Object[][] { { data.get(0) } };

    }

}
