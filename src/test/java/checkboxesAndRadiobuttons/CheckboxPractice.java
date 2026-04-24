package checkboxesAndRadiobuttons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class CheckboxPractice {

    @Test
    public void selectCheckboxPractice() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/checkbox");

        WebElement arrow = driver.findElement(By.cssSelector("button[title='Toggle']"));
        arrow.click();

        WebElement desktopCheckbox = driver.findElement(By.xpath("//input[@id='tree-node-desktop']/.."));
        desktopCheckbox.click();

        WebElement documentsCheckbox = driver.findElement(By.xpath("//input[@id='tree-node-documents']/.."));
        documentsCheckbox.click();

        List<WebElement> results = driver.findElements(By.xpath("//div[@id='result']/span"));

        ArrayList<String> textResults = new ArrayList<>();

        for(WebElement element : results){
            textResults.add(element.getText());
        }

        Assert.assertTrue(textResults.contains("desktop"));
        Assert.assertTrue(textResults.contains("documents"));




        WebElement yes = driver.findElement(By.xpath("//label[@for='yesRadio']"));
        yes.click();
        Thread.sleep(1000);
        WebElement yesRadio = driver.findElement(By.id("yesRadio"));
        Assert.assertTrue(yesRadio.isSelected());
    }
}
