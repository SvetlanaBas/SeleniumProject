package selenium_locators;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XpathMethods {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://magento.softwaretestingboard.com/");

        WebElement searchBar = driver.findElement(By.xpath("//input[contains(@id, 'sear')]"));
        searchBar.sendKeys("pants" + Keys.ENTER);

        WebElement pantsSize = driver.findElement(By.xpath("//a[contains(text(), 'Caesar Warm-Up Pant ')]/../..//div[text()='32']"));
        pantsSize.click();

        WebElement pantsColor = driver.findElement(By.xpath("//a[contains(text(), 'Caesar Warm-Up Pant ')]/../../..//div[@aria-label='Black']"));
        pantsColor.click();

        WebElement addtoCartButton = driver.findElement(By.xpath("//a[contains(text(), 'Caesar Warm-Up Pant ')]/../../..//button[@title='Add to Cart']"));
        addtoCartButton.click();
        Thread.sleep(2000);

        Thread.sleep(2000);
        WebElement goToCart = driver.findElement(By.xpath("//a[contains(text(), 'shopping cart')]"));
        goToCart.click();


        Faker faker = new Faker();
        WebElement proceedToCheckout = driver.findElement(By.xpath("//ul[starts-with(@class, 'checkout methods items')]/descendant::button[@class='action primary checkout']"));
        proceedToCheckout.click();
        Thread.sleep(2000);

        WebElement email = driver.findElement(By.xpath("//input[@id='customer-email' and @class='input-text' and contains(@data-bind, ' textInput: email,')]"));
        email.sendKeys(faker.internet().emailAddress());
        Thread.sleep(1000);

        WebElement firstName = driver.findElement(By.xpath("//input[@name='lastname']/preceding::input[@name='firstname']"));
        firstName.sendKeys(faker.name().firstName());
        Thread.sleep(1000);

        WebElement lastName = driver.findElement(By.xpath("//input[@name='firstname']/following::input[@name='lastname']"));
        lastName.sendKeys(faker.name().lastName());
        Thread.sleep(1000);

        WebElement company = driver.findElement(By.xpath("//input[@name='lastname']/following::input[@name='company']"));
        company.sendKeys(faker.company().name());
        Thread.sleep(1000);

        WebElement streetAddress = driver.findElement(By.xpath("//input[@name='lastname']/following::input[contains(@name, 't[0]')]"));
        streetAddress.sendKeys(faker.address().streetAddress());
        WebElement street2 = driver.findElement(By.xpath("//input[contains(@name, 't[0]')]/following::input[contains(@name, 't[1]')]"));
        street2.sendKeys(faker.address().streetAddressNumber());
        WebElement street3 = driver.findElement(By.xpath("//input[contains(@name, 't[0]')]/following::input[contains(@name, 't[2]')]"));
        street3.sendKeys(faker.address().secondaryAddress());
        Thread.sleep(1000);

        WebElement city = driver.findElement(By.xpath("//input[contains(@name, 't[0]')]/following::input[contains(@name, 'cit') and @type='text']"));
        city.sendKeys(faker.address().cityName());
        Thread.sleep(1000);

        WebElement state = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/descendant::select[@class='select' and @name='region_id']"));
        state.click();
        WebElement chooseState = driver.findElement(By.xpath("//select[@class='select' and @name='region_id']/child::option[.='New York']"));
        chooseState.click();
        Thread.sleep(1000);

        WebElement zip = driver.findElement(By.xpath("//div[contains(@name, 'shippingAddress.post')]/descendant::input[@name='postcode']"));
        zip.sendKeys(faker.address().zipCode());
        Thread.sleep(1000);

        WebElement country = driver.findElement(By.xpath("//div[@name='shippingAddress.country_id']/descendant::select[@name='country_id']"));
        country.click();
        WebElement chooseCountry = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/descendant::option[.='United States']"));
        chooseCountry.click();
        Thread.sleep(1000);

        WebElement telephone = driver.findElement(By.xpath("//input[@name='postcode']/following::input[@name='telephone']"));
        telephone.sendKeys("1234567788");
        Thread.sleep(1000);

        WebElement shippingMethod = driver.findElement(By.xpath("//td[@class='col col-method']/child::input[@class='radio' and @value='flatrate_flatrate']"));
        if (shippingMethod.isEnabled() && shippingMethod.isDisplayed() && !shippingMethod.isSelected()) {
            shippingMethod.click();
        }
        Thread.sleep(1000);
        WebElement next = driver.findElement(By.xpath("//button[@type='submit']/child::span[.='Next']"));
        next.click();
        Thread.sleep(2000);
        WebElement placeOrder = driver.findElement(By.xpath("//div[@class='actions-toolbar']/descendant::button[@class='action primary checkout']"));
        placeOrder.click();
        Thread.sleep(3000);
        WebElement thankYou = driver.findElement(By.xpath("//div[contains(@class, 'page-title-wra')]//span[@class='base']"));
        String actualHeader = thankYou.getText();
        String expectedHeader = "Thank you for your purchase!";
        if (actualHeader.equals(expectedHeader)) {
            System.out.println("Header verification passed!");
        } else {
            System.out.println("Header verification failed!");
        }
        driver.quit();
    }
}
