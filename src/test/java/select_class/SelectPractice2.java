package select_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BrowserUtils;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;


public class SelectPractice2 {
    @Test
    public void validateOrderTravelTicket() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/newtours/reservation.php");

        WebElement oneWay = driver.findElement(By.xpath("//input[@value='oneway']"));
        oneWay.click();

        WebElement passengerBox = driver.findElement(By.xpath("//select[@name='passCount']"));
        Select select = new Select(passengerBox);
        select.selectByVisibleText("4");
        Thread.sleep(1000);

        WebElement departingFrom = driver.findElement(By.xpath("//select[@name='fromPort']"));
        Select selectCity = new Select(departingFrom);
        Assert.assertEquals(selectCity.getFirstSelectedOption().getText(),"Acapulco");
        selectCity.selectByValue("Paris");
        Thread.sleep(1000);

        WebElement dateMonth = driver.findElement(By.xpath("//select[@name='fromMonth']"));
        Select selectMonth = new Select(dateMonth);
        selectMonth.selectByValue("8");
        Thread.sleep(1000);

        WebElement dateDay = driver.findElement(By.xpath("//select[@name='fromDay']"));
        Select selectDay = new Select(dateDay);
        selectDay.selectByVisibleText("15");
        Thread.sleep(1000);

        WebElement arrivingCity = driver.findElement(By.xpath("//select[@name='toPort']"));
        Select selectArriving = new Select(arrivingCity);
        selectArriving.selectByVisibleText("San Francisco");
        Thread.sleep(1000);

        WebElement returningMonth = driver.findElement(By.xpath("//select[@name='toMonth']"));
        Select selectReturningMonth = new Select(returningMonth);
        selectReturningMonth.selectByVisibleText("December ");
        Thread.sleep(1000);

        WebElement returningDay = driver.findElement(By.xpath("//select[@name='toDay']"));
        Select selectReturningDay = new Select(returningDay);
        selectReturningDay.selectByValue("15");
        Thread.sleep(1000);

        WebElement firstClass = driver.findElement(By.xpath("//input[@value='First']"));
        firstClass.click();

        WebElement airline = driver.findElement(By.xpath("//select[@name='airline']"));
        Select selectAirline = new Select(airline);
        List<WebElement> allAirlines = selectAirline.getOptions();
        List <String> expectedAirlines = Arrays.asList("No Preference","Blue Skies Airlines","Unified Airlines","Pangea Airlines");

        for (int i = 0; i < allAirlines.size(); i++) {
            Assert.assertEquals(allAirlines.get(i).getText(), expectedAirlines.get(i));
        }

        for (WebElement airlines : allAirlines) {
            System.out.println(airlines.getText());
        }

        selectAirline.selectByVisibleText("Unified Airlines");

        WebElement continueButton = driver.findElement(By.xpath("//input[@name='findFlights']"));
        continueButton.click();

        WebElement header = driver.findElement(By.xpath("//font[@size='4']"));
        Assert.assertEquals(header.getText(),"After flight finder - No Seats Available");

        driver.quit();
    }

    @Test
    public void validateOrderTravelTicketWithUtils() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/newtours/reservation.php");

        WebElement oneWay = driver.findElement(By.xpath("//input[@value='oneway']"));
        oneWay.click();

        WebElement passengerBox = driver.findElement(By.xpath("//select[@name='passCount']"));

        // Select select = new Select(passengerBox);
        //passenger.selectByValue("4");

        BrowserUtils.selectBy(passengerBox,"4", "value");

        Thread.sleep(1000);

        WebElement departingFrom = driver.findElement(By.xpath("//select[@name='fromPort']"));
        Select selectCity = new Select(departingFrom);
        Assert.assertEquals(selectCity.getFirstSelectedOption().getText(),"Acapulco");
        selectCity.selectByValue("Paris");
        Thread.sleep(1000);

        WebElement dateMonth = driver.findElement(By.xpath("//select[@name='fromMonth']"));
        //Select selectMonth = new Select(dateMonth);
        //selectMonth.selectByValue("8");
        BrowserUtils.selectBy(dateMonth,"8", "value");
        Thread.sleep(1000);

        WebElement dateDay = driver.findElement(By.xpath("//select[@name='fromDay']"));
        //Select selectDay = new Select(dateDay);
        //selectDay.selectByVisibleText("15");
        BrowserUtils.selectBy(dateDay,"15", "text");
        Thread.sleep(1000);

        WebElement arrivingCity = driver.findElement(By.xpath("//select[@name='toPort']"));
        //Select selectArriving = new Select(arrivingCity);
       // selectArriving.selectByVisibleText("San Francisco");

        BrowserUtils.selectBy(arrivingCity,"San Francisco", "text");

        Thread.sleep(1000);

        WebElement returningMonth = driver.findElement(By.xpath("//select[@name='toMonth']"));
        //Select selectReturningMonth = new Select(returningMonth);
        //selectReturningMonth.selectByVisibleText("December ");
        BrowserUtils.selectBy(returningMonth,"December", "text");

        Thread.sleep(1000);

        WebElement returningDay = driver.findElement(By.xpath("//select[@name='toDay']"));
        //Select selectReturningDay = new Select(returningDay);
        //selectReturningDay.selectByValue("15");
        BrowserUtils.selectBy(returningDay,"15", "value");
        Thread.sleep(1000);

        WebElement firstClass = driver.findElement(By.xpath("//input[@value='First']"));
        firstClass.click();

        WebElement airline = driver.findElement(By.xpath("//select[@name='airline']"));
        Select selectAirline = new Select(airline);
        List<WebElement> allAirlines = selectAirline.getOptions();
        List <String> expectedAirlines = Arrays.asList("No Preference","Blue Skies Airlines","Unified Airlines","Pangea Airlines");

        for (int i = 0; i < allAirlines.size(); i++) {
            Assert.assertEquals(allAirlines.get(i).getText(), expectedAirlines.get(i));
        }

        for (WebElement airlines : allAirlines) {
            System.out.println(airlines.getText());
        }

        selectAirline.selectByVisibleText("Unified Airlines");

        WebElement continueButton = driver.findElement(By.xpath("//input[@name='findFlights']"));
        continueButton.click();

        WebElement header = driver.findElement(By.xpath("//font[@size='4']"));
        Assert.assertEquals(header.getText(),"After flight finder - No Seats Available");

        driver.quit();
    }

}
