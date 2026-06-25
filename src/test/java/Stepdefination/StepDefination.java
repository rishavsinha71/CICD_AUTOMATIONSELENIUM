package Stepdefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Rishabhframeworkdesign.pageobject.Cartpage;
import Rishabhframeworkdesign.pageobject.Landingpage;
import Rishabhframeworkdesign.pageobject.Placeorderpage;
import Rishabhframeworkdesign.pageobject.Productcatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefination {

    Landingpage landing;
    Productcatalogue catalogue;
    WebDriver driver;
   
    

    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_Page() {

        driver = new ChromeDriver();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();

        landing = new Landingpage(driver);
        landing.Goto();
    }

    @Given("^Logged in with Username (.+) and password (.+)$")
    public void logged_in_with_username_and_password(
            String username,
            String password) {

        landing.loginapplication(username, password);
    }

    @When("^I add product (.+) to cart$")
    public void i_add_product_to_cart(String product) {

        catalogue = new Productcatalogue(driver);

        catalogue.addProductToCart(product);
    }
    @And("^Checkout (.+) and submit the order$")
    public void checkout_and_submit_the_order(String product) {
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
    @Then("Confirmation is displayed")
    public void confirmation_is_displayed()
    {
        System.out.println("Confirmation displayed");
    }
    @Then("ErrorConfirmation is displayed")
    public void ErrorConfirmation_is_displayed()
    {
        System.out.println("ErrorConfirmation displayed");
    }
}

