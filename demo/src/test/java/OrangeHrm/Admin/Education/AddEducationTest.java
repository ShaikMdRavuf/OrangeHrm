package OrangeHrm.Admin.Education;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import core.BaseTest;
import core.ExtentListener;
import pages.OrangeHrm.LoginPage;
import pages.OrangeHrm.Admin.Education.AddEducationPage;
import pages.OrangeHrm.Admin.UserManagement.Users.UserListPage;
import pages.OrangeHrm.Dashboard.DashboardPage;
@Listeners(ExtentListener.class)
public class AddEducationTest extends BaseTest{

    LoginPage loginPage = null;
    DashboardPage dashboardPage = null;
    UserListPage userListPage = null;
    AddEducationPage addEducationPage = null;
    
    @Test 
    public void addEducation(){
        //login with credientials
        loginPage = new LoginPage(getDriver());
        loginPage.performUserLogin();

        dashboardPage = new DashboardPage(getDriver());
        dashboardPage.clickOnLeftMenuByTitle("Admin");


        userListPage = new UserListPage(getDriver());
        userListPage.topManuSelector("Qualifications","Education");
        userListPage.wait.until(ExpectedConditions.urlContains("/viewEducation"));

        addEducationPage = new AddEducationPage(getDriver());
        addEducationPage.clickOnPageButton(" Add ");
        addEducationPage.wait.until(ExpectedConditions.urlContains("/saveEducation"));

        String addEducatioString = "Docterate Degree_" + addEducationPage.getRandomString(8);
        addEducationPage.enterData("Level",addEducatioString );

        addEducationPage.clickOnPageButton("Save");
        addEducationPage.wait.until(ExpectedConditions.urlContains("/viewEducation"));

        userListPage = new UserListPage(getDriver());
        userListPage.verifyUserDetails(addEducatioString);
    }
    
}
