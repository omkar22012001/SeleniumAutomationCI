package SeleniumFramework.tests;

import org.testng.annotations.Test;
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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFramework.pageObjects.BillingPage;
import SeleniumFramework.pageObjects.LoginPage;
import SeleniumFramework.pageObjects.ProductsCatalogPage;
import SeleniumFramework.testComponents.BaseTest;
import SeleniumFramework.testComponents.Retry;

public class MakeOrder extends BaseTest {

	@Test(dataProvider = "testData",retryAnalyzer=Retry.class)
	public void makeOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		loginPage.putUsername(input.get("email"));
		loginPage.putPassword(input.get("password"));
		ProductsCatalogPage pCp = loginPage.clickLogin();

		pCp.findProduct(input.get("productName"));
		pCp.addProductToCart();
		pCp.waitUntilProductIsAddedSuccessfully();
		pCp.goToCart();
		pCp.waitUntilCartLoads();
		BillingPage bP = pCp.checkOut();

		bP.waitForCountrySelector();
		bP.putCountryName("Ind");
		bP.waitForCountryList();
		bP.selectCountry();
		bP.placeOrder();

//		Assert.assertTrue(bP.checkConfirmationScreen().equalsIgnoreCase("thankyou  HE ORDER."));

	}

	@DataProvider()
	public Object[][] testData() throws IOException {

		List<HashMap<String, String>> data = getTestDataFromJSON(
				System.getProperty("user.dir") + "/src/test/java/SeleniumFramework/testData/Products.json");

		return new Object[][] { { data.get(0)},{data.get(1)} };
	}

	@DataProvider()
	public Object[][] test() {

		String obj[][] = new String[][] { { "Omkar", "Rajendra", "Tambe" }, { "Vidula", "Rajendra", "Tambe" } };
		return obj;
	}

	@Test(dataProvider = "test", groups = { "Smoke" })
	public void understandObject(String firstname, String middleName, String lastName) {
		System.out.println(firstname + " " + middleName + " " + lastName);
	}
}
