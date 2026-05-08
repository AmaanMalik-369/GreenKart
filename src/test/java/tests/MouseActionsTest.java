package tests;
import base.BaseTest;
import pages.HomePage;
import org.testng.annotations.Test;

public class MouseActionsTest extends BaseTest {
	

	
	@Test
	void scrollPage()
	{
	HomePage hp = new HomePage(driver);
	//hp.scroll();
	//hp.scrollMultipleTimes(2);
	hp.scrollSpecEle();
	}
	
	
}

