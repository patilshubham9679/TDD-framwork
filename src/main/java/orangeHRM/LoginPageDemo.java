package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageDemo {

	@FindBy(xpath = "//input[@name=\"username\"]")
	private WebElement EnetrText;
	@FindBy(xpath = "//input[@name=\"password\"]")
	private WebElement password;
	@FindBy(xpath = "//button[contains(@class,'login-button')]")
	private WebElement loginbutton;

	// step2 initilize the Varible
	public LoginPageDemo(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	// Step 3 create method for use

	public void enterUsename() {
		EnetrText.sendKeys("Admin");
	}

	public void enterpwd() {
		password.sendKeys("admin123");
	}

	public void ClickLoginCTA() {
		loginbutton.click();

	}
}
