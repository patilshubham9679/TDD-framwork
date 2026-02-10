package testing;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import facebook.LoginPage;

public class FbTestClass { // testclassed depend upon testcases, for ex multiple testcases multiple
							// testclasses, one testcase one test class
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");

//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("user-data-dir=/path/to/your/custom/profile");
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		LoginPage login = new LoginPage(driver);
		login.enterUname();
		login.password();
		login.loginCta();

	}

}
