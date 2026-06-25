package Rishabhframeworkdesign;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Rishabhframeworkdesign.Testcomponent.Basetest;
import Rishabhframeworkdesign.pageobject.Cartpage;
import Rishabhframeworkdesign.pageobject.Landingpage;
import Rishabhframeworkdesign.pageobject.Orderverify;
import Rishabhframeworkdesign.pageobject.Placeorderpage;
import Rishabhframeworkdesign.pageobject.Productcatalogue;

public class Standalonetest2Test2withhasmap extends Basetest {
	String product = "ZARA COAT 3";
	@Test(dataProvider="getdata",groups={"purchase"})
	public void submitorder(HashMap<String,String> input) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		Landingpage landing = new Landingpage(driver);
		landing.Goto();
		landing.loginapplication(input.get("email"), input.get("password"));

		Productcatalogue catalogue = new Productcatalogue(driver);
		List<WebElement> products = catalogue.getproductlist();
		catalogue.addProductToCart(input.get("product"));
		/*
		 * String myproduct; for(int i=0;i<products.size();i++) {
		 * myproduct=products.get(i).getText(); if(myproduct.contains(product)) {
		 * driver.findElements(By.cssSelector(".w-10")).get(i).click(); break; } }
		 */

		catalogue.gotocartpage();
		Cartpage cartpg = new Cartpage(driver);
		Boolean match = cartpg.booleanverifyproduct(input.get("product"));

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
	Boolean Actualorder 	=order.booleanverifyproductname(product);
	Assert.assertTrue(Actualorder);
				
	}
	@DataProvider
	public Object[][] getdata() throws IOException {
	/*	HashMap<String,String> map =new HashMap<String,String>();
		map.put("email", "rishav45@gmail.com");
		map.put("password", "PRODOTtt@1234");
		map.put("product", "ZARA COAT 3");
		HashMap<String,String> map1 =new HashMap<String,String>();
		map1.put("email", "sinharishav71@gmail.com");
		map1.put("password", "PRODOTtt@1234");
		map1.put("product", "ADIDAS ORIGINAL");
		*/
		List<HashMap<String, String>> data =getjsondatatomap("G:\\Seleniumframworkdesign\\src\\test\\java\\Rishabhframworkddesigndata\\purchaseorder.Json");
		data.get(0);
		
		
		return new Object [][] { {data.get(0)},{data.get(1)}

};}}
