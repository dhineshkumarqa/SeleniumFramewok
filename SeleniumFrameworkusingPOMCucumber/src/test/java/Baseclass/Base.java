package Baseclass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import Utils.DataFolder;


public class Base 
{
	//public static WebDriver driver;
	private static final ThreadLocal<WebDriver> Edriver = new ThreadLocal<WebDriver>();
	
	public void setter()
	{
		Edriver.set(new ChromeDriver());
	}
	
	public WebDriver getter()
	{
		WebDriver driver = Edriver.get();
		return driver;
	}
	
	@BeforeMethod
	public void precondition()
	{
		//driver = new ChromeDriver();
		setter();
		getter().get("https://rahulshettyacademy.com/client/#/auth/register");
		getter().manage().window().maximize();
		getter().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@AfterMethod
	public void postcondition()
	{
		//getter().close();
	}
	
	@DataProvider
	public String[][] setdata() throws IOException
	{
		DataFolder val = new DataFolder();
		return val.getdata();
		
  	}

}
