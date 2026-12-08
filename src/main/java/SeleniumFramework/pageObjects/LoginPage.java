package SeleniumFramework.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework.utilities.commonUtils;

public class LoginPage extends commonUtils{


		WebDriver driver;
		
		public LoginPage(WebDriver driver) {
			
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver,this);
		}
		
		
		@FindBy(id="userEmail")
		WebElement username;
		
		@FindBy(id="userPassword")
		WebElement userPassword;
		
		@FindBy(id="login")
		WebElement loginBtn;
		
		@FindBy(css="div[class*='flyInOut']")
		WebElement errorToaster;
		
		public void goTo() {
			driver.get("https://rahulshettyacademy.com/client/");
			setZoom();
		}
		
		public void putUsername(String username) {
			this.username.sendKeys(username);
		}
		
		public void putPassword(String password) {
			this.userPassword.sendKeys(password);
		}
		
		public ProductsCatalogPage clickLogin() {
			performClick(loginBtn);
			return new ProductsCatalogPage(driver);
		}
		
		public String getErrorMessage() {
			waitUntilElementAppears(errorToaster);
			String error = getElementText(errorToaster);
			return error;
		}
		
}
