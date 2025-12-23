package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class sdCheckoutPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement checkoutText;
	
	@FindBy(name="firstName")
	WebElement firstname;
	
	@FindBy(name="lastName")
	WebElement lastname;
	
	@FindBy(name="postalCode")
	WebElement postalCode;
	
	@FindBy(name="continue")
	WebElement continueBtn;
	
	@FindBy(name="finish")
	WebElement finishBtn;
	
	@FindBy(name="back-to-products")
	WebElement backHome;
	
	@FindBy(id="react-burger-menu-btn")
	WebElement hamBurger;
	
	@FindBy(id="logout_sidebar_link")
	WebElement logoutBtn;
	
	public sdCheckoutPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean textVerification()
	{
		return checkoutText.isDisplayed();
	}
	
	public void passValues(String fn, String ln, String pCode) throws Exception
	{
		firstname.sendKeys(fn);
		lastname.sendKeys(ln);
		postalCode.sendKeys(pCode);
		Thread.sleep(3000);
		continueBtn.click();
		Thread.sleep(3000);
		finishBtn.click();
		Thread.sleep(3000);
		backHome.click();
	}
	
	public void logOut()
	{
		hamBurger.click();
		logoutBtn.click();
	}
}
