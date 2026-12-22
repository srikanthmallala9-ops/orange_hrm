package OrangeHrm.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    public WebDriver driver;
    public WebDriverWait wait;


    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
    }
    // click method 
public void click(By locator) {
    WebElement element = wait.until(
        ExpectedConditions.elementToBeClickable(locator)
    );
    element.click();
}

    // SendKeys Method
    // public void sendKeys(By locator, String value) {
    //     driver.findElement(locator).sendKeys(value);
    // }

    //get element
    public WebElement getElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    //enter text
    public void enterText(By locator, String value) {
        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(value);
    }
    // Get Text Method
    public String getText(By locator) {
        return driver.findElement(locator).getText();
    }

    // Get Title Method
    public String getTitle() {
        return driver.getTitle();
    }

    // Get URL Method
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    // Click Left Menu
public void clickLeftMenu(By locator) {
    driver.findElement(locator).click();
}
//boolean values
public boolean isDisplayed(By locator) {
    return driver.findElement(locator).isDisplayed();
}

// Dropdown Select Method
public void selectDropdown(By locator, String value) {

    Select dropdown = new Select(driver.findElement(locator));

    dropdown.selectByVisibleText(value);

}

// Custom Dropdown Click Method
public void clickDropdown(By locator) {
    driver.findElement(locator).click();
}
}
