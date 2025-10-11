package pages;


import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private Wait<WebDriver> wait;

    //----------- Locators -------------
    private By userNameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.tagName("button");
    private By invalidCredsMessage = By.xpath("//p[text()='Invalid credentials']");
    private By requiredMessage = By.xpath("//span[text()='Required']");

    //--------------Constructor ---------------
    public LoginPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //--------------- Actions ------------------
    @Step("Enter user name")
    public void enterUserName(String name) {
        WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(userNameField));
        userName.clear();
        userName.sendKeys(name);
    }

    @Step("Enter password")
    public void enterPassword(String userPassword) {
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        password.clear();
        password.sendKeys(userPassword);
    }

    @Step("Click login button")
    public void clickLogin() {
        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        login.click();
    }

    @Step("Get invalid credentials message")
    public String getInvalidCredsMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(invalidCredsMessage)).getText();
    }

    @Step("Get required field message")
    public String getRequiredMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(requiredMessage)).getText();
    }

//    public void login(String name,String userPassword){
//        WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(userNameField));
//        userName.clear();
//        userName.sendKeys(name);
//
//        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
//        password.clear();
//        password.sendKeys(userPassword);
//
//        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
//        login.click();
//    }

}
