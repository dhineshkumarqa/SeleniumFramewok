package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import Baseclass.Base;

public class CartPage extends Base
{
   public CartPage cart() throws InterruptedException
   {
	   Thread.sleep(10);
	   JavascriptExecutor js = (JavascriptExecutor) getter();
	   WebElement element = getter().findElement(By.xpath("//button[@class='btn btn-custom']//i[@class='fa fa-shopping-cart']"));
	   js.executeScript("arguments[0].click()", element);	   
	   return this;
   }
   
   public PaymentPage checkout()
   {
	   getter().findElement(By.xpath("//button[text()='Checkout']")).click();
	   return new PaymentPage();
   }
}
