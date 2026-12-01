package core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import models.EnvConfig;

public class BaseTest  {
    public static WebDriver driver;

    // constructor

    public WebDriver getDriver(){
        return driver;
    }

    @BeforeSuite 
    public void beforeSuite(){
        //load env data
        EnvConfig.loadEnvConfigData("qa");
    }

    @BeforeMethod
    public void beforemethod(ITestResult result) {
        ExtentListener.initializeReportTest(result);
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));        
        driver.get(EnvConfig.getValue("baseurl"));
        ExtentListener.LOG("Launched url: " + EnvConfig.getValue("baseurl"));
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void aftermethod() {
        //ExtentListener.attachScreenshot("Test Method completed");;
        driver.quit();
    }

}
