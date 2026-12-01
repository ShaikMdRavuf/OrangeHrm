package pages.OrangeHrm.Admin.UserManagement.Users;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import pages.OrangeHrm.OrangeHrmBase;

public class EditUserDetailsPage extends OrangeHrmBase {

    String rowUserNameEditIcon = "//div[@role='cell']/div[text()='@@']/parent::div/following-sibling::div//i[@class='oxd-icon bi-pencil-fill']/parent::button";

    public EditUserDetailsPage(WebDriver driver) {
        super(driver);
    }

    public WebElement getEditIconElement(String userName) {
        rowUserNameEditIcon = rowUserNameEditIcon.replace("@@", userName);
        return getElement(By.xpath(rowUserNameEditIcon));
    }

    public String updatedValue = null;

    public void editUserDetails(String title, String value){
        applyFilter(title, value);
        clickOnPageButton("Search");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-form-loader")));

        WebElement editIcon = getEditIconElement(value);
        clickElement(editIcon);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-form-loader")));

        String new_username = getRandomString(7);
        enterData("Username", new_username);
        updatedValue = new_username;
        clickOnPageButton("Save");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-form-loader")));

        //updatedValue = value;
    }

    // public String editUserDetails() {

    //     // edit one username from the list
    //     String currentUsername = userlistpage.getUsernameString();

    //     // search the username
    //     applyFilter("Username", currentUsername);
    //     clickOnPageButton("Search");

    //     // click the edit icon
    //     WebElement editIcon = getEditIconElement(currentUsername);
    //     clickElement(editIcon);
    //     String new_username = getRandomString(7);
    //     enterData("Username", new_username);
    //     clickOnPageButton("Save");
    //     wait.until(ExpectedConditions.urlContains("/viewSystemUsers"));
    //     return new_username;
    // }

    public void validateuserDetails(String userName) {
        applyFilter("Username", userName);
        clickOnPageButton("Search");
        WebElement updatedUsernameElement = getUserElement(userName);
        Assert.assertTrue(userName.equals(updatedUsernameElement.getText()));
    }

}
