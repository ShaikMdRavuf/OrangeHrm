package pages.OrangeHrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import core.ExtentListener;
import core.UIBasePage;
import models.EnvConfig;
import pages.OrangeHrm.Dashboard.DashboardPage;

public class LoginPage extends UIBasePage {

    private By UserNameBy = By.name("username");
    private By passwordBy = By.name("password");
    private By loginButtonBy = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver){
        super(driver);
    }

     public DashboardPage performUserLogin(){
        sendKeys(UserNameBy, EnvConfig.getValue("username"));
        sendKeys(passwordBy, EnvConfig.getValue("password"));
        clickElement(loginButtonBy);
        ExtentListener.LOG("Entered username and password and clicked login button");
        return new DashboardPage(driver);

    }
    
}
