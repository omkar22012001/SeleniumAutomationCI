package stepDefinitions;

import java.io.IOException;

import org.testng.Assert;

import SeleniumFramework.pageObjects.BillingPage;
import SeleniumFramework.pageObjects.LoginPage;
import SeleniumFramework.pageObjects.ProductsCatalogPage;
import SeleniumFramework.testComponents.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest{
	
	ProductsCatalogPage pCp;
	LoginPage loginPage;
	BillingPage bP;
	
	@Given("User is on the ecommerce website landing page")
	public void user_is_on_ecommerce_page() throws IOException {
		loginPage = launchApplication();
	}
	
	@Given("^User has logged into the website using (.+) and (.+)$")
	public void user_has_logged_in(String username, String password) {
		loginPage.putUsername(username);
		loginPage.putPassword(password);
		pCp = loginPage.clickLogin();
	}
	
	@When("^User selects (.+) and checks out$")
	public void user_selects_product_and_checks_out(String productName) throws InterruptedException {
		pCp.findProduct(productName);
		pCp.addProductToCart();
		pCp.waitUntilProductIsAddedSuccessfully();
		pCp.goToCart();
		pCp.waitUntilCartLoads();
		bP = pCp.checkOut();
	}
	
	@And("Places the order")
	public void places_the_order() throws InterruptedException {
		bP.waitForCountrySelector();
		bP.putCountryName("Ind");
		bP.waitForCountryList();
		bP.selectCountry();
		bP.placeOrder();
	}
	
	@Then("User is navigated to the confirmation page with message {string}")
	public void user_navigates_to_the_confirmation_page(String string) {
		Assert.assertTrue(bP.checkConfirmationScreen().equalsIgnoreCase(string));
		driver.quit();

	}
}
