package Test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public class Day1 {
	
@Test
	public void FirstTest()
	{
		System.out.println("FirstTest");
	}
	
	@Test
	public void SecondTest()
	{
		System.out.println("SecondTest");
	}

	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("Before Method in class 1");
	}
	
	
	@AfterTest
	public void afterTest() {
		System.out.println("After Test in Class 1");
	}
	
	/*
	 * @AfterSuite public void AfterSuite() {
	 * System.out.println("I will execute aftr suite"); }
	 */
}
