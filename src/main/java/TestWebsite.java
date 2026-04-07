import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestWebsite {

    WebDriver driver;
    @BeforeMethod
    public void setup() {
// Selenium 4 automatically manages the driver executable
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://petstore.octoperf.com/actions/Catalog.action");
    }
    @Test
    public void testTitleAndLogo() {
// Verify we are on the right page
        boolean isLogoPresent = driver.findElement(By.xpath("//div[@id='LogoContent']")).isDisplayed();
        Assert.assertTrue(isLogoPresent, "The PetStore logo should be visible.");
    }

    @Test
    public void testSearchFunctionality() {
        WebElement searchBox = driver.findElement(By.name("keyword"));
        WebElement searchButton = driver.findElement(By.name("searchProducts"));
        searchBox.sendKeys("Golden Retriever");
        searchButton.click();
// Verify the result contains the dog we looked for
        WebElement resultText = driver.findElement(By.xpath("//td[contains(text(),'Golden Retriever')]"));
        Assert.assertNotNull(resultText, "Search results should contain 'Golden Retriever'.");
    }
}
