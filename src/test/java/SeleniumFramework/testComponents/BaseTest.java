package SeleniumFramework.testComponents;

import org.testng.annotations.AfterMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import SeleniumFramework.pageObjects.LoginPage;
import SeleniumFramework.testData.DataExtractor;

public class BaseTest extends DataExtractor{

	public WebDriver driver;
	public LoginPage loginPage;

	public WebDriver initializeDriver() throws IOException {

		System.out.println("Reached here");
		Properties pr = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "/src/main/java/SeleniumFramework/resources/GlobalVariables.properties");
		pr.load(fis);
		String browserName = System.getProperty("browser")!= null ? System.getProperty("browser"): pr.getProperty("browser");
		System.out.println(browserName);
		if (browserName.contains("Chrome")) {
			
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false); // disable breach/leak warning <-- key one
			options.setExperimentalOption("prefs", prefs);
//			if(browserName.contains("headless")) {
//				options.addArguments("--headless");
//		        options.addArguments("--window-size=1920,1080");
//			}
			driver = new ChromeDriver(options);
		} else if (browserName.equalsIgnoreCase("firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			options.addPreference("signon.management.page.breach-alerts.enabled", false);
			driver = new FirefoxDriver();
			
		} else if (browserName.equalsIgnoreCase("Egde")) {
			// Egde
		} else {
			// Safari
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		return driver;
	}
	
	@BeforeMethod(alwaysRun=true)
	public LoginPage launchApplication() throws IOException {
		
		driver = initializeDriver();
		loginPage = new LoginPage(driver);
		loginPage.goTo();
		return loginPage;
		
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.quit();
	}
	
	
	public String getsScreenshot(String testCaseName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) this.driver;
		File capturedScreenshot = ts.getScreenshotAs(OutputType.FILE);
		String savedScreenshotPath = System.getProperty("user.dir")+"//results//"+testCaseName+".png";
		FileUtils.copyFile(capturedScreenshot, new File(savedScreenshotPath));
		return savedScreenshotPath;
		
	}
}
