package core;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UIBasePage {
    public WebDriver driver;
    public WebDriverWait wait;

    // =========================== constructers ==========================
    public UIBasePage(){
        
    }

    public UIBasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    //////////////////////////////// GET ELEMENT ///////////////////////
    public WebElement getElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element;
    }

    public List<WebElement> getElements(By elementsBy) {
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(elementsBy));
        return elements;
    }

    public List<String> getElementsText(By locator) {
        List<WebElement> colUserNames = getElements(locator);
        List<String> text = new ArrayList<>();
        colUserNames.forEach(e -> text.add(e.getText()));
        return text;
    }

    ////////////////////////////// SEND KEYS ////////////////////////////
    public void sendKeys(WebElement element, String content) {
        clickElement(element);
        element.sendKeys(content);
    }

    public WebElement sendKeys(By locator, String content) {
        WebElement element = getElement(locator);
        clickElement(element);
        element.clear();
        element.sendKeys(content);
        return element;
    }

    // enter data into text box
    public void enterDataIntoTextbox(By locator, String content) {
        WebElement ele = getElement(locator);
        //clickElement(ele);
        ele.click();
        //ele.clear();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = '';", ele);
        ele.sendKeys(content);
    }

    ////////////////////////////////// CLICK ELEMENT ////////////////////
    // clicking the element
    public void clickElement(WebElement ele) {
        wait.until(ExpectedConditions.elementToBeClickable(ele));
        highlightElement(ele);
        ele.click();
    }

    public WebElement clickElement(By locator) {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(locator));
        clickElement(ele);
        return ele;
    }

    /////////////////////// GET TEXT //////////////////////////////
    public String getText(By locator) {
        WebElement element = getElement(locator);
        return element.getText();
    }

    public String getText(WebElement element) {
        return element.getText();
    }

    //////////////////////// HIGHLIGHT ELEMENT ////////////////////////////
    public void highlightElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String style = element.getAttribute("style");
        js.executeScript("arguments[0].style.border='3px solid red';", element);
        // try {
        // Thread.sleep(Duration.ofSeconds(2));
        // } catch (InterruptedException e) { }
        js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element, style);
    }

    ///////////////////// GET RANDOM STRING ///////////////////////////////

    public String getRandomString(int chatacterCount) {
        final String allCharacters = "ABCDEFGHIJKLMONPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890";
        final SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(chatacterCount);
        for (int count = 0; count < chatacterCount; count++) {

            int randomIndex = random.nextInt(allCharacters.length());
            sb.append(allCharacters.charAt(randomIndex));
        }
        return sb.toString();
    }

    ///////////////////////// Get All Elements ////////////////////

    public void verifyUniqueString(List<String> listData) {
        Set<String> unique = new HashSet<>();
        int nameCount = listData.size();

        listData.forEach(a -> unique.add(a));
        Assert.assertTrue(nameCount == unique.size(), "Unsername is not uniques, " + listData.toString());

    }

    public void checkOrderOfText(List<String> stringList, String orderName) {

        List<String> orderList = new ArrayList<>();
        orderList.addAll(stringList);
        if (orderName.toLowerCase().equals( "ascending")) {
            orderList.sort(String.CASE_INSENSITIVE_ORDER);
            //Collections.sort(orderList);
        } else {
            orderList.sort(String.CASE_INSENSITIVE_ORDER.reversed());
            //Collections.sort(orderList, Collections.reverseOrder()); 
        }

        Assert.assertEquals(orderList, stringList, " UserNames are not sorted ");
    }

    ////////////////////// GET GENERIC INSTANCE BY CLASS //////////////////////
    public <T> T getInstance(Class<T> clazz) {
        try {
            try {
                return clazz.getDeclaredConstructor(WebDriver.class).newInstance(this.driver);
            } catch (NoSuchMethodException e) {
                return clazz.getDeclaredConstructor().newInstance();
            }
        } catch (Exception ex) {
            throw new RuntimeException("Failed to instantiate class: " + clazz.getName(), ex);
        }
    }


    
}
