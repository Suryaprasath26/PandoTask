package com.tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.base.TestBase;
import com.pages.DashBoardPage;
import com.pages.DataManagerPage;
import com.pages.DepotPage;
import com.pages.LoginPage;

public class DepotPageTest extends TestBase {
	
	LoginPage loginPage;
	DashBoardPage dashBoardPage;
	DataManagerPage dataManagerPage;
	DepotPage depotPage;
		
		public DepotPageTest()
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
			depotPage = new DepotPage();
		}
		
		@Test(priority = 1)
		public void naviagteDataManagerPageTest()
		{
			loginPage.navigateToDashBoardPage();
			dashBoardPage.naviagteToDataManagerPage();
			dataManagerPage.navigateToDepotPage();
		}
		
		@Test(priority = 1)
		public void naviagteDepotCreatePageTest()
		{
			depotPage.clickAddBtn();
		}
		
		@AfterTest
		public void tearDown()
		{
			driver.quit();
		}


}
