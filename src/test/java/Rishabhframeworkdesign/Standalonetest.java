package Rishabhframeworkdesign;

import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Rishabhframeworkdesign.pageobject.Landingpage;

public class Standalonetest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String product = "ZARA COAT 3";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		Landingpage landing=new Landingpage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("sinharishav71@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("PRODOTtt@1234");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector("div.mb-3"));
		WebElement prod = products.stream()
				.filter(pr -> pr.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst()
				.orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		/*
		 * String myproduct;
		 * for(int i=0;i<products.size();i++) {
		 * myproduct=products.get(i).getText(); if(myproduct.contains(product)) {
		 * driver.findElements(By.cssSelector(".w-10")).get(i).click(); break; } }
		 */
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();
		List<WebElement> cartpro=driver.findElements(By.xpath("//div[@class='cartSection']"));
		boolean match =cartpro.stream().anyMatch(pro-> pro.getText().equalsIgnoreCase(product));
	//	Assert.assertTrue(match);
		driver.findElement(By.xpath("//ul[@style='list-style-type: none;']/li[3]/button")).click();
		driver.findElement(By.xpath("//div[@class='form-group']/input")).sendKeys("ind");
		driver.findElement(By.xpath("//section[@class='ta-results list-group ng-star-inserted']/button[2]")).click();
		
		driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();
		
		

	}

}
