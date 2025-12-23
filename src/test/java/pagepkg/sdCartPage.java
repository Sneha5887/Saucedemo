package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class sdCartPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cartBtn;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement textCart;
	
	@FindBy(name="checkout")
	WebElement checkoutBtn;
	
	public sdCartPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean textVerification() throws Exception
	{
		cartBtn.click();
		Thread.sleep(2000);
		return textCart.isDisplayed();
	}
	
	public void checkout()
	{
		checkoutBtn.click();
	}
}
