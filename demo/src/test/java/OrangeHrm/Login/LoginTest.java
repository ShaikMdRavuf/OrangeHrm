package OrangeHrm.Login;

import org.testng.annotations.Test;

import core.BaseTest;
import pages.OrangeHrm.LoginPage;

public class LoginTest extends BaseTest {

    LoginPage loginpage;

    @Test 
    public void validateAdminLogin() {
        loginpage = new LoginPage(getDriver());
        loginpage.performUserLogin();
    }
    
}

