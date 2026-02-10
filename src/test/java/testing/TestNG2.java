package testing;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG2 {

	@BeforeSuite
	public void beforeSuit() {
		System.out.println("beforeSuit running from testng2");
	}

	@BeforeTest
	public void beforetest() {
		System.out.println("Before test running from testng2");
	}

	@BeforeClass

	public void beforeclass() {

		System.out.println("Before class running");
	}

	@BeforeMethod

	public void beforeMethod() {

		System.out.println("Before Method running");
	}

	@Test
	public void testA() {
		System.out.println("Test A running From TestNG2");
	}

	@Test
	public void testB() {
		System.out.println("Test B running From TestNG2");
	}

	@Test
	public void testC() {
		System.out.println("Test C running From TestNG2");
	}

	@AfterMethod

	public void aftermethod() {

		System.out.println("after Method running");
	}

	@AfterClass

	public void afterclass() {

		System.out.println("after class running");

	}

	@AfterTest
	public void Aftertest() {
		System.out.println("After test running from testng2");
	}

	@AfterSuite
	public void AfterSuite() {
		System.out.println("AfterSuite running from testng2");
	}

}
