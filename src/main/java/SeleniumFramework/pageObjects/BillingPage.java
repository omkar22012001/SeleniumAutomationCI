package SeleniumFramework.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework.utilities.commonUtils;

public class BillingPage extends commonUtils{

	WebDriver driver;
	
	public BillingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
//	String actualText = driver.findElement(By.cssSelector(".hero-primary")).getText();
	
	By countrySelector = By.cssSelector("input[placeholder*='Country']");
	
	@FindBy(css="input[placeholder*='Country']")
	WebElement countrySelector1;
	
	By countryList = By.cssSelector("section[class*='ta-results']");
	
	@FindBy(css="span[class='ng-star-inserted']")
	List<WebElement> countries;
	
	@FindBy(xpath="//a[text()='Place Order ']")
	WebElement placeOrderBtn;
	
	@FindBy(css=".hero-primary")
	WebElement confirmationText;
	
	
	public void waitForCountrySelector() throws InterruptedException {
		waitUntilLocatorAppears(countrySelector);
	}
	
	public void putCountryName(String name) {
		countrySelector1.sendKeys(name);
	}
	
	public void waitForCountryList() throws InterruptedException {
		waitUntilLocatorAppears(countryList);
	}
	
	public void selectCountry() {
		countries.stream()
		.filter(country->country.getText().equalsIgnoreCase("India"))
		.limit(1).forEach(country->country.click());
	}
	
	public void placeOrder() {
		setZoom();
		waitUntilElementIsClickable(placeOrderBtn);
		performClick(placeOrderBtn);
	}
	
	public String checkConfirmationScreen() {
		waitUntilElementAppears(confirmationText);
		String s = getElementText(confirmationText);
		return s;
	}
	
	
}
