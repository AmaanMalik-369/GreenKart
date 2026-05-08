package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PlaceOrderPage {

	
	WebDriver driver;
	
	public PlaceOrderPage(WebDriver driver)
	{
		
		this.driver =driver;
	}
	
	
	By Place_Order_Btn = By.xpath("//button[text()='Place Order']");
	
	
	public void clickOnButton()
	{
		driver.findElement(Place_Order_Btn).click();
		
	}
}
