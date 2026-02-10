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

public class TestNG1 {

	@BeforeSuite
	public void beforeSuit() {
		System.out.println("beforeSuit running from testng1");
	}

	@BeforeTest
	public void beforetest() {
		System.out.println("Before test running from testng1");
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
	public void test1() {
		System.out.println("Test1  running From TestNG1");
	}

	@Test
	public void test2() {
		System.out.println("Test2  running From TestNG1");
	}

	@Test
	public void test3() {
		System.out.println("Test3  running From TestNG1");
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
		System.out.println("After test running from testng1");
	}

	@AfterSuite
	public void AfterSuite() {
		System.out.println("AfterSuite running from testng1");
	}

}
