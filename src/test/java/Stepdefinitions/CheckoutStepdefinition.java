package Stepdefinitions;
	import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutPage;
import pages.Homepage;

	public class CheckoutStepdefinition {
		private static final String product = null;
		Homepage hm=new Homepage(DriverFactory.getDriver());
		@Given("User launches the OpenCart application")
		public void user_launches_the_open_cart_application() throws InterruptedException {
			  DriverFactory.getDriver().get("https://demo.opencart.com");
			  Thread.sleep(6000);
		}
		@Then("Verify the opencart application homepage")
		public void verify_the_open_application_homepage() {
		hm.verifytheopencarthomepage();
		
		}
		@When("Scroll upto products in the homepage")
		public void scroll_upto_productsintheHomepage() {
			hm.scroll_uptoproducts();
		}
		@When("Select the product in the homepage")
		public void select_product() {
			hm.selectthe_product();
		}
		@When("Verify productname in the product page")
		public void verify_productdetails() {
			hm.verify_product();
		}
		@When("add the product to the cart in the product page")
		public void addtocart() throws InterruptedException {
			hm.productAddToCart();
		}
		
		@Then("Verify product is added to the cart")
		public void verifyProduct_addedtocart() throws InterruptedException {
			Thread.sleep(6000);
			hm.verify_productaddedtothecart();
		}
		@When("Click on the cart button in the product page")
        public void click_onthecart() {
			
		}
		

	    
	}