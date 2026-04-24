package selenium_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XpathPractice2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
        Thread.sleep(3000);

        WebElement makeAppointmentButton = driver.findElement(By.xpath("//a[@id='btn-make-appointment']"));
        makeAppointmentButton.click();

        WebElement userName = driver.findElement(By.xpath("//input[@id='txt-username']"));
        userName.sendKeys("John Doe");
        Thread.sleep(3000);

        WebElement password = driver.findElement(By.xpath("//input[@id='txt-password']"));
        password.sendKeys("ThisIsNotAPassword");
        Thread.sleep(3000);

        WebElement loginButton = driver.findElement(By.xpath("//button[@id='btn-login']"));
        loginButton.click();

        Thread.sleep(7000);

        WebElement facility = driver.findElement(By.xpath("//select[@id='combo_facility']"));
        facility.sendKeys("Seoul");
        Thread.sleep(3000);

        WebElement applyBox = driver.findElement(By.xpath("//input[@id='chk_hospotal_readmission']"));
        if (!applyBox.isSelected() && applyBox.isEnabled() && applyBox.isDisplayed()) {
            applyBox.click();
        }

        WebElement healthcareProgram = driver.findElement(By.xpath("//input[@id='radio_program_medicaid']"));
        if (!healthcareProgram.isSelected() && healthcareProgram.isEnabled() && healthcareProgram.isDisplayed()) {
            healthcareProgram.click();
        }
        WebElement visitDate = driver.findElement(By.xpath("//input[@id='txt_visit_date']"));
        visitDate.sendKeys("04/25/2025");
        Thread.sleep(3000);

        WebElement commentBox = driver.findElement(By.xpath("//textarea[@id='txt_comment']"));
        commentBox.sendKeys("I love Selenium");
        Thread.sleep(3000);

        WebElement bookAppointmentButton = driver.findElement(By.xpath("//button[@id='btn-book-appointment']"));
        bookAppointmentButton.click();
        Thread.sleep(3000);

        WebElement appointmentConfirmation = driver.findElement(By.xpath("//h2[contains(text(),'Appointment')]"));
        String actualConfirmation = appointmentConfirmation.getText();
        String expectedConfirmation = "Appointment Confirmation";


        System.out.println(actualConfirmation.equals(expectedConfirmation) ? "Appointment confirmed" : "Appointment is failed");

        WebElement facilityInfo = driver.findElement(By.xpath("//p[@id='facility']"));
        System.out.println(facilityInfo.getText());

        WebElement applyForHospitalInfo = driver.findElement(By.xpath("//p[@id='hospital_readmission']"));
        System.out.println(applyForHospitalInfo.getText());

        WebElement healthcareProgramInfo = driver.findElement(By.xpath("//p[@id='program']"));
        System.out.println(healthcareProgramInfo.getText());

        WebElement visitDateInfo = driver.findElement(By.xpath("//p[@id='visit_date']"));
        System.out.println(visitDateInfo.getText());

        WebElement commentInfo = driver.findElement(By.xpath("//p[@id='comment']"));
        System.out.println(commentInfo.getText());

        WebElement goHomeButton = driver.findElement(By.xpath("//a[@class='btn btn-default']"));
        goHomeButton.click();

        String currentURL = driver.getCurrentUrl();
        String expectedURL = "https://katalon-demo-cura.herokuapp.com/";
        System.out.println(currentURL.equals(expectedURL) ? "URL Passed" : "URL failed");

        driver.quit();
    }
}
