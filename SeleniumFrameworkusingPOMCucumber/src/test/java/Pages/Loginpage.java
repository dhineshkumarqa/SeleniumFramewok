package Pages;

import org.openqa.selenium.By;

import Baseclass.Base;

public class Loginpage extends Base
{
	
	public Loginpage useremail(String username)
	{
		getter().findElement(By.id("userEmail")).sendKeys(username);
		return this;
	}
	
	public Loginpage Userpassword(String Userpassword)
	{
		getter().findElement(By.id("userPassword")).sendKeys(Userpassword);
		return this;
	}
	public Homepage RegisterButton()
	{
		getter().findElement(By.id("login")).click();
		return new Homepage();
	}

}
