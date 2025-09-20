package pom.page;

import org.base.SeleniumBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomClass extends SeleniumBase {
	
	//					*****************	  	   Flipkart			*******************
	
	public PomClass() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className="a-button-text")
	private WebElement Toshop;
	
	@FindBy(id="nav-link-accountList")
	private WebElement login;
	
	@FindBy(id="ap_email_login")
	private WebElement input;
	
	@FindBy(className="a-button-input")
	private WebElement signin;
	
	

	public WebElement getSignin() {
		return signin;
	}

	public WebElement getInput() {
		return input;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getToshop() {
		return Toshop;
	} 
}
