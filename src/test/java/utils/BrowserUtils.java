package utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.Locale;

public class BrowserUtils {

    public static void selectBy(WebElement location, String attributeValue, String method){

        Select select = new Select(location);

        method = method.toLowerCase();
        switch (method) {

            case "text":
                select.selectByVisibleText(attributeValue);
                break;
            case "value":
                select.selectByValue(attributeValue);
                break;


            case "index":
                select.selectByIndex(Integer.parseInt(attributeValue));
                break;

            default:
                Assert.fail("The methodName that you provide is not one of the text, value, index "); // It makes your execution fail no matter what
        }
    }
}
