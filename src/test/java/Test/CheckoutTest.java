package Test;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.CartPage;
import base.CheckoutCompletePage;
import base.CheckoutPage;
import base.LoginPage;
import base.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test

    public void verifyOrderPlacement(){
   
        LoginPage login=new LoginPage(driver);
        login.login("standard_user","secret_sauce");

        ProductsPage product=new ProductsPage(driver);
        product.addBackpack();
        product.openCart();

        CartPage cart=new CartPage(driver);
        cart.checkout();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        CheckoutPage checkout=new CheckoutPage(driver);
        checkout.checkout("Aasi","G","600001");

        CheckoutCompletePage complete=new CheckoutCompletePage(driver);
        Assert.assertEquals(complete.getMessage(),"Thank you for your order!");

    }

}