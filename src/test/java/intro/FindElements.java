package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class FindElements {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("file:///C:/Users/basan/Downloads/codeWiseWebsite.html");

        List<WebElement> boxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for(WebElement box : boxes){
            if(box.isDisplayed() && box.isEnabled() && !box.isSelected()){
                box.click();
            }
        }

        driver.get("https://the-internet.herokuapp.com/");

        List<WebElement> listOfLinks = driver.findElements(By.xpath("//li//a"));

        for (WebElement link : listOfLinks) {
            System.out.println(link.getText());
        }
        System.out.println(listOfLinks.size());

        int counter = 0;
        for (WebElement link : listOfLinks) {

            if (link.getText().length() >= 12){
                System.out.println(link.getText());
                counter++;
            }
        }
        System.out.println(counter);
    }
}
