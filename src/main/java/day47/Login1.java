package day47;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login1 {

	WebDriver driver;
	//Constructor
	Login1( WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Locators
// By txt_username_loc =	By.xpath("//input[@placeholder='Username']");
// By Txt_pasword_loc = By.xpath("//input[@placeholder='Password']");
// By Txt_login_loc = By.xpath("//button[@type='submit']");
 @FindBy(xpath="//input[@placeholder='Username']") WebElement UserName;
 @FindBy(xpath="//input[@placeholder='Password']") WebElement Password;
 @FindBy(xpath="//button[@type='submit']") WebElement Login;
 
 @FindBy(tagName ="a")
 List<WebElement> List;
 
 
 
//	Action Methods
 
public void setUserName(String user)
{
	UserName.sendKeys(user);
}

public void setPAssword(String psw) {
	Password.sendKeys(psw);
}

public void ClickLogin() {
	Login.click();
}

 
 
// public void setUserName(String user)
// {
//	 driver.findElement(txt_username_loc).sendKeys(user);
// }
// 
// public void setPAssword(String psw) {
//	 driver.findElement(Txt_pasword_loc).sendKeys(psw);
// }
// 
// public void ClickLogin() {
//	 driver.findElement(Txt_login_loc).click();
// }
	
	
}
