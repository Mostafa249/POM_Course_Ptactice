package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;
    private Wait<WebDriver> wait;

    private By dashboardTitle = By.xpath("//h6[text()='Dashboard']");

   public DashboardPage(WebDriver driver){
       this.driver = driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   }
    public boolean isDashboardDisplayed(){
        WebElement dashBoardTitleText = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardTitle));
        return dashBoardTitleText.isDisplayed();
    }

}
