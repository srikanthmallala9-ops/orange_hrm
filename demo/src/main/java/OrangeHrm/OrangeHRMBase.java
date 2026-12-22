package OrangeHrm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import OrangeHrm.Base.BasePage;
public class OrangeHRMBase extends BasePage {
    private final String headingpage = "//h6[normalize-space()='@@']";
    private final String pegesubmenu = "//span[normalize-space()='@@']";
    private final String pagesublist = "//span[normalize-space()='@@']";
    private final String pagebutton = "//button[normalize-space()='@@']";
    private final String pagelist = "//div[normalize-space()='@@']";
    private final String Dropdownlist = "//a[normalize-space()='@@']";
    private final String TopMenuLocator = "//span[normalize-space()='@@']";
    private final String InputPage = "//label[normalize-space()='@@']/ancestor::div[@class='oxd-form-row']//input";
    private final String SubMenuLocator = "//a[normalize-space()='@@']";
    private final String checkboxIconXpath = "(//i[contains(@class,'oxd-checkbox-input-icon')])[@@]";
    protected final String Deleteicon = "//div[contains(@class,'oxd-table-row')]"+ "[.//div[normalize-space()='@@']]"+ "//button[.//i[contains(@class,'bi-trash')]]";
    protected final String editButton = "//div[contains(@class,'oxd-table-row')]"+ "[.//div[normalize-space()='@@']]"+ "//button[.//i[contains(@class,'bi-pencil-fill')]]";
    public OrangeHRMBase(WebDriver driver) {
        super(driver);
    }
    // ---------------- LOCATORS ----------------
    public By getHeadingLocator(String title) {
        return By.xpath(headingpage.replace("@@", title));
    }
    public By getSubmenuLocator(String title) {
        return By.xpath(pegesubmenu.replace("@@", title));
    }
    public By getSublistLocator(String title) {
        return By.xpath(pagesublist.replace("@@", title));
    }
    public By getButtonLocator(String title) {
        return By.xpath(pagebutton.replace("@@", title));
    }
    public By getListLocator(String title) {
        return By.xpath(pagelist.replace("@@", title));
    }
    public By getdropDownlist(String title) {
        return By.xpath(Dropdownlist.replace("@@", title));
    }
    public By getInputLocator(String title) {
        return By.xpath(InputPage.replace("@@",title));
    }
    //EDIT Icon Locater
    public By getEditButton(String licenseName) {
        return By.xpath(editButton.replace("@@", licenseName));
    }
    public By getTopMenuLocator(String title) {
        return By.xpath(TopMenuLocator.replace("@@", title));
    }
    public By getSubMenuLocator(String submenu) {
        return By.xpath(SubMenuLocator.replace("@@", submenu));
    }
    // ---------------- ACTION METHODS ----------------
    public void isHeadingDisplay(String title) {
        isDisplayed(getHeadingLocator(title));
    }
    public void clickSubmenu(String title) {
        click(getSubmenuLocator(title));
    }
    public void clickSublist(String title) {
        click(getSublistLocator(title));
    }
    public void clickButton(String title) {
        click(getButtonLocator(title));
    }
    public void clickList(String title) {
        click(getListLocator(title));
    }
    public void clickDropdown(String title) {
        click(getdropDownlist(title));
    }
public void enterPageInput(String title,String value ){
    enterText(getInputLocator(title),value);
}

    // ---------------- TOP MENU DROPDOWN ----------------
    public void topMenuDropdown(String title, String submenu) {
        click(getTopMenuLocator(title));
        click(getSubMenuLocator(submenu));
    }
}
