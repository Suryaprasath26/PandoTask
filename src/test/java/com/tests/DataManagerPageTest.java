package com.tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.base.TestBase;
import com.pages.DashBoardPage;
import com.pages.DataManagerPage;
import com.pages.LoginPage;

public class DataManagerPageTest extends TestBase{
	LoginPage loginPage;
	DashBoardPage dashBoardPage;
	DataManagerPage dataManagerPage;
		
		public DataManagerPageTest()
		{
			super();
		}
		
		@BeforeTest
		public void setUp()
		{
			initialization();
			loginPage = new LoginPage();
			dashBoardPage = new DashBoardPage();
			dataManagerPage = new DataManagerPage();	
		}
		
		@Test(priority = 1)
		public void naviagteDataManagerPageTest()
		{
			loginPage.navigateToDashBoardPage();
			dashBoardPage.naviagteToDataManagerPage();
		}
		
		@Test(priority = 2)
		public void naviagteDepotPageTest()
		{
			dataManagerPage.clickDepotLink(driver);
		}
		
		@AfterTest
		public void tearDown()
		{
			//driver.quit();
		}

}
