package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AssignLeaves {

	@FindBy(xpath = "//p[text()=\"Assign Leave\"]")
	private WebElement assignedleaves;

	public AssignLeaves(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	public void AssignedLeavesSec() {
		assignedleaves.click();

	}
}
