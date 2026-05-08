package tests;

import java.time.Duration;
import pages.HomePage;  
import pages.PlaceOrderPage;  
import pages.ChooseCountryPage;  
import org.testng.annotations.Test;

import base.BaseTest;

public class OrderPlacedTest extends BaseTest {

	
	@Test
	void checkout()
	{
		//For adding to cart
		HomePage hp = new HomePage(driver);
		hp.clickAddCart();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		hp.clickCartImg();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		hp.checkout();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		PlaceOrderPage Pop = new PlaceOrderPage(driver);
		Pop.clickOnButton();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		ChooseCountryPage cc = new ChooseCountryPage(driver);
		cc.selectCountry();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		cc.clickCheckbox();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		cc.clickProceed();	
	}
}
