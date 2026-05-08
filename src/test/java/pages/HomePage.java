package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HomePage {
	
	WebDriver driver;
	
 public HomePage (WebDriver driver)
{
this.driver = driver;	
}

 //Locators
 By Veg1 = By.xpath("//div[@class='product'][1]//button[text()='ADD TO CART']");
 By Cart_Img = By.xpath("//img[@alt='Cart']");
 By Checkout = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
 By Veg30 = By.xpath("//div[@class='product'][30]//button[@type='button']");

//Methods
 public void clickAddCart()
{
    driver.findElement(Veg1).click();
}


 public void clickCartImg()
{
    driver.findElement(Cart_Img).click();
}

 public void checkout()
{
    driver.findElement(Checkout).click();
}
 
public void scroll()
{
	Actions actions = new Actions(driver);
	actions.sendKeys(Keys.PAGE_DOWN).perform();
}

public void scrollMultipleTimes(int times) {
    Actions actions = new Actions(driver);
    for (int i = 0; i <= times; i++) {
        actions.sendKeys(Keys.PAGE_DOWN).perform();
    }
   }
    
 public void scrollSpecEle()
 {
    WebElement element = driver.findElement(Veg30);
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
}
}

