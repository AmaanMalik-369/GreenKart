package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.remote.RemoteWebDriver;

public class ChooseCountryPage {
	
	WebDriver driver;
	
	public ChooseCountryPage(WebDriver driver)
	{
		this.driver = driver;
	}
	By country_name = By.xpath("//option[@value='India']");
	By Proceed = By.xpath("//button[text()='Proceed']");
	By checkbox = By.xpath("//input[@type='checkbox']");


	public void selectCountry()
{
	driver.findElement(country_name).click();
}

	public void clickCheckbox()
{
	driver.findElement(checkbox).click();
}

	public void clickProceed()
{
	driver.findElement(Proceed).click();

}
}

