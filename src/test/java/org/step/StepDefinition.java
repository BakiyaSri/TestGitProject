package org.step;

import java.awt.AWTException;

import org.openqa.selenium.WebDriver;
import org.pom.Flipkartpom;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends Flipkartpom{
	public static WebDriver driver;
	//String validation=driver.getCurrentUrl();
	public static Flipkartpom pom=new Flipkartpom();
	
	@Given("User launch the browser and then url")
	public void user_launch_the_browser_and_then_url() {
		pom.browserandurl();
	   
	}

	@When("User search the product of shoes")
	public void user_search_the_product_of_shoes() throws AWTException {
		pom.searchboxentervalue();
	   
	}

	@When("User select the product and add to cart")
	public void user_select_the_product_and_add_to_cart() throws InterruptedException {
		pom.selectproduct();
		pom.addtocartclick();
	    
	}

	@When("User validate from the Product detail page")
	public void user_validate_from_the_product_detail_page() {
		pom.checkoutclick();
	   
	}

	@When("User check out the page and validate from the page")
	public void user_check_out_the_page_and_validate_from_the_page() {
		pom.loginpageclick();
	    }

	@When("User check the payment details")
	public void user_check_the_payment_details() {
		pom.paymentpage();
	   
	}

	@Then("User validate from payment page details")
	public void user_validate_from_payment_page_details() {
	    pom.logoutbtn();
	}


}
