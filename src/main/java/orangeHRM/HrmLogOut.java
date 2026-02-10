package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HrmLogOut {
	@FindBy(xpath="//p[contains(@class, 'oxd-userdropdown-name')]")private WebElement userLogout;
	@FindBy(xpath="//a[contains(., 'Logout')]")private WebElement logoutClick;

	
	
	public HrmLogOut(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void clickonUserNameHeade() {
		userLogout.click();
	}
	public void clickonLogoutCTA() {
		logoutClick.click();
	}
}
