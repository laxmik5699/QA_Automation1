package TestCase;

import PageTest.AccountPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TestCase7Test {

    WebDriver driver;

    AccountPage.HomePage homePage;
    AccountPage.TestCasesPage7 testCasesPage;

    // Step 1 and 2: Launch browser and open website
    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://automationexercise.com");

        // Initialize Page Objects
        homePage = new AccountPage.HomePage(driver);
        testCasesPage = new AccountPage.TestCasesPage7(driver);
    }

    @Test
    public void verifyTestCasesPage() {

        // Step 3: Verify Home Page
        Assert.assertTrue(
                driver.getTitle().contains("Automation Exercise"),
                "Home page is not displayed"
        );

        // Step 4: Click Test Cases button
        homePage.clickTestCases();

        // Step 5: Verify Test Cases page
        Assert.assertTrue(
                testCasesPage.isTestCasesPageDisplayed(),
                "Test Cases page is not displayed"
        );
    }

    // Close browser after test
    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}