package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {

	    WebDriver driver;

	    @FindBy(id="add-to-cart-sauce-labs-backpack")
	    WebElement backpack;

	    @FindBy(className="shopping_cart_link")
	    WebElement cart;

	    public ProductsPage(WebDriver driver){

	        this.driver=driver;

	        PageFactory.initElements(driver,this);

	    }

	    public void addBackpack(){

	        backpack.click();

	    }

	    public void openCart(){

	        cart.click();

	    }

	
}
