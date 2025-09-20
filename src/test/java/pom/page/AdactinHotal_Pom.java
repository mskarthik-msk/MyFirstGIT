package pom.page;

import org.base.SeleniumBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdactinHotal_Pom extends SeleniumBase{
	
	public AdactinHotal_Pom() {
		PageFactory.initElements(driver, this);
	}
	
	@CacheLookup
	@FindBy(name="username")
	private WebElement user;

	@FindBy(name="password")
	private WebElement pass;
	
	@FindBy(name="login")
	private WebElement login;
	
	@FindBy(className="login_register")
	private WebElement reg;
	
	@FindBy(name="re_password")
	private WebElement conf_pass;
	
	@FindBy(name="full_name")
	private WebElement fullname;
	
	@FindBy(name="email_add")
	private WebElement mail;

	@FindBy(name="tnc_box")
	private WebElement box;

	@FindBy(name="Submit")
	private WebElement submit;

	@FindBy(xpath="//a[@href=\"index.php\"]")
	private WebElement golog;
	
	/******		booking page 	*******/
	
	@FindBy(name="location")
	private WebElement loco;
	
	@FindBy(name="hotels")
	private WebElement hotal;
	
	@FindBy(name="room_type")
	private WebElement room;
	
	@FindBy(name="room_nos")
	private WebElement roomno;
	
	
	@FindBy(name="datepick_in")
	private WebElement datein;
	
	@FindBy(name="datepick_out")
	private WebElement dateout;
	
	
	@FindBy(name="adult_room")
	private WebElement adult;
	
	@FindBy(name = "child_room")
	private WebElement chld;
	
	/**********		confirm page		**********/
	
	@FindBy(name="radiobutton_0")
	private WebElement radio;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement contineu;

	/**********		details		**********/
	
	
	@FindBy(name="first_name")
	private WebElement fname;
	
	@FindBy(name="last_name")
	private WebElement lname;
	
	@FindBy(name="address")
	private WebElement add;
	
	@FindBy(name="cc_num")
	private WebElement ccnum;
	
	@FindBy(name="cc_type")
	private WebElement cctype;
	
	@FindBy(name="cc_exp_month")
	private WebElement expm;
	
	@FindBy(name="cc_exp_year")
	private WebElement expy;
	
	@FindBy(name="cc_cvv")
	private WebElement cvv;
	
	@FindBy(name="book_now")
	private WebElement booknow;
	
	
	
	@FindBy(name="order_no")
	private WebElement order;
		

	/**********		getters		**********/
	
	public WebElement getFname() {
		return fname;
	}
	
	public WebElement getOrder() {
		return order;
	}

	public WebElement getLname() {
		return lname;
	}
	
	public WebElement getAdd() {
		return add;
	}
	
	public WebElement getCcnum() {
		return ccnum;
	}
	
	public WebElement getCctype() {
		return cctype;
	}
	
	public WebElement getExpm() {
		return expm;
	}
	
	public WebElement getExpy() {
		return expy;
	}
	
	public WebElement getCvv() {
		return cvv;
	}
	
	public WebElement getBooknow() {
		return booknow;
	}

	public WebElement getRadio() {
		return radio;
	}
	
	public WebElement getContineu() {
		return contineu;
	}

	public WebElement getLoco() {
		return loco;
	}

	public WebElement getHotal() {
		return hotal;
	}

	public WebElement getRoom() {
		return room;
	}

	public WebElement getRoomno() {
		return roomno;
	}

	public WebElement getAdult() {
		return adult;
	}

	public WebElement getChld() {
		return chld;
	}

	public WebElement getDatein() {
		return datein;
	}
	
	public WebElement getDateout() {
		return dateout;
	}

	public WebElement getUser() {
		return user;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getReg() {
		return reg;
	}

	public WebElement getConf_pass() {
		return conf_pass;
	}

	public WebElement getFullname() {
		return fullname;
	}

	public WebElement getMail() {
		return mail;
	}

	public WebElement getBox() {
		return box;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getGolog() {
		return golog;
	}
	
	
	
}
