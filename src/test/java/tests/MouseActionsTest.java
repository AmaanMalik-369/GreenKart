package tests;
import base.BaseTest;
import pages.HomePage;
import org.testng.annotations.Test;

public class MouseActionsTest extends BaseTest {
	
	HomePage hp = new HomePage(driver);
	
	@Test
	void scrollPage()
	{
	//hp.scroll();
	//hp.scrollMultipleTimes(2);
	//hp.scrollSpecEle();
	
	}
	
	void GameTitle ()
	{
		//hp.testPageTitle();
		hp.testPageTitleSA();
}
}
