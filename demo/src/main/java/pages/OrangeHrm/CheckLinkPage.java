package pages.OrangeHrm;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.asserts.SoftAssert;

import core.ExtentListener;
import io.restassured.RestAssured;

@Listeners(ExtentListener.class)
public class CheckLinkPage extends OrangeHrmBase{

    SoftAssert softassert = null;;

    public CheckLinkPage(WebDriver driver){
        super(driver);
    }

    public void verifyLink(String url){
        try{
            int statusCode = RestAssured.given().get(url).getStatusCode();
            // URL link = new URL(url);
            // HttpURLConnection httpurl = (HttpURLConnection) link.openConnection();
            // httpurl.setConnectTimeout(3000);
            // httpurl.connect();
            // //ExtentListener.attachScreenshot(link +" open link in the browser");

            // if(httpurl.getResponseCode()==200){
            //     System.out.println(url + " -- "+ httpurl.getResponseMessage());
            //     //ExtentListener.LOG(url +"Gettting the status code 200 - test passed");
            // }
            // else{
            //     System.out.println(url + " -- "+ httpurl.getResponseCode() + " - is broken link");
            //     System.out.println(httpurl.getResponseMessage());
            //     //ExtentListener.LOG(url +" is broken with the status code "+ httpurl.getResponseCode());
            // }

            softassert.assertEquals(statusCode, 200, url + " link status code is: " + statusCode);
        }catch(Exception e){
            System.out.println(url +" is broken ");
        }
    }

    public void checkAllUrl(){
        //String baseUrl = driver.getCurrentUrl();

        softassert = new SoftAssert();
        List<WebElement> links = getElements(By.tagName("a"));

        for (WebElement element : links) {
            String link = element.getAttribute("href");
            verifyLink(link);
        }
        softassert.assertAll();
    }

    public void checkAllBrokenImages() {

        softassert = new SoftAssert();
        List<WebElement> links = driver.findElements(By.tagName("img"));
        //getElements(By.tagName("img"));

        for (WebElement element : links) {
            String link = element.getAttribute("src");
            verifyLink(link);
        }
        softassert.assertAll(); 
    }
    
}
