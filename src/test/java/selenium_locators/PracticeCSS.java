package selenium_locators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeCSS {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/text-box");

        Faker faker = new Faker();

        WebElement fullName = driver.findElement(By.cssSelector("input#userName"));
        fullName.sendKeys(faker.name().fullName());
        Thread.sleep(2000);

        WebElement email = driver.findElement(By.cssSelector("input#userEmail"));
        email.sendKeys(faker.internet().emailAddress());
        Thread.sleep(2000);

        WebElement currentAddress = driver.findElement(By.cssSelector("textarea#currentAddress"));
        currentAddress.sendKeys(faker.address().fullAddress());
        Thread.sleep(2000);

        WebElement permanentAddress = driver.findElement(By.cssSelector("textarea#permanentAddress"));
        permanentAddress.sendKeys(faker.address().fullAddress());
        Thread.sleep(2000);

        WebElement submitButton = driver.findElement(By.cssSelector("button#submit"));
        submitButton.click();

        driver.quit();

    }
}
