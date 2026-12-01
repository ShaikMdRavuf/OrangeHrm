package pages.OrangeHrm.Admin.UserManagement.Users;


import org.openqa.selenium.WebDriver;

import pages.OrangeHrm.OrangeHrmBase;

public class AddNewUserPage extends OrangeHrmBase {
    // locators
    // String employeeNameOption = "//span[text()='@@']/parent::div";

    // constructors
    public AddNewUserPage(WebDriver driver) {
        super(driver);
    }

    // methods
    // public void selectEmployeeNameFromList(String name) {
    //     By locator = By.xpath( employeeNameOption.replace("@@", name));
    //     wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    //     WebElement ele = getElement(locator);
    //     wait.until(ExpectedConditions.visibilityOf(ele));
    //     ele.click();
    // }

}
