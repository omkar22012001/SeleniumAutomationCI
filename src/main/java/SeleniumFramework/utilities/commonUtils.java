package SeleniumFramework.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class commonUtils {
	
	WebDriver driver;
	
	WebDriverWait wt;
	
	JavascriptExecutor js;
	
	public commonUtils(WebDriver driver) {
		this.driver = driver;
		wt = new WebDriverWait(driver,Duration.ofSeconds(5));
	}
	
	public void performClick(WebElement e) {
		
		e.click();
	}
	
	public void waitUntilElementDisappears(WebElement e) {
		
		wt.until(ExpectedConditions.invisibilityOf(e));
	
	}
	
	
	public void waitUntilElementAppears(WebElement e) {
		
		
		wt.until(ExpectedConditions.visibilityOf(e));
	}
	
	public void waitUntilLocatorAppears(By locator) throws InterruptedException {
		
		
		wt.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	
	public void waitUntilElementIsClickable(WebElement e) {
		wt.until(ExpectedConditions.elementToBeClickable(e));
	}
	
	
	public String getElementText(WebElement e) {
		String s = e.getText();
		return s;
	}
	
	public void setZoom() {
		js=(JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='65%'");	
	}
}
