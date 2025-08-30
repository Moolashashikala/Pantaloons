package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {
	public WebDriver driver;

	public ContactUsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "name")
	private WebElement nameTF;

	@FindBy(name = "phone")
	private WebElement phnNoTF;

	@FindBy(name = "email")
	private WebElement emailTF;

	@FindBy(name = "comments")
	private WebElement messageTF;

	@FindBy(name = "query")
	private WebElement issuedropdown;

	@FindBy(xpath = "//button[text()='Submit']")
	private WebElement submitBtn;

	@FindBy(xpath = "//div[text()='Form Submitted Successfuly']")
	private WebElement confirmationMsg;

	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}

	public WebElement getNameTF() {
		return nameTF;
	}

	public WebElement getPhnNoTF() {
		return phnNoTF;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getMessageTF() {
		return messageTF;
	}

	public WebElement getIssuedropdown() {
		return issuedropdown;
	}

	public WebElement getSubmitBtn() {
		return submitBtn;
	}

}
