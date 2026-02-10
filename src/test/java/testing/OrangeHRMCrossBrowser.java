package testing;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import orangeHRM.AssignLeaves;
import orangeHRM.Dashboard;
import orangeHRM.HrmLogOut;
import orangeHRM.LoginPageDemo;
import orangeHRM.Timesheet;

public class OrangeHRMCrossBrowser {

	WebDriver driver;
	LoginPageDemo loginpagedemo;
	Dashboard dashboard;
	HrmLogOut hrmlogout;
	AssignLeaves assignleaves;
	Timesheet timesheet;

	@Parameters("browser")

	@BeforeTest
	public void openbrowser(String browsername) {
		System.out.println(browsername);

		if (browsername.equals("Chrome")) {

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-notifications");
			driver = new ChromeDriver(options); // use driver bcz of globaly declare webdriber driver;

		}

		if (browsername.equals("Firefox")) {

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-notifications");
			driver = new FirefoxDriver(); // use driver bcz of globaly declare webdriber driver;

		}

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}

	@BeforeClass

	public void createobject() {
		loginpagedemo = new LoginPageDemo(driver);
		dashboard = new Dashboard(driver);
        hrmlogout = new HrmLogOut(driver);
		assignleaves = new AssignLeaves(driver);
		timesheet = new Timesheet(driver);

	}

	@BeforeMethod
	public void loginapp() {
		System.out.println("BeforeMethod");

		loginpagedemo.enterUsename(); // logindemo use bc globally declare LoginPageDemo loginpagedemo;
		loginpagedemo.enterpwd();
		loginpagedemo.ClickLoginCTA();

	}

	@Test
	public void Test1() {
		System.out.println("Test1");
		dashboard.pendingSelfReviw();

		String url = driver.getCurrentUrl();// Actual
		if (url.equals("https://opensource-demo.orangehrmlive.com/web/index.php/performance/myPerformanceReview")) {
			System.out.println("Test Case Pass");
		} else {
			System.out.println("Test Case Fail");
		}
	}

	@Test
	public void Test2() {
		System.out.println("Test2");
		dashboard.pendingSelfReviw();

		String url = driver.getCurrentUrl();// Actual
		if (url.equals("https://opensource-demo.orangehrmlive.com/web/index.php/leave/assignLeave")) {
			System.out.println("Test Case Pass");
		} else {
			System.out.println("Test Case Fail");
		}
	}

	@Test
	public void Test3() {
		System.out.println("Test3");
		dashboard.pendingSelfReviw();

		String url = driver.getCurrentUrl();// Actual
		if (url.equals("https://opensource-demo.orangehrmlive.com/web/index.php/time/viewEmployeeTimesheet")) {
			System.out.println("Test Case Pass");
		} else {
			System.out.println("Test Case Fail");
		}
	}

	@AfterMethod
	public void logoutmethod() {
		System.out.println("After Method");
		hrmlogout.clickonUserNameHeade();
		hrmlogout.clickonLogoutCTA();

	}

	@AfterClass
	public void afterclass() {
		loginpagedemo =null;
		dashboard =null;
        hrmlogout = null;
		assignleaves = null;
		timesheet = null;
		System.out.println("After class");
		
	}
	
	@AfterTest
	public void aftertest() {
		driver.close();
		System.gc();
		
	}

}
