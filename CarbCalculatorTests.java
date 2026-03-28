import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.*;
import org.openqa.selenium.support.ui.Select;
import static org.junit.jupiter.api.Assertions.*;

public class CarbCalculatorTests {

    // The WebDriver is Selenium's remote control for the browser
    private WebDriver driver;
    private final String URL = "https://www.calculator.net/carbohydrate-calculator.html";

    @BeforeEach
    public void setUp() {
        // Selenium opens a new Chrome window
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Selenium navigates to the URL
        driver.get(URL);
    }

    @AfterEach
    public void tearDown() {
        // Selenium closes the browser after the JUnit test finishes
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testStandardUSCalculation_TC03() {
        // Click the US Units section to ensure calculations are done in US metrics.
        WebElement usTab = driver.findElement(By.xpath("//a[text()='US Units']"));
        usTab.click();

        // Locate the input fields
        WebElement ageInput = driver.findElement(By.xpath("//input[@id='cage']"));
        WebElement maleToggle = driver.findElement(By.id("csex1"));
        WebElement heightFeetInput = driver.findElement(By.id("cheightfeet"));
        WebElement heightInchesInput = driver.findElement(By.id("cheightinch"));
        WebElement weightInput = driver.findElement(By.id("cpound"));
        Select activityDropdown = new Select(driver.findElement(By.id("cactivity")));
        WebElement calculateButton = driver.findElement(By.xpath("//input[@value='Calculate']"));

        // Check the male button
        if (!maleToggle.isSelected()){
            maleToggle.click();
        }

        // Clear the values there by default and add the new data
        ageInput.clear();
        ageInput.sendKeys("25");

        heightFeetInput.clear();
        heightFeetInput.sendKeys("5");

        heightInchesInput.clear();
        heightInchesInput.sendKeys("10");

        weightInput.clear();
        weightInput.sendKeys("160");

        activityDropdown.selectByValue("1.375");

        // Submit the form
        calculateButton.click();

        // Use JUnit to verify that Result is showing. We can test more if we had the actual values before teh tester.
        WebElement resultHeader = driver.findElement(By.xpath("//h2[contains(text(), 'Result')]"));
        assertTrue(resultHeader.isDisplayed(), "The calculation should complete and show the result page.");
    }

    @Test
    public void testMaximumValidAge_TC06() {
        // Click the US Units section to ensure calculations are done in US metrics.
        WebElement usTab = driver.findElement(By.xpath("//a[text()='US Units']"));
        usTab.click();

        // Locate the input fields
        WebElement ageInput = driver.findElement(By.xpath("//input[@id='cage']"));
        WebElement maleToggle = driver.findElement(By.id("csex1"));
        WebElement heightFeetInput = driver.findElement(By.id("cheightfeet"));
        WebElement heightInchesInput = driver.findElement(By.id("cheightinch"));
        WebElement weightInput = driver.findElement(By.id("cpound"));
        Select activityDropdown = new Select(driver.findElement(By.id("cactivity")));
        WebElement calculateButton = driver.findElement(By.xpath("//input[@value='Calculate']"));

        // Check the male button
        if (!maleToggle.isSelected()){
            maleToggle.click();
        }

        // Clear the default values and input the upper boundary age (80)
        ageInput.clear();
        ageInput.sendKeys("80");

        heightFeetInput.clear();
        heightFeetInput.sendKeys("5");

        heightInchesInput.clear();
        heightInchesInput.sendKeys("10");

        weightInput.clear();
        weightInput.sendKeys("160");

        activityDropdown.selectByValue("1.375");

        // Submit the form
        calculateButton.click();

        // Verify that the calculation succeeds at the maximum boundary
        WebElement resultHeader = driver.findElement(By.xpath("//h2[contains(text(), 'Result')]"));
        assertTrue(resultHeader.isDisplayed(), "The calculation should succeed for the maximum valid age of 80.");
    }

    @Test
    public void testAgeBelowMinimum_TC07() {
        // Click the US Units section to ensure calculations are done in US metrics.
        WebElement usTab = driver.findElement(By.xpath("//a[text()='US Units']"));
        usTab.click();

        // Locate the input fields
        WebElement ageInput = driver.findElement(By.xpath("//input[@id='cage']"));
        WebElement maleToggle = driver.findElement(By.id("csex1"));
        WebElement heightFeetInput = driver.findElement(By.id("cheightfeet"));
        WebElement heightInchesInput = driver.findElement(By.id("cheightinch"));
        WebElement weightInput = driver.findElement(By.id("cpound"));
        Select activityDropdown = new Select(driver.findElement(By.id("cactivity")));
        WebElement calculateButton = driver.findElement(By.xpath("//input[@value='Calculate']"));

        // Check the male button
        if (!maleToggle.isSelected()){
            maleToggle.click();
        }

        // Clear the values there by default and add the new data with the invalid age
        ageInput.clear();
        ageInput.sendKeys("17");

        heightFeetInput.clear();
        heightFeetInput.sendKeys("5");

        heightInchesInput.clear();
        heightInchesInput.sendKeys("10");

        weightInput.clear();
        weightInput.sendKeys("160");

        activityDropdown.selectByValue("1.375");

        // Submit the form
        calculateButton.click();

        // Use JUnit to verify that the expected error message is showing.
        WebElement errorMessage = driver.findElement(By.xpath("//font[@color='red']"));
        assertTrue(errorMessage.isDisplayed(), "An error message should be visible.");
        assertTrue(errorMessage.getText().contains("between 18 and 80"),
                "The error should specify the age boundary limits.");
    }
}