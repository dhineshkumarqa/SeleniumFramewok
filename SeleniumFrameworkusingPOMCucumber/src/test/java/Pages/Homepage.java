package Pages;

import org.openqa.selenium.By;

import Baseclass.Base;

public class Homepage extends Base
{
	public CartPage homepage()
	{
		getter().findElement(By.xpath("//div[@class='container']//div[1]//div[1]//div[1]//button[2]")).click();
		return new CartPage();
		
	}

}
