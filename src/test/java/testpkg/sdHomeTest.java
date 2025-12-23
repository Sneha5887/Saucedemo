package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.sdBaseClass;

public class sdHomeTest extends sdBaseClass{
	
	@Test(priority=1)
	public void textVerificationTest() throws Exception
	{
		//test = extent.createTest("textVerificationTest");
		boolean hometext = home.textVerification();
		Assert.assertTrue(hometext, "Text is not displayed");
		Thread.sleep(3000);
	}
	
	@Test(priority=2)
	public void titleVerificationTest() throws Exception
	{
		//test = extent.createTest("titleVerificationTest");
		String homeTitle = home.titleVerification();
		Assert.assertEquals(homeTitle, "Swag Lab","Title Mismatched");
		Thread.sleep(3000);
	}
	
	@Test(priority=3)
	public void dropDownTest()
	{
		//test = extent.createTest("dropDownTest");
		home.dD("Price (low to high)");
	}
	
	@Test(priority=1)
	public void addAllProducts()
	{
		//test = extent.createTest("addAllProducts");
		home.addToCartBtn();
	}

}
