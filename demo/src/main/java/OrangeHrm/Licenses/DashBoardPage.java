package OrangeHrm.Licenses;
import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.support.ui.ExpectedConditions;
import OrangeHrm.OrangeHRMBase;
public class DashBoardPage extends OrangeHRMBase {
    public DashBoardPage(WebDriver driver){
        super(driver);
    }
    public static void main(String[] args) {
    }
public void licenses() {
        // Click Admin menu
        clickSubmenu("Admin");
        // Wait for Admin page
        // wait.until(ExpectedConditions.urlContains("/admin/viewSystemUsers"));
        // Click Qualifications and Licenses
        topMenuDropdown("Qualifications", "Licenses");
    }
}