package testing;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGChceking {

	@BeforeClass

	public void beforeclass() {

		System.out.println("Before class running");
	}

	@BeforeMethod

	public void beforeMethod() {

		System.out.println("Before Method running");
	}

	@Test

	public void test() {

		System.out.println("Test running");
	}

}
