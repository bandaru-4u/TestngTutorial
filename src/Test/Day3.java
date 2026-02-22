package Test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Day3{
	
	@Test
	public void WebloginCarLoan()
	{
		System.out.println("WebloginCarLoan");
	}
	
	@Test
	public void MobileCarloan()
	{
		System.out.println("MobileCarLoan");
	}

	@Test
	public void MobileSignInCarloan()
	{
		System.out.println("MobileSignInCarLoan");
	}
	
	@Test(dependsOnMethods={"MobileSignInCarloan","WebloginCarLoan"})
	public void MobileSignOutCarloan()
	{
		System.out.println("MobileSignOutCarLoan");
	}
	
	@Test(dataProvider="getData")
	public void dataprovidersample(String username, String password)
	{
		System.out.println(username);
		System.out.println(password);
	}
	
	@Test(groups="sanity")
	public void LoginApiCarLoan()
	{
		System.out.println("LoginAPICarLoan");
	}

	@BeforeTest
	public void BeforeTest() {
		System.out.println("I will execute first - Before Test Day 3");
	}
	
	@org.testng.annotations.AfterClass
	public void AfterClass()
	{
		System.out.println("After Class");
	}
	
	@DataProvider
	public Object[][] getData()
	{
	Object[][] ob=new Object[3][2];
	
	ob[0][0]="firstusername";
	ob[0][1]="firstpassword";
	
	ob[1][0]="secondusername";
	ob[1][1]="secondpassword";
	
	ob[2][0]="thirdusername";
	ob[2][1]="thirdpassword";
	
	return ob;
	}
}
