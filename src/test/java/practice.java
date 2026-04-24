import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        /* String wiki = "https://ru.wikipedia.org/wiki/%D0%97%D0%B0%D0%B3%D0%BB%D0%B0%D0%B2%D0%BD%D0%B0%D1%8F_%D1%81%D1%82%D1%80%D0%B0%D0%BD%D0%B8%D1%86%D0%B0";
        driver.get(wiki);
        Thread.sleep(2000);

        driver.findElement(By.className("vector-search-box-input")).sendKeys("Ronaldo");
        Thread.sleep(2000);

        driver.findElement(By.id("searchButton")).click();
        Thread.sleep(2000);

         */

        
    }
}
