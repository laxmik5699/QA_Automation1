package PageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {

    WebDriver driver;

    By accountInformation = By.xpath("//b[contains(text(),'Enter Account Information')]");

    By titleMrs = By.id("id_gender1");
    By password = By.id("password");

    By day = By.id("days");
    By month = By.id("months");
    By year = By.id("years");

    By newsletter = By.id("newsletter");
    By offers = By.id("optin");

    By firstName = By.id("first_name");
    By lastName = By.id("last_name");
    By company = By.id("company");
    By address = By.id("address1");
    By address2 = By.id("address2");

//    driver.findElement(zipcode).sendKeys("800001");
    By country = By.id("country");
    By state = By.id("state");
    By city = By.id("city");
    By zipcode = By.id("zipcode");
    By mobileNumber = By.id("mobile_number");

    By createAccount = By.xpath("//button[@data-qa='create-account']");
    By accountCreated = By.xpath("//b[contains(text(),'Account Created!')]");
    By continueButton = By.xpath("//a[@data-qa='continue-button']");
    By accountDeleted = By.xpath("//b[contains(text(),'Account Deleted!')]");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }
    public boolean isAccountInformationVisible() {
        return driver.
                findElement(accountInformation).isDisplayed();
    }
    public void fillAccountDetails() {

        driver.findElement(titleMrs).click();

        driver.findElement(password).sendKeys("aarcin@1234");

        new Select(driver.findElement(day)).selectByValue("10");
        new Select(driver.findElement(month)).selectByValue("10");
        new Select(driver.findElement(year)).selectByValue("2000");

        driver.findElement(newsletter).click();
        driver.findElement(offers).click();

        driver.findElement(firstName).sendKeys("Aarcin");
        driver.findElement(lastName).sendKeys("User");
        driver.findElement(company).sendKeys("Test Company");
        driver.findElement(address).sendKeys("Test Address1");
        driver.findElement(address2).sendKeys("Test Address2");

        new Select(driver.findElement(country)).selectByVisibleText("India");

        driver.findElement(state).sendKeys("Bihar");
        driver.findElement(city).sendKeys("Patna");
        driver.findElement(zipcode).sendKeys("800001");
        driver.findElement(mobileNumber).sendKeys("9876543210");
    }

    public void clickCreateAccount() {
        driver.findElement(createAccount).click();
    }
    public boolean isAccountCreated() {
        return driver.findElement(accountCreated).isDisplayed();
    }
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
    public boolean isAccountDeleted() {
        return driver.findElement(accountDeleted).isDisplayed();
    }

    public static class HomePage {
        WebDriver driver;

        // Locators
        By signupLogin = By.xpath("//a[contains(text(),'Signup / Login')]");
        By loggedInUser = By.xpath("//a[contains(text(),'Logged in as')]");
        By deleteAccount = By.xpath("//a[contains(text(),'Delete Account')]");
        By testCasesButton = By.xpath("//a[contains(text(),'Test Cases')]");
        By homePage = By.xpath("//h2[normalize-space()='Category']");
        By productsButton = By.xpath("//a[@href='/products']");
    //
    //
    //    // Verify Home Page
        public boolean isHomePageVisible() {
            return driver.findElement(homePage).isDisplayed();
        }

        //Constructor
        public HomePage(WebDriver driver) {
            this.driver = driver;
        }


        // Click SignUp
        public void clickSignupLogin() {
            driver.findElement(signupLogin).click();
        }

        // Click LoggedIn
        public boolean isLoggedIn() {
            return driver.findElement(loggedInUser).isDisplayed();
        }

        // Click Delete Account
        public void deleteAccount() {
            driver.findElement(deleteAccount).click();
        }

        // Click Test Cases
        public void clickTestCases() {
            driver.findElement(testCasesButton).click();
        }

        // Click Products
        public void clickProducts() {
            driver.findElement(productsButton).click();
        }
    }

    public static class TestCasesPage7 {

            WebDriver driver;
            WebDriverWait wait;

            // Test Cases page heading
            By testCasesHeading = By.xpath("//b[contains(text(),'Test Cases')]");

            public TestCasesPage7(WebDriver driver) {
                this.driver = driver;

                this.wait = new WebDriverWait(
                        driver, Duration.ofSeconds(10)
                );
            }
            // Verify Test Cases page
            public boolean isTestCasesPageDisplayed() {
                return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(testCasesHeading)
                ).isDisplayed();
            }
        }
}
