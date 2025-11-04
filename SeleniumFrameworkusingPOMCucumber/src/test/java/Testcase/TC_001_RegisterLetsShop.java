package Testcase;

import org.testng.annotations.Test;

import Baseclass.Base;
import Pages.RegisterPage;

public class TC_001_RegisterLetsShop extends Base
{
	@Test(dataProvider = "setdata")
	public void Tc_001(String name, String lastname , String email, String number , String password ,  String conformpassowrd , String username ,String Userpassowrd ,String Country) throws InterruptedException
	{
		RegisterPage lp = new RegisterPage();
	    lp.firstname(name)
	      .lastname(lastname)
	      .email(email)
	      .phonenumber(number)
	      .Password(password)
	      .conformpassword(conformpassowrd)
	      .occupation()
	      .checkbox()
	      .Login()
	      .loginclick()
	      .useremail(username)
	      .Userpassword(Userpassowrd)
	      .RegisterButton()
	      .homepage()
	      .cart()
	      .checkout()
	      .payment(Country)
	      .placeorder();
	    
	    
	  
			   
	    
	    
		
		
	}

}
