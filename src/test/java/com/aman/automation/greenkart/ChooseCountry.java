package com.aman.automation.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.remote.RemoteWebDriver;

public class ChooseCountry {
	
	WebDriver driver;
	
	ChooseCountry(WebDriver driver)
	{
		this.driver = driver;
	}
	By country_name = By.xpath("//option[@value='India']");
	By Proceed = By.xpath("//button[text()='Proceed']");
	By checkbox = By.xpath("//input[@type='checkbox']");


void selectCountry()
{
	driver.findElement(country_name).click();
}

void clickCheckbox()
{
	driver.findElement(checkbox).click();
}

void clickProceed()
{
	driver.findElement(Proceed).click();

}
}

