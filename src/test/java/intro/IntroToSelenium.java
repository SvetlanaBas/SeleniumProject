package intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IntroToSelenium {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();  // make my window maximize


       /* driver.get("https://www.amazon.com/");


        // actual comes from website
        String actualTitle = driver.getTitle();// to make sure we ae on the correct page
        System.out.println(actualTitle);

        String expectedTitle = "Amazon.com. Spend less. Smile more."; //it comes from you(story)

        if(actualTitle.equals(expectedTitle)) {
            System.out.println("Title is passed");
        }else{
            System.out.println("Title is failed");
        }

        */

        driver.get("https://www.facebook.com/");

        String actualTitle = driver.getTitle();
        System.out.println(actualTitle);

        String expectedTitle = "Facebook - log in or sign up";

        if(actualTitle.equals(expectedTitle)) {
            System.out.println("Title is passed");
        }else{
            System.out.println("Title is failed");
        }


        String actualFacebookURL = driver.getCurrentUrl(); //to make sure you are on the correct page
        String expectedFacebookURL = "https://www.facebook.com/";

        System.out.println(actualFacebookURL.equals(expectedFacebookURL) ? "URL Passed" : "URL Failed");

        driver.close(); //it closes the browser
    }
}
