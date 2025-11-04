package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Baseclass.Base;

public class PaymentPage extends Base
{
	public PaymentPage payment(String Country)
	{
		getter().findElement(By.xpath("//input[contains(@placeholder, 'Select Country')]")).click();
		getter().findElement(By.xpath("//input[contains(@placeholder, 'Select Country')]")).sendKeys(Country);
		WebDriverWait  wait = new WebDriverWait(getter(), Duration.ofSeconds(10));
		WebElement India = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='form-group']//input//following::i[2]")));
		India.click();
		return this;
		
	}
	
	public PaymentPage placeorder()
	{
		getter().findElement(By.xpath("//a[text()='Place Order ']")).click();
		String order = getter().findElement(By.xpath("//h1[text()=' Thankyou for the order. ']")).getText();
		System.out.println(order);
		Assert.assertEquals(order, "Thankyou for the order.");
		return this;
	}

}
