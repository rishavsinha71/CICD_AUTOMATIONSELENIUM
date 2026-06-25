package Rishabhframeworkdesign.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Rishabhframeworkdesign.pageobjectAbstract.Abstractcomponent;

public class Productcatalogue extends Abstractcomponent {
	WebDriver driver;
   

	public Productcatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// List<WebElement> products = driver.findElements(By.cssSelector("div.mb-3"));
	@FindBy(css = "div.mb-3")
	List<WebElement> products;
	By locator = By.cssSelector("div.mb-3");// just to send locators to the function defined in abstract class
	By addtocart = By.cssSelector(".card-body button:last-of-type");
	@FindBy(css=".ng-animating")
WebElement spiiner;
	By toastmessage=By.id("toast-container");

	public List<WebElement> getproductlist() {
		waitforelementtoappear(locator);
		return products; // returns @FindBy(css="div.mb-3") List<WebElement> products; which was
							// initialized earlier by PageFactory.

	}

	public WebElement getProductbyName(String productname) {
		WebElement prod = products.stream()
				.filter(pr -> pr.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst()
				.orElse(null);
		return prod;

	}

	public void addProductToCart(String productname) {

		WebElement prod = getProductbyName(productname);
		
		WebElement addToCartButton = prod.findElement(addtocart);
		

		waitForElementToBeClickable(addToCartButton);

		addToCartButton.click();
		waitforelementtoappear(toastmessage);
		waitforelementtToDisappear(spiiner);

	}

}
