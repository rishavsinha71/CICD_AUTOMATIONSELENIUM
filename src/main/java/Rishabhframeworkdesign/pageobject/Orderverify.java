package Rishabhframeworkdesign.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Rishabhframeworkdesign.pageobjectAbstract.Abstractcomponent;

public class Orderverify extends Abstractcomponent {
	WebDriver driver;

	public Orderverify(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// List<WebElement> products = driver.findElements(By.cssSelector("div.mb-3"));

	@FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
	WebElement orderpage;
	
	@FindBy(xpath="//tr/td[2]")
	List<WebElement> orderslist;
	

	public void clickonorderspage() {
		orderpage.click();
		

	}
	public Boolean booleanverifyproductname(String productname) {
		Boolean match=orderslist.stream().anyMatch(pro-> pro.getText().equalsIgnoreCase(productname));
		//System.out.println(orderslist.stream().filter(pro-> pro.getText().equalsIgnoreCase(productname)));
		return match;
	}

}
