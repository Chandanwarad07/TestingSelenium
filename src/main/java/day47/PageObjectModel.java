package day47;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageObjectModel {
	WebDriver driver;
	//Constructor
	PageObjectModel( WebDriver driver){
		
		this.driver=driver;
	}
	
	//Locators
 By txt_username_loc =	By.xpath("//input[@placeholder='Username']");
 By Txt_pasword_loc = By.xpath("//input[@placeholder='Password']");
 By Txt_login_loc = By.xpath("//button[@type='submit']");
 
	
//	Action Methods
 
 
 public void setUserName(String user)
 {
	 driver.findElement(txt_username_loc).sendKeys(user);
 }
 
 public void setPAssword(String psw) {
	 driver.findElement(Txt_pasword_loc).sendKeys(psw);
 }
 
 public void ClickLogin() {
	 driver.findElement(Txt_login_loc).click();
 }
	
	

	
	

}
