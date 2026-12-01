package OrangeHrm.Admin.UserTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import core.BaseTest;
import core.ExtentListener;
import pages.OrangeHrm.LoginPage;
import pages.OrangeHrm.Admin.UserManagement.Users.EditUserDetailsPage;
import pages.OrangeHrm.Admin.UserManagement.Users.UserListPage;
import pages.OrangeHrm.Dashboard.DashboardPage;

@Listeners(ExtentListener.class)
public class UserListTest extends BaseTest {
    // object
    UserListPage userlistpage = null;
    LoginPage loginpage = null;
    DashboardPage dashboardpage = null;
    EditUserDetailsPage editUserDetailsPage = null;

    @Test(enabled = false)
    public void searchUserName() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        dashboardpage.topManuSelector("User Management ", "Users");

        // apply filter to enter username and its value
        userlistpage = new UserListPage(getDriver());
        userlistpage.searchText("Username", "hello");

        // click search button
        userlistpage.clickOnPageButton("Search");

        // check for the record
        System.out.println(userlistpage.getTotalRecords());
    }

    @Test(enabled = false)
    public void searchEmployeeName() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        userlistpage = new UserListPage(getDriver());
        userlistpage.topManuSelector("User Management ", "Users");

        // apply filter to enter username and its value
        userlistpage.searchText("Employee Name", "sree hema latha");
        userlistpage.selectEmployeeNameFromList("sree hema latha");

        // click search button
        userlistpage.clickOnPageButton("Search");

        System.out.println(userlistpage.getTotalRecords());

    }

    @Test
    public void searchUserRole() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        dashboardpage.topManuSelector("User Management ", "Users");

        // apply filter to enter username and its value
        userlistpage = new UserListPage(getDriver());
        userlistpage.searchDropdown("User Role", "Admin");

        // click search button
        userlistpage.clickOnPageButton("Search");

        // check for the record
        System.out.println(userlistpage.getTotalRecords());
    }

    @Test
    public void searchStatus() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        dashboardpage.topManuSelector("User Management ", "Users");

        // apply filter to enter username and its value
        userlistpage = new UserListPage(getDriver());
        userlistpage.searchDropdown("Status", "Enabled");

        // click search button
        userlistpage.clickOnPageButton("Search");

        // check for the record
        System.out.println(userlistpage.getTotalRecords());
    }

    @Test
    public void checkFilters() {
        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        dashboardpage.topManuSelector("User Management ", "Users");

        // apply filter to enter username and its value
        userlistpage = new UserListPage(getDriver());
        userlistpage.applyFilter("Username", "hello");

        // click the Search button
        userlistpage.clickOnPageButton("Search");

        // get the records
        System.out.println(userlistpage.getTotalRecords());
    }

    @Test(enabled = false)
    public void verifyUserDetails() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        dashboardpage.topManuSelector("User Management ", "Users");

        // apply filter to enter username and its value
        userlistpage = new UserListPage(getDriver());
        String userName = userlistpage.getRandomString(10);
        userlistpage.applyFilter("Username", userName);

        // click the Search button
        userlistpage.clickOnPageButton("Search");

        // verify the user
        userlistpage.verifyUserDetails(userName);
    }

    @Test
    public void verifyUserNameIsUniqueInTheList() {
        loginpage = new LoginPage(getDriver());
        dashboardpage = loginpage.performUserLogin();
        dashboardpage.clickOnLeftMenuByTitle("Admin");
        userlistpage = dashboardpage.topManuSelector("User Management ", "Users", UserListPage.class);
        userlistpage.verifyUserNameIsUnique();
        // maven instalistation
        // maven coommands
        // maven suite file using xml
        // end to end for user creation
    }

    @Test
    public void VarifyUserNameIsNull() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        dashboardpage.topManuSelector("User Management ", "Users");

        // get total userNames
        userlistpage = new UserListPage(getDriver());
        userlistpage.verifyUserNameIsNotNull();
    }

    @Test
    public void verifyUsersHasEditIcon() {

        // perform user login
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        // click admin button
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        // select the User management -> users dropdown
        userlistpage = new UserListPage(getDriver());
        userlistpage.topManuSelector("User Management ", "Users");

        // get total userNames
        userlistpage.verifyUserHasEditIcon();
    }

    @Test
    public void verifyUsersHasDeleteIcon() {
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();

        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");

        userlistpage = new UserListPage(getDriver());
        userlistpage.topManuSelector("User Management ", "Users");

        userlistpage.verifyUserHasEditIcon();
    }

    @Test
    public void verifyUserStatusIsNotNull() {
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");
        userlistpage = new UserListPage(getDriver());
        userlistpage.topManuSelector("User Management ", "Users");
        userlistpage.verifyUserHasNotNullStatus();
    }

    @Test
    public void VerifyUserNamesAreInAsendingOrder() {
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");
        userlistpage = new UserListPage(getDriver());
        userlistpage.topManuSelector("User Management ", "Users");
        userlistpage.verifyUsernameIsAscendingOrder();
    }

    @Test 
    public void VerifyUserNamesAreInDescendingOrder() {
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();
        dashboardpage = new DashboardPage(getDriver());
        dashboardpage.clickOnLeftMenuByTitle("Admin");
        userlistpage = new UserListPage(getDriver());
        userlistpage.topManuSelector("User Management ", "Users");
        userlistpage.verifyUsernameIsDescendingOrder();
    }

    @Test
    public void VerifyEditUserDetails() {
        loginpage = new LoginPage(getDriver());
        dashboardpage = loginpage.performUserLogin();
        dashboardpage.clickOnLeftMenuByTitle("Admin");
        userlistpage = dashboardpage.topManuSelector("User Management", "Users", UserListPage.class);
        editUserDetailsPage = userlistpage.clickOnRandomUserToEdit();
        editUserDetailsPage.editUserDetails("Username", userlistpage.randomUser);
        userlistpage.verifyUserUpdatedDetails("Username", editUserDetailsPage.updatedValue);
    }

    @Test
    public void VerifyDeleteIcon() {
        loginpage = new LoginPage(getDriver());
        dashboardpage = loginpage.performUserLogin();
        dashboardpage.clickOnLeftMenuByTitle("Admin");
        userlistpage = dashboardpage.topManuSelector("User Management", "Users", UserListPage.class);
        userlistpage.getAnyUserNameFunc();
        userlistpage.clickOnRandomUserToDelete(userlistpage.randomUser);
        userlistpage.verifyDeletedUser(userlistpage.randomUser);
    }

    


}
