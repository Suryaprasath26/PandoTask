package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.TestBase;

public class DashBoardPage extends TestBase{
	
	@FindBy(xpath = "//li[@class='app-side-menu']")
	WebElement sideMenuBtn;
	
	@FindBy(xpath = "//a[normalize-space()='DATA MANAGER']")
	WebElement dataManagerLink;
	
	
	public DashBoardPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	public void clickSideMenu()
	{
		sideMenuBtn.click();
	}
	
	public void clickDataManagerMenu()
	{
		dataManagerLink.click();
	}
	
	public DataManagerPage naviagteToDataManagerPage()
	{
		sideMenuBtn.click();
		dataManagerLink.click();
		return new DataManagerPage();
	}
	
	
}
