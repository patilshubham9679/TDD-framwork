package testing;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGKeywords {

	// note= default priority is o and the testng keywords are accpet negative no.
	// also so thats why the is anyting not present then give the no. o is indexing

	// (invocationCount = 2)= when execute n times of test then this method is use||
	// same cases multiple time use then this keyword is used

	// (dependsOnMethods = "test5") this keyword is used for corelated with other
	// test case an the st test exceuted as per given dependent test like depndson
	// =test4 then 1st execute test 4 and fater that the method calling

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
		System.out.println("Test1 running");
			
	}

	@Test // (priority = 1)
	public void test2() {
		System.out.println("Test2 running");
	}

	@Test // (invocationCount = 2)
	public void test3() {
		System.out.println("Test3 running");
	}

	@Test//(timeOut = 1000)
	public void test4() throws InterruptedException {

		System.out.println("Test4 running");
		Thread.sleep(2000);
		System.out.println("Test4 running time consuming");
	}

	@Test // (enabled = false)
	public void test5() {
		System.out.println("Test5 running");
	}

	@AfterMethod

	public void aftermethod() {

		System.out.println("after Method running");
	}

	@AfterClass

	public void afterclass() {

		System.out.println("after class running");
	}

}
