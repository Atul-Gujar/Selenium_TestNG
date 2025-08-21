package selenium_not_part_of_package;

import org.checkerframework.checker.units.qual.Temperature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations_In_Testng {
	
	@BeforeSuite()
	public void before_suite()
	{
		System.out.println("before suite is executed");
	}
	
	@AfterSuite()
	public void after_suite()
	{
		System.out.println("after suite is executed");
	}

	@BeforeTest()
	public void before_test()
	{
		System.out.println("before test is executed");
	}
	
	@AfterTest()
	public void after_test()
	{
		System.out.println("after test is executed");
	}
	
	@BeforeClass()
	public void before_class()
	{
		System.out.println("before class is executed");
	}
	
	@AfterClass()
	public void after_class()
	{
		System.out.println("after class is executed");
	}
	

	@BeforeMethod()
	public void before_method()
	{
		System.out.println("before method is executed");
	}
	
	@AfterMethod()
	public void after_method()
	{
		System.out.println("after method is executed");
	}
	
	@Test
	public void test_method1()
	{
		System.out.println("test method1 is executed");
	}
	
	@Test
	public void test_method2()
	{
		System.out.println("test method2 is executed");
	}
}
