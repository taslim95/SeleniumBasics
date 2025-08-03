package seleniumPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleAmazonDropDown {
	public static void main(String[] args) {
        // Optional: Set ChromeDriver path if not already set in system PATH
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        WebDriver driver = new ChromeDriver(); // Launch Chrome browser
        driver.manage().window().maximize(); // Maximize browser window
        driver.get("https://www.amazon.in/"); // Navigate to Amazon India
        driver.manage().deleteAllCookies();

       // driver.findElement(By.cssSelector("[alt=\"Continue shopping\"]")).click();

        // Locate the dropdown element
        WebElement element = driver.findElement(By.id("searchDropdownBox"));

        // Create Select object
        Select select = new Select(element);

        // Example: Select "Books" from dropdown
        select.selectByVisibleText("Books");

        // Print all available options in the dropdown
        List<WebElement> options = select.getOptions();
        System.out.println("Total options: " + options.size());
        for (WebElement option : options) {
            System.out.println(option.getText());
        }
        // Close the browser
        driver.quit();
}
}