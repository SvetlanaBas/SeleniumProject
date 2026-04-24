package selenium_locators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PracticeXpathAxes {
        public static void main(String[] args) throws InterruptedException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            Faker faker = new Faker();
            driver.navigate().to("https://demoqa.com/automation-practice-form");

            WebElement firstName = driver.findElement(By.xpath("//label[contains(@id, 'userName-')]/following::input[contains(@id, 'firstName')]"));
            firstName.sendKeys(faker.name().firstName());

            WebElement lastName = driver.findElement(By.xpath("//div[contains(@id, 'userEmail-wrapper')]/preceding::input[contains(@id, 'lastNa')]"));
            lastName.sendKeys(faker.name().lastName());

            WebElement email = driver.findElement(By.xpath("//div[contains(@id, 'userEmail-wrapper')]/descendant::input[contains(@pattern, '^([a-zA-Z0-9_') and @id='userEmail']"));
            email.sendKeys(faker.internet().emailAddress());

            WebElement gender = driver.findElement(By.xpath("//div[starts-with(@class, 'mt-2') and contains(@id, 'genterW')]/descendant::label[.='Male']"));
            if (gender.isDisplayed() && gender.isEnabled() && !gender.isSelected()) {
                gender.click();
            }

            WebElement phoneNumber = driver.findElement(By.xpath("//div[@id='dateOfBirth-wrapper']/preceding::input[contains(@id, 'userNum')]"));
            phoneNumber.sendKeys("9173334455");
            Thread.sleep(2000);

            WebElement dateOfBirth = driver.findElement(By.xpath("//div[@class='react-datepicker__input-container']/child::input[contains(@id, 'dateOfBirthInput')]"));
            dateOfBirth.click();
            Thread.sleep(2000);
            WebElement chooseMonthBirth = driver.findElement(By.xpath("//option[.='January']/following-sibling::option[.='October']"));
            chooseMonthBirth.click();
            WebElement chooseYearBirth = driver.findElement(By.xpath("//option[.='2100']/preceding-sibling::option[.='2091']"));
            chooseYearBirth.click();
            WebElement chooseDayBirth = driver.findElement(By.xpath("//div[.='25']/preceding-sibling::div[.='21']"));
            chooseDayBirth.click();
            Thread.sleep(2000);

            WebElement subjects = driver.findElement(By.xpath("//div[contains(@class, 'css-2b097c-contain')]/descendant::input[contains(@id, 'subjectsIn')]"));
            subjects.click();
            subjects.sendKeys("English");
            Thread.sleep(1000);
            // manually clicking at "English" in UI when it comes up. OR found these options:
            subjects.sendKeys(Keys.ARROW_DOWN);
            subjects.sendKeys(Keys.ENTER);

            WebElement hobby = driver.findElement(By.xpath("//div[contains(@id, 'hobbiesW')]/descendant::label[contains(@for, '-1')]"));
            Thread.sleep(2000);
            if (hobby.isEnabled() && hobby.isDisplayed() && !hobby.isSelected()) {
                hobby.click();
            }

            WebElement address = driver.findElement(By.xpath("//div[contains(@id, 'currentAddress-wr')]/descendant::textarea"));
            address.sendKeys(faker.address().fullAddress());

            WebElement selectState = driver.findElement(By.xpath("//div[@id='stateCity-wrapper']/descendant::div[contains(text(), 'Select S')]"));
            selectState.click();
            Thread.sleep(2000);
            WebElement stateOption = driver.findElement(By.xpath("//div[contains(@id, 'stateCity')]/descendant::div[.='NCR']"));
            stateOption.click();

            WebElement selectCity = driver.findElement(By.xpath("//div[contains(@id, 'stateCity')]/descendant::div[.='Select City' and @class=' css-1wa3eu0-placeholder']"));
            selectCity.click();
            Thread.sleep(2000);
            WebElement cityOption = driver.findElement(By.xpath("//div[@id='city']/descendant::div[.='Delhi']"));
            cityOption.click();
            Thread.sleep(2000);

            WebElement submit = driver.findElement(By.xpath("//div[@class='practice-form-wrapper']/descendant::button[contains(@id, 'submit')]"));
            submit.click();
            Thread.sleep(3000);
            driver.quit();
        }
    }
