package SeleniumFramework.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import SeleniumFramework.pageObjects.BillingPage;
import SeleniumFramework.pageObjects.LoginPage;
import SeleniumFramework.pageObjects.ProductsCatalogPage;
import SeleniumFramework.testComponents.BaseTest;

public class IncorrectCreds extends BaseTest{
	
	@Test()
	public void verifyIncorrectCreds() throws IOException, InterruptedException {		
		
		loginPage.putUsername("omkar123@example.com");
		loginPage.putPassword("P@ssw0rd");
		loginPage.clickLogin();
		
		AssertJUnit.assertEquals(loginPage.getErrorMessage(), "Incorrect email or password.");
		
		
		
		
	}
}
