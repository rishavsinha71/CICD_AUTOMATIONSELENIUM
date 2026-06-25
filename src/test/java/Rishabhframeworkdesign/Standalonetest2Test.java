package Rishabhframeworkdesign;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Rishabhframeworkdesign.Testcomponent.Basetest;
import Rishabhframeworkdesign.pageobject.Cartpage;
import Rishabhframeworkdesign.pageobject.Landingpage;
import Rishabhframeworkdesign.pageobject.Orderverify;
import Rishabhframeworkdesign.pageobject.Placeorderpage;
import Rishabhframeworkdesign.pageobject.Productcatalogue;

public class Standalonetest2Test extends Basetest {

	
	String product = "ZARA COAT 3";
	@Test(dataProvider="getdata",groups={"purchase"})
	public void submitorder(String email,String password,String product) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		Landingpage landing = new Landingpage(driver);
		landing.Goto();
		landing.loginapplication(email, password);

		Productcatalogue catalogue = new Productcatalogue(driver);
		List<WebElement> products = catalogue.getproductlist();
		catalogue.addProductToCart(product);
		/*
		 * String myproduct; for(int i=0;i<products.size();i++) {
		 * myproduct=products.get(i).getText(); if(myproduct.contains(product)) {
		 * driver.findElements(By.cssSelector(".w-10")).get(i).click(); break; } }
		 */

		catalogue.gotocartpage();
		Cartpage cartpg = new Cartpage(driver);
		Boolean match = cartpg.booleanverifyproduct(product);

		// Assert.assertTrue(match);
		cartpg.checkoutpage();

		Placeorderpage placeorder = new Placeorderpage(driver);
		placeorder.entercountryname("ind");
		placeorder.selectcountry();

		placeorder.Submitbutton();

	}
	

	@Test(dependsOnMethods=("submitorder"))
	public void orderverification()
	{	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();

	Landingpage landing = new Landingpage(driver);
	landing.Goto();
	landing.loginapplication("sinharishav71@gmail.com", "PRODOTtt@1234");
		Orderverify order =new Orderverify(driver);
		order.clickonorderspage();
	String	product2="ADIDAS ORIGINAL";
	Boolean Actualorder 	=order.booleanverifyproductname(product2);
	System.out.println("Product Name = " + product2);
	System.out.println("Match Value = " + Actualorder);
	Assert.assertTrue(Actualorder);
				
	}
	@DataProvider
	public Object[][] getdata() {
		
		return new Object [][] { {"rishav45@gmail.com","PRODOTtt@1234","ZARA COAT 3"}, {"sinharishav71@gmail.com","PRODOTtt@1234","ADIDAS ORIGINAL"}};

}}
