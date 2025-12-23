package testpkg;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import basepkg.sdBaseClass;

public class sdTestClass extends sdBaseClass{
	
	@Test(priority = 1)
	public void passValuetest() throws Exception
	{
		//test = extent.createTest("passvalueTest");
		obj.setValues("standard_user", "secret_sauce");
		Thread.sleep(3000);
	}
	
	@Test(priority = 2)
	public void loginTest() throws Exception
	{
		//test = extent.createTest("loginTest");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); 
	obj.login();
	wait.until(ExpectedConditions.urlContains("inventory"));
	String expectedurl = "https://www.saucedemo.com/inventory.html";
	
	String actualurl = driver.getCurrentUrl();
	if(actualurl.equals(expectedurl))
	{
		System.out.println("Pass");
	}
	else
	{
		System.out.println("Fail");

	}
	
	}
}
