package keralapropertymain;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Keralapropertymain {
 WebDriver driver;
	
	@FindBy(id="ulogin")
	WebElement Username;
	
	@FindBy(id="upass")
	WebElement Password;
	
	@FindBy(id="sub_logbtn")
	WebElement Button;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addproperty;
	@FindBy(id="proptype")
	WebElement Dropdown1;
	
	@FindBy(id="listtype")
	WebElement Dropdown2;
	
	@FindBy(id="proplabel")
	WebElement propertylabelelement;
	
	@FindBy(id="propcategory")
	WebElement Dropdown3;
	
	@FindBy(id="propcost")
	WebElement Expectedpriceelement;
	
	@FindBy(id="propbeds")
	WebElement Bedelement;
	
	@FindBy(id="propbaths")
	WebElement Bathelement;
	
	@FindBy(id="district")
	WebElement Dropdown4;
	
	@FindBy(id="proplocation")
	WebElement Dropdown5;
	
	@FindBy(id="propaddress")
	WebElement Addresselement;
	
	@FindBy(id="introlabel")
	WebElement Labelelement;
	
	@FindBy(xpath="//*[@id=\"frm_property\"]/div[9]/div/div/iframe")
	WebElement summaryelement;
	
	


public Keralapropertymain(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void sendvalues(String name, String passwd) {
	Username.sendKeys(name);
	Password.sendKeys(passwd);
	
}

public void loginclick() {
	Button.click();
}

public void Addproperty() {
	addproperty.click();
}

public void drop1() {
	
	Select dropdown = new Select(Dropdown1);
	dropdown.selectByIndex(1);
}
public void drop2() {
	
	Select dropdown = new Select(Dropdown2);
	dropdown.selectByIndex(1);
	
}

public void propertylabel() {
	
	propertylabelelement.sendKeys("Test");
	
}

public void drop3() {
	
	Select dropdown = new Select(Dropdown3);
	dropdown.selectByIndex(1);
}

public void Expectedprice() {
	
	Expectedpriceelement.sendKeys("Two thousand");
	
}
public void Bed() {
	
	Bedelement.sendKeys("Five Beds");
	
}
public void Bath() {
	
	Bathelement.sendKeys("Two Bathrooms");
	
}

public void district() {
	
	Select dropdown = new Select(Dropdown4);
	dropdown.selectByIndex(2);
	
}

public void Location() {
	
	Select dropdown = new Select(Dropdown5);
	dropdown.selectByIndex(3);
	
}
public void Address() {
	
	Addresselement.sendKeys("Kottayam");
	
}
public void Label() {
	
	 Labelelement.sendKeys("Hello label");
	
}
public void summary() {
	
	driver.switchTo().frame(0);
	summaryelement.sendKeys("Hello Summary");
	driver.switchTo().defaultContent();
	
}

public void loginvalidation() {
	String actualurl=driver.getCurrentUrl();
	String expectedurl="https://keralaproperty.in/member/myhome/";
	if(actualurl.contentEquals(expectedurl)) {
		System.out.println("Login Success");
	}
		else 
		{
			System.out.println("Fail");
		}
}

}