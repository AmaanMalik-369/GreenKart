package com.aman.automation.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	
	WebDriver driver;
	
 HomePage(WebDriver driver)
{
this.driver = driver;	
}

 //Locators
 By Veg1 = By.xpath("//div[@class='product'][1]//button[text()='ADD TO CART']");
 By Cart_Img = By.xpath("//img[@alt='Cart']");
 By Checkout = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
 

//Methods
 void clickAddCart()
{
    driver.findElement(Veg1).click();

}

 void clickCartImg()
{
    driver.findElement(Cart_Img).click();

}
  void checkout()
 
{
    driver.findElement(Checkout).click();

}
}
