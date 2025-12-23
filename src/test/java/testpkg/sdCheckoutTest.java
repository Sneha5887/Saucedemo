package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.sdBaseClass;

public class sdCheckoutTest extends sdBaseClass{
	
	@Test(priority=1)
	public void textVerificationTest()
	{
		//test = extent.createTest("textVerificationTest");
		boolean checoutText = checkout.textVerification();
		Assert.assertTrue(checoutText,"Text is not displayed");
	}
	
	@Test(priority=2)
	public void passValuesTest() throws Exception
	{
		//test = extent.createTest("passValuesTest");
		checkout.passValues("Sneha", "B S", "1234");
	}
	
	@Test(priority=3)
	public void logOutTest()
	{
		//test = extent.createTest("logOutTest");
		checkout.logOut();
	}

}
