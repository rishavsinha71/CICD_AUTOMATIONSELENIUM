package Rishabhframeworkdesign.pageobjectAbstract;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Abstractcomponent {

	WebDriver driver;
	protected WebDriverWait wait;

	public Abstractcomponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
	}

	@FindBy(css = "button[routerlink='/dashboard/cart']")
	WebElement cartheader;

	public void waitforelementtoappear(By findby) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	public void waitforwebelementtoappear(WebElement find) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(find));
	}
	public void waitForElementToBeClickable(WebElement element) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		

	    ((FluentWait<WebDriver>) wait).until(
	        ExpectedConditions.elementToBeClickable(element)
	    );
	}

	public void waitforelementtToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	public void gotocartpage() {
		cartheader.click();
	}
}
