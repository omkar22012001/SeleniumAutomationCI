package SeleniumFramework.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import SeleniumFramework.utilities.commonUtils;

public class ProductsCatalogPage extends commonUtils {

	WebDriver driver;
	
	public ProductsCatalogPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement loader;
	
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartBtn;
	
	@FindBy(xpath="//button[text()='Checkout']")
	WebElement checkOutBtnElement;
	
	By productName = By.cssSelector("b");
	
	By addToCartBtn = By.cssSelector(".card-body button:last-of-type");
	
	By checkoutBtn = By.xpath("//button[text()='Checkout']");
	
	By productAddedToaster = By.cssSelector("#toast-container");
	
	WebElement requiredProduct=null;
	
	
	public void findProduct(String requiredProductName) {
		setZoom();
		requiredProduct = products.stream().
		filter(product->product.findElement(productName).getText().equals(requiredProductName))
		.findFirst().orElse(null);
	}
	
	public void addProductToCart() {
		WebElement productCartBtn =requiredProduct.findElement(addToCartBtn);
		performClick(productCartBtn);
	}
	
	public void waitUntilProductIsAddedSuccessfully() throws InterruptedException {
		Thread.sleep(2000);
		waitUntilLocatorAppears(productAddedToaster);

	}
	
	public void goToCart() {
		performClick(cartBtn);
	}
	
	public void waitUntilCartLoads() throws InterruptedException {
		waitUntilLocatorAppears(checkoutBtn);
	}
	
	public BillingPage checkOut() {
		performClick(checkOutBtnElement);
		return new BillingPage(driver);
	}

}
