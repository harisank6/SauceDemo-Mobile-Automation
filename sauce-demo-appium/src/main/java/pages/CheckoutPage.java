package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CheckoutPage {
    AndroidDriver driver;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productIV")
    private WebElement product;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement cartBtn;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productName;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement cartIV;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement cartProductName;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement username;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement password;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginBtn")
    private WebElement loginBtn;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/completeTV")
    private WebElement checkoutComleteText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/shoopingBt")
    private WebElement continueShopping;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement cartBadgeText;
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/itemsTV")
    private WebElement totalItemsText;

    public void addProductToCart() {
        product.click();
        cartBtn.click();
    }

    public String getProductName() {
        return productName.getText();

    }

    public void cartButtonClick() {
        cartIV.click();
    }

    public String getCartProductName() {
        return cartProductName.getText();

    }

    public int getCartBadeNumber() {
        int cartBadgeNumber = Integer.parseInt(cartBadgeText.getText());
        return cartBadgeNumber;
    }

    public int getTotalItems() {
        String[] text = totalItemsText.getText().split(" ");
        int totalItemsNumber = Integer.parseInt(text[0]);
        return totalItemsNumber;
    }

    public void proceedToCheck() {
        cartBtn.click();
    }

    public void login(String userName, String passWord) {
        username.sendKeys(userName);
        password.sendKeys(passWord);
        loginBtn.click();

    }

    public void completeCheckout(String address1, String address2, String city,
            String state,
            String zipcode, String country, String cardnumber, String expdate, String securitycode, String fullname) {
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/fullNameET")).sendKeys(fullname);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/address1ET"))
                .sendKeys(address1);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/address2ET"))
                .sendKeys(address2);

        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cityET")).sendKeys(city);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/stateET")).sendKeys(state);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/zipET")).sendKeys(zipcode);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/countryET")).sendKeys(country);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/nameET")).sendKeys(fullname);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cardNumberET")).sendKeys(cardnumber);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/expirationDateET")).sendKeys(expdate);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/securityCodeET")).sendKeys(securitycode);
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
    }

    public String getCheckoutCompleteText() {
        return checkoutComleteText.getText();

    }

    public void clickContinueShopping() {
        continueShopping.click();
    }

}
