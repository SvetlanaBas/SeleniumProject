package selenium_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LocatorsIntro {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("file:///C:/Users/basan/Downloads/codeWiseWebsite.html");


        /// LOCATOR ID:
        WebElement header = driver.findElement(By.id("codewise1"));

        String actualHeader = header.getText();
        String expectedHeader = "CodeWise Academy";

        System.out.println(actualHeader.equals(expectedHeader) ? "Header is passed" : "Header is failed");



        WebElement paragraph = driver.findElement(By.id("details2"));
        System.out.println(paragraph.getText());


        /// LOCATOR NAME:

        WebElement firstName = driver.findElement( By.name("firstName"));
        firstName.sendKeys("Svetlana");

        WebElement lastName = driver.findElement( By.name("lastName"));
        lastName.sendKeys("Basanova");

        WebElement phone = driver.findElement( By.name("phone"));
        phone.sendKeys("206-349-2399");

        WebElement email = driver.findElement( By.name("userName"));
        email.sendKeys("svetlanabasanova@gmail.com");

        WebElement address = driver.findElement( By.name("address1"));
        address.sendKeys("Peacock drive ridge");

        WebElement city = driver.findElement( By.name("city"));
        city.sendKeys("Rancho Palos Verdes");

        WebElement state = driver.findElement( By.name("state"));
        state.sendKeys("California");

        WebElement postalCode = driver.findElement( By.name("postalCode"));
        postalCode.sendKeys("90275");


        ///LOCATOR CLASS:

        WebElement tool = driver.findElement(By.className("group_checkbox"));
        System.out.println(tool.getText());


        WebElement javaBox = driver.findElement(By.id("cond1"));


//        Assert.assertTrue(javaBox.isDisplayed());
  //      Assert.assertTrue(javaBox.isEnabled());
  //      Assert.assertFalse(javaBox.isSelected());



 //       Assert.assertTrue(javaBox.isDisplayed() && javaBox.isEnabled() && !javaBox.isSelected());

       if(javaBox.isDisplayed() && javaBox.isEnabled() && !javaBox.isSelected()){
           javaBox.click();
        }
        WebElement testNGBox = driver.findElement(By.id("cond3"));

        if(testNGBox.isDisplayed() && testNGBox.isEnabled() && !testNGBox.isSelected()){
            testNGBox.click();
        }

        WebElement cucumberBox = driver.findElement(By.id("cond4"));

        if(cucumberBox.isDisplayed() && cucumberBox.isEnabled() && !cucumberBox.isSelected()){
            cucumberBox.click();
        }
        Thread.sleep(3000);
        driver.quit();
    }
}
