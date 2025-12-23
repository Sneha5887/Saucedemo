package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.sdBaseClass;

public class sdCartTest extends sdBaseClass{
	
	@Test(priority=1)
	public void textVerificationTest() throws Exception
	{
		//test = extent.createTest("textVerificationTest");
		boolean cartText = cart.textVerification();
		Assert.assertTrue(cartText,"Text is not displayed");
	}
	
	@Test(priority=2)
	public void checkoutTest()
	{
		//test = extent.createTest("checkoutTest");
		cart.checkout();
	}

}
