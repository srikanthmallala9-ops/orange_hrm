package OrangeHrm.Licenses;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import OrangeHrm.OrangeHRMBase;
public class DeleteLicensePage extends OrangeHRMBase {
    public DeleteLicensePage(WebDriver driver) {
        super(driver);
    }
    // Locators
    private final By confirmDelete = By.xpath("//button[normalize-space()='Yes, Delete']");
    // Delete Icon Locator
    public By getDeleteIconLocator(int title) {
        return By.xpath(Deleteicon.replace("@@", String.valueOf(title)));
    }
    // Action Methods
    public void clickDeleteLicense(String licenseName) {
        wait.until(ExpectedConditions.elementToBeClickable(
                getDeleteIconLocator(licenseName))).click();
    }
    public void confirmDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(
                confirmDelete)).click();
    }
    // Delete Icon Action
    public By getDeleteIconLocator(String licenseName) {
    return By.xpath(Deleteicon.replace("@@", licenseName));
}
}