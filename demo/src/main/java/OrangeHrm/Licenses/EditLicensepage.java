package OrangeHrm.Licenses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import OrangeHrm.OrangeHRMBase;

public class EditLicensepage extends OrangeHRMBase {

    public EditLicensepage(WebDriver driver) {
        super(driver);
    }

    // Save Button
    private final By saveButton = By.xpath("//button[@type='submit']");

    // Edit Button Locator
    public void clickEditLicense(String licenseName) {
        click(getEditButton(licenseName));
    }

    // Update License Name
    public void updateLicenseName(String name) {

        By nameTextbox = By.xpath(
                "//label[normalize-space()='Name']/following::input[1]");

        enterText(nameTextbox, name);
    }

    // Save
    public void clickSave() {
        click(saveButton);
    }
}