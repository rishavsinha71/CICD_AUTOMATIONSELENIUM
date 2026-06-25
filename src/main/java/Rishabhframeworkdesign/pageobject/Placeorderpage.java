package Rishabhframeworkdesign.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Rishabhframeworkdesign.pageobjectAbstract.Abstractcomponent;

public class Placeorderpage extends Abstractcomponent {

    WebDriver driver;

    public Placeorderpage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='form-group']/input")
    WebElement countrydeatils;

    @FindBy(xpath = "//button[contains(@class,'ta-item')]")
    WebElement Selectcountry;

    @FindBy(xpath = "//a[@class='btnn action__submit ng-star-inserted']")
    WebElement Submit;

    By countryResults = By.cssSelector(".ta-results");

    public void entercountryname(String countryname) {

        waitForElementToBeClickable(countrydeatils);

        countrydeatils.sendKeys(countryname);
    }

    public void selectcountry() {

        waitforelementtoappear(countryResults);

        waitForElementToBeClickable(Selectcountry);

        Selectcountry.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(countryResults));
    }

    public void Submitbutton() {

        waitForElementToBeClickable(Submit);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", Submit);

        Submit.click();
    }
}