package select_class;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BrowserUtils;

import java.time.Duration;
import java.util.List;

public class selectPracticeFinal {

    @Test
    public void validateFilterSearchFunctionality() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.cars.com/shopping/");

       WebElement acceptCookies = driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
       acceptCookies.click();

       WebElement newUsed = driver.findElement(By.cssSelector("#make-model-search-stocktype"));
       BrowserUtils.selectBy(newUsed, "New & certified", "text");

       WebElement makes = driver.findElement(By.cssSelector("#makes"));
       BrowserUtils.selectBy(makes, "lexus", "value");

       WebElement model = driver.findElement(By.cssSelector("#model"));
       BrowserUtils.selectBy(model, "lexus-rx_350", "value");

       WebElement priceBox = driver.findElement(By.cssSelector("#make-model-max-price"));

        Select price = new Select(priceBox);
        String actualDefaultPrice = price.getFirstSelectedOption().getText();
        String expectedDefaultPrice = "No max price";
        Assert.assertEquals(actualDefaultPrice, expectedDefaultPrice);

        WebElement distance =driver.findElement(By.cssSelector("#make-model-maximum-distance"));
        BrowserUtils.selectBy(distance,"3", "index");

        WebElement zipCode = driver.findElement(By.cssSelector("#make-model-zip"));
        zipCode.clear();
        Thread.sleep(6000);
        zipCode.sendKeys("60018", Keys.ENTER);

        WebElement header = driver.findElement(By.tagName("h1"));
        String actualHeader = header.getText();
        String expectedHeader = "New and certified used Lexus RX 360 for sale";
        Assert.assertTrue(actualHeader.contains(expectedHeader));

        List<WebElement> allTitles= driver.findElements(By.xpath("//h2[@class='title']"));
        for(WebElement title:allTitles){

        }



       // WebElement newAndCertified = driver.findElement(By.id("make-model-search-stocktype"));
        //BrowserUtils.selectBy(newAndCertified,"cpo", "value");



    }
}
