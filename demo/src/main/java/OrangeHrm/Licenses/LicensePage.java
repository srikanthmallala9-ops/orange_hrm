package OrangeHrm.Licenses;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import OrangeHrm.OrangeHRMBase;
public class LicensePage extends OrangeHRMBase {
    public LicensePage(WebDriver driver) {
        super(driver);
    }
    // Locators
    private final By adminMenu = By.xpath("//span[text()='Admin']");
    private final By qualifications = By.xpath("//span[text()='Qualifications']");
    private final By licenses = By.xpath("//a[text()='Licenses']");
    private final By pageHeading = By.xpath("//h6[text()='Licenses']");
    // Methods
    public void clickAdmin() {
        click(adminMenu);
    }
    public void clickQualifications() {
        click(qualifications);
    }
    public void clickLicenses() {
        click(licenses);
    }
    public boolean verifyLicenseHeading() {
        return isDisplayed(pageHeading);
    }
}