package selenium_locators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;


public class XpathPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://formy-project.herokuapp.com/form");

        Faker faker = new Faker();

        WebElement firstName = driver.findElement(By.xpath("//input[@id='first-name']"));
        firstName.sendKeys(faker.name().firstName());
        Thread.sleep(2000);

        WebElement lastName = driver.findElement(By.xpath("//input[@id='last-name']"));
        lastName.sendKeys(faker.name().lastName());
        Thread.sleep(2000);

        WebElement jobTitle = driver.findElement(By.xpath("//input[@id='job-title']"));
        jobTitle.sendKeys(faker.job().title());
        Thread.sleep(2000);

        WebElement educationLevel = driver.findElement(By.xpath("//input[@id='radio-button-2']"));
        educationLevel.click();
        Thread.sleep(2000);

        WebElement sex = driver.findElement(By.xpath("//input[@id='checkbox-2']"));
        if (sex.isDisplayed() && sex.isEnabled() && !sex.isSelected()) {
            sex.click();
        }
        Thread.sleep(2000);

        WebElement experience = driver.findElement(By.xpath("//select[@id='select-menu']"));
        experience.sendKeys("5-9");
        Thread.sleep(2000);

        WebElement date = driver.findElement(By.xpath("//input[@id='datepicker']"));
        date.sendKeys("09/23/2003");
        Thread.sleep(2000);

        WebElement submitButton = driver.findElement(By.xpath("//a[@class='btn btn-lg btn-primary']"));
        submitButton.click();
        Thread.sleep(2000);

        WebElement completeHeader = driver.findElement(By.xpath("//h1[contains(text(),'Thanks for')]"));
        System.out.println(completeHeader.getText());
        Thread.sleep(2000);

        WebElement submitedText = driver.findElement(By.xpath("//div[contains(text(),'The form was')]"));
        System.out.println(submitedText.getText());
        Thread.sleep(2000);


//Validation:
        WebElement header = driver.findElement(By.xpath("//div[contains(text(),'The form was')]"));
        String actualHeader = header.getText();
        String expectedHeader = "The form was successfully submitted!";
 //       System.out.println(actualHeader.equals(expectedHeader) ? "Header is passed" : "Header is failed");
        Assert.assertEquals(actualHeader,expectedHeader);
        Thread.sleep(2000);

        driver.quit();
    }
}
