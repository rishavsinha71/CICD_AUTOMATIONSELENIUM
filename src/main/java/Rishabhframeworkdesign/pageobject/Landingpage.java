package Rishabhframeworkdesign.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Rishabhframeworkdesign.pageobjectAbstract.Abstractcomponent;

public class Landingpage extends Abstractcomponent {
	WebDriver driver;

	public Landingpage(WebDriver  driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	//WebElement useremail=	driver.findElement(By.id("userEmail"));
	@FindBy(id="userEmail")
	WebElement Useremail;

	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errormessage;
	//.ng-tns-c4-7.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
	
	
	public void loginapplication(String username,String Password) {
		Useremail.sendKeys(username);
		password.sendKeys(Password);
		submit.click();
	}
	
	public String geterrormessage() {
		waitforwebelementtoappear(errormessage);
		 return errormessage.getText();
	}
	public void Goto() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	
}
	