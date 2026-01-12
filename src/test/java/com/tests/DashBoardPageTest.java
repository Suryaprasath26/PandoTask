package com.tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.base.TestBase;
import com.pages.DashBoardPage;
import com.pages.LoginPage;

public class DashBoardPageTest extends TestBase {
LoginPage loginPage;
DashBoardPage dashBoardPage;
	
	public DashBoardPageTest()
	{
		super();
	}
	
	@BeforeTest
	public void setUp()
	{
		initialization();
		loginPage = new LoginPage();
		dashBoardPage = new DashBoardPage();
	}
	
	@AfterTest
	public void tearDown()
	{
		//driver.quit();
	}
	
	@Test(priority = 1)
	public void naviagteToDashBoardTest()
	{
		loginPage.navigateToDashBoardPage();
	}
	
	@Test(priority = 2)
	public void DashBoardTest()
	{
		dashBoardPage.clickSideMenu();
		dashBoardPage.clickDataManagerMenu();
	}
	
	
}
