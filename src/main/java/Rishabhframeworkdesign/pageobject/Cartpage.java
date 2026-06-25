package Rishabhframeworkdesign.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Rishabhframeworkdesign.pageobjectAbstract.Abstractcomponent;

public class Cartpage extends Abstractcomponent {
	WebDriver driver;

	public Cartpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath="//ul[@style='list-style-type: none;']/li[3]/button")
WebElement CheckoutEle;

@FindBy(xpath="//div[@class='cartSection']")
private List<WebElement> cartpro;

public Boolean booleanverifyproduct(String productname) {
	Boolean match=cartpro.stream().anyMatch(pro-> pro.getText().equalsIgnoreCase(productname));
	return match;
}

public void checkoutpage() {
	CheckoutEle.click();
}
}
