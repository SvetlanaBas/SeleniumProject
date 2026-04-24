package selenium_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LocatorIntro2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("file:///C:/Users/basan/Downloads/codeWiseWebsite.html");

        //LOCATOR TAGNAME:
        WebElement javaVersion = driver.findElement(By.tagName("u"));
        System.out.println(javaVersion.getText());

        //LOCATOR LINKTEXT:   it must have a tag with text
        WebElement javaLink = driver.findElement(By.linkText("Java"));
        javaLink.click();

        WebElement javaHeader = driver.findElement(By.tagName("h1"));
        System.out.println(javaHeader.getText());
        Thread.sleep(2000);

        driver.navigate().back();

        WebElement cucumberLink = driver.findElement(By.linkText("Cucumber"));
        cucumberLink.click();

        WebElement cucumberHeader = driver.findElement(By.tagName("h1"));
        System.out.println(cucumberHeader.getText());
        Thread.sleep(2000);

        driver.navigate().back();


        /// LOCATOR PARTIAL -LINKTEXT
        WebElement restApiLink = driver.findElement(By.partialLinkText("Rest"));
        restApiLink.click();

    }
}
