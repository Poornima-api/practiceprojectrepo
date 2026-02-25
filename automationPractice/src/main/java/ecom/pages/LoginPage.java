package ecom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
LoginPage(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}
@FindBy(name="username ")
private WebElement userName;
@FindBy(className = "button")
private WebElement contibtn;
public WebElement getContibtn() {
	return contibtn;
}
public void setContibtn(WebElement contibtn) {
	this.contibtn = contibtn;
}
@FindBy(name=" ")
private WebElement password;
@FindBy(id="")
private WebElement loginButton;

public WebElement getUserName() {
	return userName;
}
public WebElement getLoginButton() {
	return loginButton;
}
public void setLoginButton(WebElement loginButton) {
	this.loginButton = loginButton;
}
public void setUserName(WebElement userName) {
	this.userName = userName;
}
public WebElement getPassword() {
	return password;
}
public void clickButton(String usrname,String pwd) {
	getUserName().sendKeys(usrname);
	getContibtn().click();
	getPassword().sendKeys(pwd);
	getLoginButton().click();
	
}
public void setPassword(WebElement password) {
	this.password = password;
}


}
