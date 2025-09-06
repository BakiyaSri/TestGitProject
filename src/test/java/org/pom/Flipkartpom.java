package org.pom;

import java.awt.AWTException;

import org.global.SeleniumBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Flipkartpom extends SeleniumBase {
	//String validation=driver.getCurrentUrl();
	
	public static WebDriver driver;
	public static SeleniumBase seleniumbase=new SeleniumBase();
	
	public void Flipkartpom(WebDriver driver) {
		this.driver=driver;
	}
	public void browserandurl() {
		seleniumbase.BrowserLaunch("Chrome");
		seleniumbase.windowmaxi();
		seleniumbase.getUrl("https://automationexercise.com/products");
	}
	
	
	private By searchBox=By.xpath("//input[@id='search_product']");
	private By searchclick=By.xpath("//button[@id='submit_search']");
	
	public void searchboxentervalue() throws AWTException {
		seleniumbase.sendKeysByJava(searchBox,"Tops");
		seleniumbase.clickByJava(searchclick);
	}
	private By Productpage=By.xpath("//h2[text()='All Products']");
	private By selectproduct=By.xpath("//a[@href='/product_details/1']");
	
	public void selectproduct() {
		/*if(validation.contains("All Products")) {
			System.out.println("User In Product Page");
		}
		else {
			System.out.println("User not in Product page");
		}*/
		
		seleniumbase.clickByJava(selectproduct);
	}
	
	private By addtocart=By.xpath("//button[@class='btn btn-default cart']");
	private By placeorder=By.xpath("//p[@class='text-center']//a[@href='/view_cart']");
	
	public void addtocartclick() throws InterruptedException {
		seleniumbase.clickByJava(addtocart);
		Thread.sleep(3000);
		seleniumbase.clickByJava(placeorder);
	}
	
	private By checkout=By.xpath("//a[text()='Proceed To Checkout']");
	
	public void checkoutclick() {
		seleniumbase.clickByJava(checkout);
		
	}
	
	private By registerlog=By.xpath("//u[text()='Register / Login']");
	private By emailid=By.xpath("(//input[@name='email'])[1]");
	private By password=By.xpath("//input[@name='password']");
	private By loginbtn=By.xpath("//button[text()='Login']");
	
	public void loginpageclick() {
		seleniumbase.clickByJava(registerlog);
		seleniumbase.sendKeysByJava(emailid, "lakshmisrinivasan2212@gmail.com");
		seleniumbase.sendKeysByJava(password, "Bakiya@123");
		seleniumbase.clickByJava(loginbtn);
	}
	
	private By cartbtn=By.xpath("//a[text()=' Cart']");
	private By productclick=By.xpath("//a[text()='Proceed To Checkout']");
	private By placeorderbtn=By.xpath("//a[text()='Place Order']");
	private By namecard=By.xpath("//input[@name='name_on_card']");
	private By cardnumber=By.xpath("//input[@name='card_number']");
	private By cvcbtn=By.xpath("//input[@name='cvc']");
	private By expirymonthbtn=By.xpath("//input[@name='expiry_month']");
	private By expiryyearbtn=By.xpath("//input[@name='expiry_year']");
	
	public void paymentpage() {
		seleniumbase.clickByJava(cartbtn);
		seleniumbase.clickByJava(productclick);
		seleniumbase.clickByJava(placeorderbtn);
		seleniumbase.sendKeysByJava(namecard, "Bakiya");
		seleniumbase.sendKeysByJava(cardnumber, "12345");
		seleniumbase.sendKeysByJava(cvcbtn, "517");
		seleniumbase.sendKeysByJava(expirymonthbtn, "07");
		seleniumbase.sendKeysByJava(expiryyearbtn, "2027");
		
	}
	
	private By confirmorder=By.xpath("//button[@id='submit']");
	private By downloadinvoice=By.xpath("//a[text()='Download Invoice']");
	private By logoutbtn=By.xpath("//a[text()=' Logout']");
	
	public void logoutbtn() {
		seleniumbase.clickByJava(confirmorder);
		seleniumbase.clickByJava(downloadinvoice);
		seleniumbase.clickByJava(logoutbtn);
	}
}