package tests;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

import java.util.List;

@Epic("Login Module")
@Feature("Login Feature")
@Listeners({io.qameta.allure.testng.AllureTestNg.class})
public class LoginTest {
    WebDriver driver;
    Wait<WebDriver> wait;
    LoginPage loginPage;
    DashboardPage dashboardPage;

    private String validUserName = "Admin";
    private String validPassword = "admin123";
    private String invalidUserName = "InvalidUser";
    private String invalidCredsError = "Invalid credentials";
    private String requiredFieldMessage = "Required";

    @BeforeMethod
    public void setup() {

        String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        driver.get(url);

    }

    @Test(priority = 1)
    @Severity(SeverityLevel.CRITICAL)
    @Story("Valid user can log in successfully")
    @Description("Test to verify user login using correct username and password")
    public void testValidLogin() {
        loginPage.enterUserName(validUserName);
        loginPage.enterPassword(validPassword);
        loginPage.clickLogin();

        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be visible after login");
    }



//@Test(priority = 2)
//public void testInvalidUserName() {
//    loginPage.enterUserName("InvalidUser");
//    loginPage.enterPassword("admin123");
//    loginPage.clickLogin();
//
//    String actualError = loginPage.getInvalidCredsMessage();
//    Assert.assertEquals(actualError,
//            "Invalid credentials",
//            "Invalid username message mismatch.");
//}
//
//    @Test(priority = 3)
//    public void verifyLoginWithEmptyUserName() {
//        loginPage.enterUserName("");
//        loginPage.enterPassword(validPassword);
//        loginPage.clickLogin();
//
//        Assert.assertEquals(loginPage.getRequiredMessage(), requiredFieldMessage);
//    }
//
//    @Test(priority = 4)
//    public void verifyLoginWithEmptyPassword() {
//        WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
//        userNameField.clear();
//        userNameField.sendKeys("Admin");
//
//        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
//        passwordField.clear();
//        passwordField.sendKeys("");
//
//        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.tagName("button")));
//        loginButton.click();
//
//        String expectedError = "Required";
//        String actualError = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//span[text()='Required']"))).getText();
//
//        Assert.assertEquals(actualError, expectedError);
//
//    }
//
//    @Test(priority = 5)
//    public void verifyLoginWithInvalidPassword() {
//        WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
//        userNameField.clear();
//        userNameField.sendKeys("Admin");
//
//        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
//        passwordField.clear();
//        passwordField.sendKeys("wrongPass");
//
//        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.tagName("button")));
//        loginButton.click();
//
//        String expectedError = "Invalid credentials";
//        String actualError = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//p[text()='Invalid credentials']"))).getText();
//
//        Assert.assertEquals(actualError, expectedError);
//
//        driver.navigate().refresh();
//    }
//
//    @Test(priority = 6)
//    public void verifyLoginWithEmptyUsernameAndPassword() {
//        WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
//        userNameField.clear();
//        userNameField.sendKeys("");
//
//        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
//        passwordField.clear();
//        passwordField.sendKeys("");
//
//        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.tagName("button")));
//        loginButton.click();
//
//        List<WebElement> errorMessages = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//                By.xpath("//span[text()='Required']")));
//        Assert.assertEquals(errorMessages.size(), 2, "Expected 2 'Required' messages for username and password.");
//    }
//
//    @Test(priority = 7)
//    public void verifyLoginIsCaseSensitive() {
//        WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
//        userNameField.clear();
//        userNameField.sendKeys("admin"); // lowercase instead of Admin
//
//        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
//        passwordField.clear();
//        passwordField.sendKeys("admin123");
//
//        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.tagName("button")));
//        loginButton.click();
//
//        String expectedError = "Invalid credentials";
//        String actualError = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//p[text()='Invalid credentials']"))).getText();
//
//        Assert.assertEquals(actualError, expectedError);
//    }
//
//    @Test(priority = 8)
//    public void verifyLoginIsCaseSensitive2() {
//        WebElement userNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
//        userNameField.clear();
//        userNameField.sendKeys("admin"); // lowercase instead of Admin
//        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
//        passwordField.clear();
//        passwordField.sendKeys("admin123");
//
//        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.tagName("button")));
//        loginButton.click();
//
//        String expectedError = "Invalid credentials";
//        String actualError = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//p[text()='Invalid credentials']"))).getText();
//
//        Assert.assertEquals(actualError, expectedError);
//    }

    @AfterMethod
    public void tearDown(){
        driver.close();
    }
}
