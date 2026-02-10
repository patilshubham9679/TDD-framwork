package facebook;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	// step 1 to declaration the Global Variable

	@FindBy(xpath = "//input[@id='email']")
	private WebElement Username;
	@FindBy(xpath = "//input[@id='pass']")
	private WebElement pwd;
	@FindBy(xpath = "//button[@name='login']")
	private WebElement login;

	// step2 to initialize the varible
	public LoginPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	// step 3 crete method or use
	public void enterUname() {
		Username.sendKeys("7276583646");

	}

	public void password() {
		pwd.sendKeys("Shubham@123");

	}

	public void loginCta() {
		login.click();
	}
}
