package selenium_locators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IntroToCSS {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.cssSelector("input[id='user-name']"));
        username.sendKeys("standard_user");

        WebElement password = driver.findElement(By.cssSelector("input[id='password']"));
        password.sendKeys("secret_sauce");

        WebElement loginButton = driver.findElement(By.cssSelector("input[id='login-button']"));
        loginButton.click();


        String url = driver.getCurrentUrl();

        if (url.contains("inventory")){
            System.out.println("PASS: user logged in successfully");
        }else{
            System.out.println("FAIL: user failed to login");
        }

        WebElement backpack = driver.findElement(By.cssSelector("button[id='add-to-cart-sauce-labs-backpack']"));
        backpack.click();
        Thread.sleep(2000);
        WebElement tshirt = driver.findElement(By.cssSelector("button[id='add-to-cart-sauce-labs-bolt-t-shirt']"));
        tshirt.click();
        Thread.sleep(2000);
        WebElement cart = driver.findElement(By.cssSelector("a[class='shopping_cart_link']"));
        cart.click();
        Thread.sleep(2000);
        WebElement checkout = driver.findElement(By.cssSelector("button[id='checkout']"));
        checkout.click();
        Thread.sleep(2000);

        Faker faker = new Faker();

        WebElement firstName = driver.findElement(By.cssSelector("input[id='first-name']"));
        firstName.sendKeys(faker.name().firstName());
        Thread.sleep(2000);

        WebElement lastName = driver.findElement(By.cssSelector("input[name='lastName']"));
        lastName.sendKeys(faker.name().lastName());
        Thread.sleep(2000);

        WebElement zipcode = driver.findElement(By.cssSelector("input[id='postal-code']"));
        zipcode.sendKeys(faker.address().zipCode());
        Thread.sleep(2000);

        driver.findElement(By.cssSelector("input[id='continue']")).click();
        driver.findElement(By.cssSelector("button[id=finish]")).click();

        WebElement confirmation = driver.findElement(By.cssSelector("h2[class=complete-header]"));

        if (confirmation.isDisplayed()){
            System.out.println("HOORAY");
        }else{
            System.out.println("BANANA");
        }

        Thread.sleep(2000);

        driver.quit();
    }
}
