package com.aman.automation.greenkart;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HomePageTest {

	WebDriver driver;
	
	@BeforeTest
	void Setup()
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	@Test
	void checkout()
	{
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

		ChooseCountry cc = new ChooseCountry(driver);
		cc.selectCountry();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		cc.clickCheckbox();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		cc.clickProceed();	
	}
}
