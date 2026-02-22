package Test;

import org.testng.annotations.Test;

public class Day2 {
		
	@Test(groups="sanity")
	public void ThirdTest()
		{
			System.out.println("Day2");
		}
	
		/*
		 * @AfterMethod public void AfterMethod() { System.out.println("After Method");
		 * }
		 */

	@org.testng.annotations.BeforeClass
	public void BeforeClass()
	{
		System.out.println("Before Class");
	}
}

