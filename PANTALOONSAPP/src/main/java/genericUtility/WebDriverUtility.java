package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
  WebDriver driver;
  
	//Implicit wait
   public void waitForPageToLoad(WebDriver driver) {
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
   }
   
   //Explicit wait
   public void waitToElementClickable(WebDriver driver, WebElement ele) {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	   wait.until(ExpectedConditions.elementToBeClickable(ele));
   }
   public void waitToElementVisible(WebDriver driver, WebElement ele) {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	   wait.until(ExpectedConditions.visibilityOf(ele));
   }
  
   public WebElement waitForElementVisibility(By locator, int timeoutSeconds) {
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
       return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
   }
  
   //mouse actions
   public void moveToElement(WebDriver driver, WebElement ele) {
	   Actions act = new Actions(driver);
	   act.moveToElement(ele).click().perform();
   }
   public void moveToElement(WebElement ele, WebDriver driver) {
	   Actions act = new Actions(driver);
	   act.moveToElement(ele).perform();
   }
   //scrollBy
   
   public void scrollBy(WebDriver driver, int x, int y) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(" + x + "," + y + ")");
	}

   //dropdown
   public void selectByVisibleText(WebElement ele, String text) {
	   Select sel = new Select(ele);
	   sel.selectByVisibleText(text);
   }
   
   public void selectByValue(WebElement ele, String value) {
	   Select sel = new Select(ele);
	   sel.selectByValue(value);
	   
   }
   
   //getwindow handle
   public void switchToNewWindow(WebDriver driver,String parentWindow,Set<String> childIds) {
	   
	    childIds.remove(parentWindow);
	    for(String window:childIds){
	    	driver.switchTo().window(window); 	
	    } 
	}



}
