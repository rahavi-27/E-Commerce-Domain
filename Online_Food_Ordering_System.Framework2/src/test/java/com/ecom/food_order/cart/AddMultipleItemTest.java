package com.ecom.food_order.cart;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.ecom.food_order.baseclass.baseClass;
import com.online_food_ordering_system.ecom.ojectrepository.Homepage;
import com.online_food_ordering_system.ecom.ojectrepository.NorthStreetpage;

public class AddMultipleItemTest extends baseClass{
	@Test
	public void add_MultipleItem() throws Throwable {
		wLib.waitForPageLoad(driver);
		Homepage hp = new Homepage(driver);
		wLib.scrollByAmount(driver,hp.getGamberonidishLink());
		hp.getLobsterdishLink().click();
		Reporter.log(null, false);
		
		NorthStreetpage np = new NorthStreetpage(driver);
		wLib.scrollByAmount(driver,np.getStuffedAddToCart());
		Reporter.log(null, false);
		String qty = elib.getdatafromexcel("food", 1, 1);
		np.getQtyLobsterField().clear();
		Reporter.log(null, false);
		np.getQtyLobsterField().sendKeys(qty);
		Reporter.log(null, false);
		wLib.scrollByAmount(driver,np.getLobsterAddToCart());
		np.getLobsterAddToCart().click();
		Reporter.log(null, false);
		wLib.scrollByAmount(driver, np.getStuffedAddToCart());
	    String actQty=np.getActualquan().getText();
		System.out.println("Actual Quantity added"+actQty);
		Assert.assertEquals(actQty,qty);
		
	   }
	}
