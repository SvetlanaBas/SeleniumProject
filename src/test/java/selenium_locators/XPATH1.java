package selenium_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPATH1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://the-internet.herokuapp.com/");

        WebElement abTestsing = driver.findElement(By.linkText("A/B Testing"));
        abTestsing.click();

        //absolute XPATH - single slash and start fom begginning to end (HTML...child)
        WebElement header = driver.findElement(By.xpath("/html/body/div[2]/div/div/h3"));
        System.out.println(header.getText());

        WebElement paragrath = driver.findElement(By.xpath("/html/body/div[2]/div/div/p"));
        System.out.println(paragrath.getText());





        WebElement paragraph1=driver.findElement(By.xpath("//h3"));
        System.out.println(paragraph1.getText());

        WebElement paragraph2=driver.findElement(By.xpath("//h3[.='A/B Test Control']"));
        System.out.println(paragraph2.getText());

        WebElement paragraph3=driver.findElement(By.xpath("//h3[contains(text(),'Control')]"));
        System.out.println(paragraph3.getText());

        WebElement paragraph4=driver.findElement(By.xpath("//a[@target='_blank']"));
        System.out.println(paragraph4.getText());
    }
}
