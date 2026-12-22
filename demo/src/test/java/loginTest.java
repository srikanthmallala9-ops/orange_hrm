import org.testng.annotations.Test;
import OrangeHrm.Login;
import OrangeHrm.Base.BaseTest;
import OrangeHrm.Licenses.DeleteLicensePage;
import OrangeHrm.Licenses.EditLicensepage;
// import OrangeHrm.Licenses.LicensePage;
import OrangeHrm.Licenses.DashBoardPage;

public class loginTest extends BaseTest {
      private Login login;
      private DashBoardPage dashBoardPage;

      // private LicensePage licensePage;
      private void verifyLoginpage() {
            login = new Login(getDriver());
            login.verifyLogin();
            dashBoardPage = new DashBoardPage(getDriver());
      }

      private void openLicense() {
            verifyLoginpage();
            dashBoardPage.licenses();
      }

       @Test
       public void userLogin() {
             openLicense();
            DeleteLicensePage deleteLicense = new DeleteLicensePage(getDriver());
            deleteLicense.clickDeleteLicense("Microsoft Certified Systems Engineer (MCSE)");
            deleteLicense.confirmDelete();
       }

      @Test
      public void editLogin() {
            openLicense();
            EditLicensepage editLicense = new EditLicensepage(getDriver());
            editLicense.clickEditLicense("Cisco Certified Network Professional (CCNP)");
            editLicense.updateLicenseName("AWS Certified");
            editLicense.clickSave();
      }

}