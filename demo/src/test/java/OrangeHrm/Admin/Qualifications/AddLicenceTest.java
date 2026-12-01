package OrangeHrm.Admin.Qualifications;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import core.BaseTest;
import core.ExtentListener;
import pages.OrangeHrm.LoginPage;
import pages.OrangeHrm.Admin.Qualifications.AddLicensePage;
import pages.OrangeHrm.Admin.UserManagement.Users.UserListPage;
import pages.OrangeHrm.Dashboard.DashboardPage;
@Listeners(ExtentListener.class)
public class AddLicenceTest extends BaseTest{
    //objects
    LoginPage loginPage = null;
    DashboardPage dashboardPage = null;
    UserListPage userListPage = null;
    AddLicensePage addLicensePage = null;
    
    @Test 
    public void addLicence(){
        //login with credientials
        loginPage = new LoginPage(getDriver());
        loginPage.performUserLogin();

        dashboardPage = new DashboardPage(getDriver());
        dashboardPage.clickOnLeftMenuByTitle("Admin");

        userListPage = new UserListPage(getDriver());
        userListPage.topManuSelector("Qualifications","Licenses");
        userListPage.wait.until(ExpectedConditions.urlContains("/viewLicenses"));

        addLicensePage = new AddLicensePage(getDriver());
        addLicensePage.clickOnPageButton(" Add ");
        addLicensePage.wait.until(ExpectedConditions.urlContains("/saveLicenses"));

        String licenceName = "Java Full Stack_" + addLicensePage.getRandomString(8);
        addLicensePage.enterData("Name",licenceName );

        addLicensePage.clickOnPageButton("Save");
        addLicensePage.wait.until(ExpectedConditions.urlContains("/viewLicenses"));

        userListPage = new UserListPage(getDriver());
        userListPage.verifyUserDetails(licenceName);

    }
    
}
