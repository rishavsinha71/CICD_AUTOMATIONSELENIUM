package Rishabhframeworkdesign;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Rishabhframeworkdesign.Testcomponent.Basetest;
import Rishabhframeworkdesign.Testcomponent.Retry;
import Rishabhframeworkdesign.pageobject.Cartpage;
import Rishabhframeworkdesign.pageobject.Landingpage;
import Rishabhframeworkdesign.pageobject.Productcatalogue;

public class ErrorValidations {

	public WebDriver driver;

	@Test(groups = { "error" }, retryAnalyzer = Retry.class)
	public void ErrorValidation() {

		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Landingpage landing = new Landingpage(driver);
		landing.Goto();

		landing.loginapplication("sinha@gmail.com", "1234");

		Assert.assertEquals("Incorrect email or password.", landing.geterrormessage());
	}

	

}
