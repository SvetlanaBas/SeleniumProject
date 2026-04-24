package testNGConcept;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SauceLab {

    @Test
    public void validateHappyPathLogin() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");


        WebElement userName = driver.findElement(By.cssSelector("input[id='user-name']"));
        userName.sendKeys("standard_user");

        WebElement password = driver.findElement(By.cssSelector("input[id='password']"));
        password.sendKeys("secret_sauce");

        WebElement loginButton = driver.findElement(By.cssSelector("input[id='login-button']"));
        loginButton.click();

        String actualTitle = driver.getTitle();
        String expectedTitle = "Swag Labs";
        Assert.assertEquals(actualTitle, expectedTitle);

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals(actualURL, expectedURL);

        driver.quit();
    }

    @Test
    public void validateLoginErrorMessage() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");

        WebElement userName = driver.findElement(By.cssSelector("input[id='user-name']"));
        userName.sendKeys("standard_user");

        WebElement password = driver.findElement(By.cssSelector("input[id='password']"));
        password.sendKeys("djfhkjsdfhkj");

        WebElement loginButton = driver.findElement(By.cssSelector("input[id='login-button']"));
        loginButton.click();

        WebElement errorMessage = driver.findElement(By.xpath("//h3[@data-test= 'error']"));
        String actualMessage = errorMessage.getText();
        String expectedMessage = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(actualMessage, expectedMessage);
    }


    @Test
    public void validateProductInformation() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.cssSelector("#user-name"));
        username.sendKeys("standard_user");
        WebElement password = driver.findElement(By.cssSelector("#password"));
        password.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.cssSelector("#login-button"));
        loginButton.click();

        List<WebElement> allProducts = driver.findElements(By.cssSelector(".inventory_item_name"));
        Assert.assertEquals(allProducts.size(), 6);
        for (WebElement product : allProducts) {
            if (product.getText().equals("Sauce Labs Bolt T-Shirt")) {
                product.click();
                break;
            }
        }
        WebElement header = driver.findElement(By.cssSelector(".inventory_details_name"));
        //I took the left side of the class value (because of the space
        String actualHeader = header.getText();
        String expectedHeader = "Sauce Labs Bolt T-Shirt";
        Assert.assertEquals(actualHeader, expectedHeader);
        WebElement desc = driver.findElement(By.xpath("//div[@data-test='inventory-item-desc']"));
        String actualDesc = desc.getText();
        String expectedDesc = "heather gray";
        Assert.assertTrue(actualDesc.contains(expectedDesc));
        WebElement price = driver.findElement(By.xpath("//div[@data-test='inventory-item-price']"));
        String actualPrice = price.getText();
        String expectedPrice = "$15.99";
        Assert.assertEquals(actualPrice, expectedPrice);
        WebElement addToCartButton = driver.findElement(By.cssSelector("#add-to-cart"));
        Assert.assertTrue(addToCartButton.isDisplayed());

        /*
1-Navigate to website https://www.saucedemo.com/
2-Login Successfully with username and password
3-Store all the elements and validate there are 6 items on the website (list.size method might help)
4-Loop through all items and once this element name is "Sauce Labs Bolt T-Shirt" then click and break
5-Validate the header "Sauce Labs Bolt T-Shirt"
6-Validate the description contains(heather gray)
7-Validate the price "$15.99"
8-Validate the Add to card is displayed and enabled on the page.
9-Quit
*/
    }

    @Test
    public void validateOrderFunctionality() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.cssSelector("#user-name"));
        username.sendKeys("standard_user");
        WebElement password = driver.findElement(By.cssSelector("#password"));
        password.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.cssSelector("#login-button"));
        loginButton.click();
        List<WebElement> allProducts = driver.findElements(By.cssSelector(".inventory_item_name"));
        Assert.assertEquals(allProducts.size(), 6);

        for (WebElement product : allProducts) {
            if (product.getText().equals("Sauce Labs Bolt T-Shirt")) {
                product.click();
                break;
            }
        }
        Thread.sleep(5000);

        WebElement addToCartButton = driver.findElement(By.cssSelector("#add-to-cart"));
        Assert.assertTrue(addToCartButton.isDisplayed());
        addToCartButton.click();
        WebElement cartNumber = driver.findElement(By.cssSelector(".shopping_cart_badge"));
        String actualNumber = cartNumber.getText();
        String expectedNumber = "1";
        Assert.assertEquals(actualNumber, expectedNumber);
        WebElement cartButton = driver.findElement(By.cssSelector(".shopping_cart_link"));
        cartButton.click();
        WebElement header = driver.findElement(By.cssSelector(".inventory_item_name"));
        String actualHeader = header.getText();
        String expectedHeader = "Sauce Labs Bolt T-Shirt";
        Assert.assertEquals(actualHeader, expectedHeader);
        WebElement checkOut = driver.findElement(By.cssSelector("#checkout"));
        checkOut.click();
        Faker faker = new Faker();
        WebElement firstName = driver.findElement(By.cssSelector("#first-name"));
        firstName.sendKeys(faker.name().firstName());
        WebElement lastName = driver.findElement(By.name("lastName"));
        lastName.sendKeys(faker.name().lastName());
        WebElement zipCode = driver.findElement(By.id("postal-code"));
        zipCode.sendKeys(faker.address().zipCode());
        WebElement continueButton = driver.findElement(By.xpath("//input[@type='submit']"));
        continueButton.click();
        WebElement price = driver.findElement(By.cssSelector(".summary_total_label"));
        String actualTotalPrice = price.getText();
        String expectedTotalPrice = "$17.27";
        Assert.assertTrue(actualTotalPrice.contains(expectedTotalPrice));
        WebElement finishButton = driver.findElement(By.xpath("//button[.='Finish']"));
        finishButton.click();
        WebElement headerMessage = driver.findElement(By.tagName("h2"));

        String actualMessage = headerMessage.getText();
        String expectedMessage = "Thank you for your order!";
        Assert.assertEquals(actualMessage, expectedMessage);
        /*
        1-Click Add to Cart Button
        2-Validate the cart shows 1
        3-Click Cart Symbol
        4-Validate the name of product "Sauce Labs Bolt T-Shirt"
        5-Click checkout and fill the boxes
        6-Validate total price "$17.27" and click Finish Button
        7-Validate the message "Thank you for your order!"
         */
    }
}
