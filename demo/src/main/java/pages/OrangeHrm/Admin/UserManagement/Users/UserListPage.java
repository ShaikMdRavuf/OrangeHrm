package pages.OrangeHrm.Admin.UserManagement.Users;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import core.ExtentListener;
import pages.OrangeHrm.OrangeHrmBase;

public class UserListPage extends OrangeHrmBase {
    // objects
    String totalRecordsPath = "//div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']//span";
    String getAllRecords = "//div[@class='oxd-table-card']/div";
    // String rowUserNameCell = "//div[@role='cell']/div[text()='@@']";
    String userRowElementString = "//div[@class='oxd-table-card']/div/div[@@]/div";
    String icons = "//button/i[@class='@@']";
    String orderByTitleName = "//div[text()='@@']/div/i";
    String deleteIconString = "//div[text()='@@']/ancestor::div[@class='oxd-table-card']//button[1]";

    // locators
    By recordsBy = By.xpath(totalRecordsPath);
    By getAllRecordsBy = By.xpath(getAllRecords);

    public String randomUser = null;

    Map<String, Integer> colTitles = new HashMap<String, Integer>() {
        {
            put("Username", 2);
            put("User Role", 3);
            put("Employee Name", 4);
            put("Status", 5);
        }
    };

    // constructors
    public UserListPage() {
    }

    public UserListPage(WebDriver driver) {
        super(driver);
    }

    public int getTotalRecords() {
        String ttr = getText(By.xpath(totalRecordsPath));
        ttr = ttr.replaceAll("[^\\d]", "");
        return ttr.isEmpty() ? 0 : Integer.parseInt(ttr);
    }

    public void verifyUserDetails(String username) {
        WebElement ele = getElement(userElement(username));
        Assert.assertNotNull(ele, username + " user is not availabel in the table");
    }

    public void verifyUserNameIsNotNull() {
        int ttr = getTotalRecords();
        List<WebElement> allRecordList = getElements(getAllRecordsBy);
        Assert.assertTrue(allRecordList.size() == ttr, (ttr - allRecordList.size()) + " UserNamesList are Null ");
    }

    public void verifyUserNameIsUnique() {
        int colIndex = colTitles.get("Username");
        List<String> UserNamesList = getElementsText(
                By.xpath(userRowElementString.replace("@@", String.valueOf(colIndex))));
        verifyUniqueString(UserNamesList);
    }

    public int countTotalIcons(String iconClassNameName) {
        // return total icons in the table
        String iconString = icons.replace("@@", iconClassNameName);
        List<WebElement> iconsList = getElements(By.xpath(iconString));
        return iconsList.size();
    }

    public void verifyUserHasEditIcon() {
        int ttr = getTotalRecords();
        int totalEditIcons = countTotalIcons("oxd-icon bi-pencil-fill");
        Assert.assertTrue(ttr == totalEditIcons, (ttr - totalEditIcons) + " missing of Edit icons");
    }

    public void getDeleteIcon(String userName){
        // get the delete icon 


    }

    public boolean checkUserStatus(List<String> userStatusList) {

        for (String userStatus : userStatusList) {
            if (userStatus == null) {
                return false;
            }
        }
        return true;
    }

    public void verifyUserHasNotNullStatus() {
        int rowIndex = colTitles.get("Status");
        List<String> userStatusList = getElementsText(
                By.xpath(userRowElementString.replace("@@", String.valueOf(rowIndex))));
        boolean isNull = checkUserStatus(userStatusList);
        Assert.assertTrue(isNull, " User Status has null values");
    }

    public By getOrderByTitleName (String labelName){
        return By.xpath(orderByTitleName.replace("@@", labelName));
    }

    public void verifyOrder_Asc_Desc(String labelName, String orderName) {

        // 1. Identify the sorting icon
        WebElement orderElement = getElement( getOrderByTitleName(labelName));
        // 2. Get the icon class name
        String iconClassName = orderElement.getAttribute("class");
        // 3. Change direction only when the current icon indicates the opposite order
        if (orderName.equalsIgnoreCase("ascending")) {
            if (iconClassName.contains("down")) {
                clickElement(orderElement);
            }
        } else if (orderName.equalsIgnoreCase("descending")) {
            if (iconClassName.contains("up")) {
                clickElement(orderElement);
            }

        } else {
            throw new IllegalArgumentException("Invalid order: " + orderName);
        }

        List<String> userNamesList = getElementsText(getColumnBy(labelName));
        checkOrderOfText(userNamesList, orderName);
    }

    public void verifyUsernameIsAscendingOrder() {
        verifyOrder_Asc_Desc("Username", "Ascending");
    }

    public void verifyUsernameIsDescendingOrder(){
        verifyOrder_Asc_Desc("Username", "Descending");
    }

    public By getColumnBy(String colName) {
        int colIndex = colTitles.get(colName);
        return By.xpath(userRowElementString.replace("@@", String.valueOf(colIndex)));
    }

    public String getUsernameString() {
        By username = getColumnBy("Username");
        return getText(username);
    }

     public String getAnyUserName() {
        By username = getColumnBy("Username");
        Optional<WebElement> randomUserName = getElements(username).stream()
                .filter(s -> !s.getText().contains("Admin"))
                .findFirst();
        return randomUserName.get().getText();
    }

    public EditUserDetailsPage clickOnRandomUserToEdit(){
        randomUser = getAnyUserName();
        return  new EditUserDetailsPage(driver);
    }
    public void getAnyUserNameFunc(){
        randomUser = getAnyUserName();
    }

    public By deleteElement(String userName){
        return By.xpath(deleteIconString.replace("@@", userName));
    }

    public WebElement getDeleteElement(String userName){

        return getElement(deleteElement(userName));
    }

    public void clickOnRandomUserToDelete( String userName){
        applyFilter("UserName", userName);
        ExtentListener.attachScreenshot("Search Random Username from the list (" + userName+")");
        clickOnPageButton("Search");
        WebElement deleteIcon = getDeleteElement(userName);
        clickElement(deleteIcon);
        ExtentListener.attachScreenshot("Click Delete icon of the User");
        clickOnPageButton(" Yes, Delete ");
    }

    public void verifyUserUpdatedDetails(String colTitle, String updatedValue) {

        applyFilter(colTitle, updatedValue);
        clickOnPageButton("Search");
        
        int ttr = getTotalRecords();
        Assert.assertTrue(ttr>0 , "User Details are not updated"); 
    }

    public void verifyDeletedUser(String randomUser2) {
        applyFilter("UserName", randomUser2);
        clickOnPageButton("Search");

        ExtentListener.attachScreenshot("Search for the Deleted UserDetails");
        List<WebElement> users= driver.findElements(userElement(randomUser2));
        Assert.assertTrue(users.isEmpty(), "User '" + randomUser2 + "' still exists in the list"); 
    }

}
