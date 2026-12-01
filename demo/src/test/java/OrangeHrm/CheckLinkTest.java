package OrangeHrm;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import core.BaseTest;
import core.ExtentListener;
import pages.OrangeHrm.CheckLinkPage;
import pages.OrangeHrm.LoginPage;
import pages.OrangeHrm.Dashboard.DashboardPage;

@Listeners(ExtentListener.class)
public class CheckLinkTest extends BaseTest{
    CheckLinkPage checklinkpage;
    LoginPage loginpage;
    DashboardPage dashboardpage;

    @Test 
    public void verifyBrokenLink(){
        loginpage =new LoginPage(driver);
        dashboardpage =loginpage.performUserLogin();
        checklinkpage = new CheckLinkPage(driver);
        checklinkpage.checkAllUrl();
    }

    @Test 
    public void verifyBrokenImages(){
        loginpage = new LoginPage(driver);
        dashboardpage = loginpage.performUserLogin();
        checklinkpage = new CheckLinkPage(driver);
        checklinkpage.checkAllBrokenImages();
    }
    
}
