package pagepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class sdHomePage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[1]/div[2]/div")
	WebElement homeText;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement dropDown;
	
	@FindBy(xpath="//button[contains(@class,\"btn btn_primary btn_small btn_inventory \")]")
	List<WebElement> addtoCart;
	
	public sdHomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean textVerification()
	{
		return homeText.isDisplayed();
	}
	
	public String titleVerification()
	{
		return driver.getTitle();
		
	}
	
	public void dD(String dropDownText)
	{
		Select dropdown = new Select(dropDown);
		dropdown.selectByVisibleText(dropDownText);
		
	}
	
	public void addToCartBtn()
	{
		for(WebElement btn : addtoCart)
		{
			btn.click();
		}
		// validate cart count
		String cartCount =
		        driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a/span")).getText();

		System.out.println("Cart badge shows: " + cartCount);
	}

}
