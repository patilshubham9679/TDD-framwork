package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {

	@FindBy(xpath = "//p[contains(., '(1) Pending Self Review')]")
	private WebElement selfReview;

	public Dashboard(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void pendingSelfReviw() {
		selfReview.click();
	}
}
