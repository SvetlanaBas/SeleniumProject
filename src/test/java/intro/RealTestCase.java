package intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RealTestCase {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.godaddy.com/");

        String actualTitle = driver.getTitle();
        System.out.println(actualTitle);

        String expectedTitle = "Domain Names, Websites, Hosting & Online Marketing Tools - GoDaddy";

        if(actualTitle.equals(expectedTitle)) {
            System.out.println("Title is passed");
        }else{
            System.out.println("Title is failed");
        }


        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.godaddy.com/";

        System.out.println(actualURL.equals(expectedURL) ? "URL is Passed" : "URL is Failed");

        Thread.sleep(2000);  // it will pause your system for 2 second

        driver.close();

    }
}


