package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

    WebDriver driver;

    @FindBy(id="first-name")
    WebElement firstName;

    @FindBy(id="last-name")
    WebElement lastName;

    @FindBy(id="postal-code")
    WebElement postal;

    @FindBy(id="continue")
    WebElement continueBtn;

    @FindBy(id="finish")
    WebElement finishBtn;

    public CheckoutPage(WebDriver driver){

        this.driver=driver;

        PageFactory.initElements(driver,this);

    }

    public void checkout(String f,String l,String p){

        firstName.sendKeys(f);

        lastName.sendKeys(l);

        postal.sendKeys(p);

        continueBtn.click();

        finishBtn.click();

    }

}