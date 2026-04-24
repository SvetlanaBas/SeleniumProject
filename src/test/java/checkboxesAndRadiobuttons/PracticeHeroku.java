package checkboxesAndRadiobuttons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class PracticeHeroku {

    @Test
    public void selectCheckbox(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");

        WebElement checked = driver.findElement(By.xpath("//form[@id='checkboxes']/input[@checked]"));
        Assert.assertTrue(checked.isSelected());
        WebElement notchecked = driver.findElement(By.xpath("//input[@type='checkbox' and @checked]/preceding::input"));
        notchecked.click();
        WebElement verifySecond = driver.findElement(By.xpath("//form[@id='checkboxes']/br/following::input"));
        Assert.assertTrue(verifySecond.isSelected());

    }

    @Test
    public void practiceOrangeHRM() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(1000);
        WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
        Thread.sleep(1000);
        username.sendKeys("Admin");
        WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
        Thread.sleep(1000);
        password.sendKeys("admin123");
        WebElement login = driver.findElement(By.xpath("//button[.=' Login ']"));
        login.click();
        Thread.sleep(1000);
        WebElement recruitment = driver.findElement(By.xpath("//span[.='Recruitment']"));
        recruitment.click();
        Thread.sleep(3000);
        WebElement checkhoose = driver.findElement(By.xpath("//div[@class='oxd-table-body']/div[1]//label"));
        checkhoose.click();


   //     List<WebElement> checkboxes = driver.findElements(By.xpath("//div[@class='oxd-table-body']/div//label"));
   //     for (WebElement checkbox : checkboxes) {
    //        checkbox.click();
    //        Thread.sleep(500);


    }
}
