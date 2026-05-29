package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;


public class HomePage {
	
	WebDriver driver;
    SoftAssert softAssert;
    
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
 public void testPageTitle() {
     // Hard assertion: test will stop if this fails
     String actualTitle = driver.getTitle();
     System.out.println(actualTitle);
     String expectedTitle = "GreenKart - veg and fruits kart"; // adjust to your site’s title
     Assert.assertEquals(actualTitle, expectedTitle, "Page title match!");
 }
 
 public void testPageTitleSA()
 {
 softAssert = new SoftAssert();
 softAssert.assertEquals(driver.getTitle(), "GreenKart - veg and fruits kart");
 softAssert.assertAll(); 
 }
 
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

