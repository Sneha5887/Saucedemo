package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class sdPageClass {
	
	WebDriver driver;
	
	@FindBy(name="user-name")
	WebElement sdUsername;
	
	@FindBy(name="password")
	WebElement sdPaswd;
	
	@FindBy(name="login-button")
	WebElement sdLogin;
	
	public sdPageClass(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String Un, String paswd)
	{
		sdUsername.sendKeys(Un);
		sdPaswd.sendKeys(paswd);
	}
	
	public void login()
	{
		sdLogin.click();
	}

}
