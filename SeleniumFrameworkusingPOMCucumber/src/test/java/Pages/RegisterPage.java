package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Baseclass.Base;

public class RegisterPage extends Base
{
	public RegisterPage firstname(String name)
	{
		getter().findElement(By.id("firstName")).sendKeys(name);
		return this;
	}
	
	public RegisterPage lastname(String lastname)
	{
		getter().findElement(By.id("lastName")).sendKeys(lastname);
		return this;
	}
	
	public RegisterPage email(String email)
	{
		getter().findElement(By.id("userEmail")).sendKeys(email);
		return this;
	}
	
	public RegisterPage phonenumber(String number)
	{
		getter().findElement(By.id("userMobile")).sendKeys(number);
		return this;
	}
	
	public RegisterPage occupation()
	{
		WebElement occupation = getter().findElement(By.xpath("//label[text()='Occupation']/following-sibling::select"));
		Select sc = new Select(occupation);
		sc.selectByVisibleText("Engineer");
		return this;
		
	}
	
	public RegisterPage gender()
	{
		getter().findElement(By.xpath("//span[text()='Male']")).click();
		return this;
	}
	
	public RegisterPage Password(String password)
	{
		getter().findElement(By.id("userPassword")).sendKeys(password);
		return this;
	}
	
	public RegisterPage conformpassword(String conformpassowrd)
	{
		getter().findElement(By.id("confirmPassword")).sendKeys(conformpassowrd);
		return this;
	}
	
	public RegisterPage checkbox()
	{
		getter().findElement(By.xpath("//input[@type='checkbox']")).click();
		return this;
	}
	
	public RegisterPage Login()
	{
		getter().findElement(By.id("login")).click();
		return this;
	}
	
	public Loginpage loginclick()
	{
		getter().findElement(By.xpath("//button[text()='Login']")).click();
		return new Loginpage();
	}
	
}
