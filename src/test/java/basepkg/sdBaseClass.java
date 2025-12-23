package basepkg;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.sdCartPage;
import pagepkg.sdCheckoutPage;
import pagepkg.sdHomePage;
import pagepkg.sdPageClass;

public class sdBaseClass {
	
	public static WebDriver driver;
	public static sdPageClass obj;
	public static sdHomePage home;
	public static sdCartPage cart;
	public static sdCheckoutPage checkout;
	
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	
	@BeforeTest
	public void setUp()
	{
		reporter = new ExtentSparkReporter("./Reports/myreport.html");
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("OS", "Windows10");
		extent.setSystemInfo("testername", "Sneha");
		extent.setSystemInfo("Browsername", "Chrome");
		
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@BeforeMethod
	public void bfrmthd(Method method)
	{
		test = extent.createTest(method.getName()); 
		
		obj = new sdPageClass(driver);
		home = new sdHomePage(driver);
		cart = new sdCartPage(driver);
		checkout = new sdCheckoutPage(driver);
	}
	
	@AfterMethod
	public void browserclose(ITestResult result) throws Exception 
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case failed is "+result.getName());
			test.log(Status.FAIL, "test case failed is "+result.getThrowable());
			
			String screenshotpath = screenshotMethod(driver,result.getName());
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is "+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is "+result.getName());
		}
		
	}
	
	private String screenshotMethod(WebDriver driver, String screenshotname) throws IOException {
		
		File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination = "./Screenshot/"+screenshotname +".jpeg";
		FileHandler.copy(src, new File(destination));
				return destination;
	}

	@AfterTest
	public void tearDown()
	{
		extent.flush();

	}
}
