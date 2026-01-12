package com.pages;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.TestBase;

public class LoginPage extends TestBase {


	@FindBy(xpath = "//input[@type='text']")
	WebElement userName;
	
	@FindBy(xpath = "//input[@id='password']")
	WebElement passWord;
	
	@FindBy(xpath="//button[normalize-space()='Log in']")
	WebElement loginBtn;
	
	@FindBy(xpath = "//div[text()='Invalid Credentials']")
	WebElement errorMsg;

	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	//3.Actions or Methods
	public String validateUrl() {
		String url = driver.getCurrentUrl();
		System.out.println("Page Url : " + url);
		return url;	
	}
	

	public void Login() {
		try 
		{
			userName.sendKeys("arunkumarannadurai+user10@pando.in");
			passWord.sendKeys("Test@1234");
		} 
		catch (StaleElementReferenceException e) 
		{
			userName.sendKeys("arunkumarannadurai+user10@pando.in");
			passWord.sendKeys("Test@1234");
		}
		loginBtn.click();
	}
	

	public DashBoardPage navigateToDashBoardPage()
	{
		try 
		{
			userName.sendKeys("arunkumarannadurai+user10@pando.in");
			passWord.sendKeys("Test@1234");
		} 
		catch (StaleElementReferenceException e) 
		{
			userName.sendKeys("arunkumarannadurai+user10@pando.in");
			passWord.sendKeys("Test@1234");
		}
		loginBtn.click();
		return new DashBoardPage();
	}
}
