package SeleniumFramework.tests;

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

public class SeleniumEndToEnd {
	
	public static void main(String[] args) throws InterruptedException, StaleElementReferenceException {
		ChromeOptions options = new ChromeOptions();

		Map<String, Object> prefs = new HashMap<>();
//		prefs.put("credentials_enable_service", false);         // disable password manager
//		prefs.put("profile.password_manager_enabled", false);   // disable save-password prompts
		prefs.put("profile.password_manager_leak_detection", false); // disable breach/leak warning <-- key one

		options.setExperimentalOption("prefs", prefs);


		WebDriver driver = new ChromeDriver(options);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='75%'");
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.id("userEmail")).sendKeys("omkar@example.com");
		driver.findElement(By.id("userPassword")).sendKeys("P@ssw0rd");
		driver.findElement(By.id("login")).click();
		js.executeScript("document.body.style.zoom='75%'");
		List<WebElement> li = driver.findElements(By.cssSelector(".mb-3"));
		WebElement el = li.stream().
filter(s->s.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
		el.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wt.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		wt.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("div[aria-label*='Added']"))));
		System.out.println(driver.findElement(By.cssSelector("div[aria-label*='Added']")).getText());
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Checkout']")));
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder*='Country']")));
		driver.findElement(By.cssSelector("input[placeholder*='Country']")).sendKeys("Ind");
		wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("section[class*='ta-results']")));
		List<WebElement> countries = driver.findElements(By.cssSelector("span[class='ng-star-inserted']"));
		countries.stream().filter(country->country.getText().equalsIgnoreCase("India")).limit(1).forEach(country->country.click());
		wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Place Order ']")));
		driver.findElement(By.xpath("//a[text()='Place Order ']")).click();
		String actualText = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(actualText.equalsIgnoreCase("thankyou FOR THE ORDER."));
		driver.quit();
	}
}
