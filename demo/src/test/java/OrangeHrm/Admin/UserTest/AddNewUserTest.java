package OrangeHrm.Admin.UserTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import core.BaseTest;
import core.ExtentListener;
import pages.OrangeHrm.LoginPage;
import pages.OrangeHrm.Admin.UserManagement.Users.AddNewUserPage;
import pages.OrangeHrm.Admin.UserManagement.Users.UserListPage;
import pages.OrangeHrm.Dashboard.DashboardPage;
@Listeners(ExtentListener.class)
public class AddNewUserTest extends BaseTest{

    AddNewUserPage addNewUserPage = null;
    LoginPage loginPage = null;
    DashboardPage dashboardPage = null;
    SoftAssert softassert = null;
    UserListPage userListPage = null;
    AddNewUserPage newUserPage = null;
    

    @Test(enabled = false) 
    public void addNewUserTest(){

        //login to application
        loginPage = new LoginPage(getDriver());
        loginPage.performUserLogin();

        //click admin
        //dashboardPage = new DashBoaredPage(getDriver());
        //dashboard.clickOnLeftMenuByTitle("Admin");
        dashboardPage = new DashboardPage(getDriver());
        dashboardPage.clickOnLeftMenuByTitle("Admin");

        //naviage to Users Management
        dashboardPage.topManuSelector("User Management ", "Users");

        //click add user
        userListPage = new UserListPage(getDriver());
        userListPage.clickOnPageButton("Add");

        //Fill form and click submit
        newUserPage = new AddNewUserPage(getDriver());
        newUserPage.selectDropDownOption("User Role", "ESS");
        newUserPage.enterData("Employee Name", "John  Doe");
        newUserPage.selectEmployeeNameFromList("John  Doe");
        newUserPage.selectDropDownOption("Status", "Enabled");
        String userName = newUserPage.getRandomString(10);
        newUserPage.enterData("Username", userName);
        newUserPage.enterData("Password","Hello123@password");
        newUserPage.enterData("Confirm Password", "Hello123@password");
        newUserPage.clickOnPageButton("Save");

        // //verify message
        // //apply filter with new user
        //userListPage.wait.until(ExpectedConditions.urlContains("/viewSystemUsers"));
        // verify new record in the list
        userListPage.searchText("Username", userName);
        userListPage.clickOnPageButton("Search");

        //check for the recods
        userListPage.applyFilter("Username",userName);

        userListPage.verifyUserDetails(userName);

    } 
}
