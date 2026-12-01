package pages.OrangeHrm;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import core.ExtentListener;
import core.UIBasePage;

public class OrangeHrmBase extends UIBasePage {

    String dropDownString = "//label[text()='@@']/parent::div/following-sibling::div//div[contains(@class, 'oxd-select-text')]";
    String sidePanalpath = "//span[text()='@@']";
    String topManu = "//nav[@class='oxd-topbar-body-nav']//span[contains(text(),'@@')]";
    String employeeNameOption = "//span[text()='@@']/parent::div";
    String pageButton = "//button[contains(.,'@@')]";
    String txtLocator = "//label[contains(.,'@@')]/parent::div/following-sibling::div//input";
    String rowUserNameCell = "//div[@role='cell']/div[contains(.,'@@')]";


    // constructors
    public OrangeHrmBase(){}

    public OrangeHrmBase(WebDriver driver) {
        super(driver);
    }

    // methods
    public void clickOnPageButton(String title) {
        WebElement button = getElement(By.xpath(pageButton.replace("@@", title)));
        clickElement(button);
    }

    public void clickOnLeftMenuByTitle(String tagname) {
        String sidepanalloc = sidePanalpath.replace("@@", tagname);
        clickElement(By.xpath(sidepanalloc));
        ExtentListener.LOG("Clicked on left menu: " + tagname);
    }

    public void enterData(String controlLable, String content) {
        By locator = By.xpath(txtLocator.replace("@@", controlLable));
        enterDataIntoTextbox(locator, content);
        ExtentListener.LOG("Entered data into " + controlLable + " as " + content);
    }

    public By userElement(String userName){
        return By.xpath(rowUserNameCell.replace(("@@"), userName));
    }

    public WebElement getUserElement(String username){
        return getElement(userElement(username));
    }

    public void selectDropDownOption(String controlTitle, String option) {
        // 1. Locate and Click the Dropdown Trigger
        dropDownString = dropDownString.replace("@@", controlTitle);
        WebElement dropDownTrigger = getElement(By.xpath(dropDownString));
        clickElement(dropDownTrigger);

        // 2. Wait for the Dropdown Options to appear in the DOM
        // In OrangeHRM, the options appear in a div with class 'oxd-select-dropdown'
        // We search the WHOLE DRIVER, not just inside dropDownTrigger
        By optionsLocator = By.cssSelector(".oxd-select-dropdown .oxd-select-option");
        wait.until(ExpectedConditions.visibilityOfElementLocated(optionsLocator));

        // 3. Find and Click the desired option
        List<WebElement> ddlOptions = getElements(optionsLocator);

        boolean found = false;
        for (WebElement opt : ddlOptions) {
            String text = opt.getText();
            System.out.println("Found option: " + text);
            if (text.equalsIgnoreCase(option)) {
                clickElement(opt);
                found = true;
                break;
            }
        }

        if (!found) {
            throw new RuntimeException("Option '" + option + "' not found in dropdown '" + controlTitle + "'");
        }
    }

    public void topManuSelector(String navname, String navoption) {
        String navloc = topManu.replace("@@", navname);
        clickElement(By.xpath(navloc));

        String subOption = navloc+"/following-sibling::ul//a[text()='" + navoption+ "']";
        clickElement(By.xpath(subOption));
    }

    public <T> T topManuSelector(String navname, String navoption, Class<T> pageClass) {
        String navloc = topManu.replace("@@", navname);
        clickElement(By.xpath(navloc));

        String subOption = navloc + "/following-sibling::ul//a[text()='" + navoption + "']";
        ExtentListener.attachScreenshot(" click "+ navname + " and its "+ navoption);

        clickElement(By.xpath(subOption));

        return getInstance(pageClass);
    }

    /////////////////////////// SELECT EMPLOYEE NAME FROM LIST//////////////////////////
    public void selectEmployeeNameFromList(String name) {
        By locator = By.xpath( employeeNameOption.replace("@@", name));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        WebElement ele = getElement(locator);
        wait.until(ExpectedConditions.visibilityOf(ele));
        ele.click();
    }

    public void searchText(String feildName, String content) {
        enterData(feildName, content);
    }

    public void searchDropdown(String dropdownName, String dropdownOption) {
        selectDropDownOption(dropdownName, dropdownOption);
    }

    public void applyFilter(String searchBy, String content) {

        switch (searchBy) {
            case "Username": {
                searchText(searchBy, content);
                break;
            }
            case "Employee Name": {
                searchText(searchBy, content);
                break;
            }
            case "Status": {
                searchDropdown(searchBy, content);
                break;
            }
            case "User Role": {
                searchDropdown(searchBy, content);
            }
        }

    }
}
