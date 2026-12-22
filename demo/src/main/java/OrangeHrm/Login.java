package OrangeHrm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import OrangeHrm.Base.BasePage;
public class Login extends BasePage {
    By username =By.name("username");
    By password = By.name("password");
    By loginButton = By.xpath("//button[text()=' Login ']");
    public Login(WebDriver driver) {
        super(driver);
    }
    public void verifyLogin() {
        enterText(username, "Admin");
        enterText(password, "admin123");
        click(loginButton);
    }
}
