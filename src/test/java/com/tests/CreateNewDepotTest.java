package com.tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.base.TestBase;
import com.pages.CreateDepotPage;
import com.pages.DashBoardPage;
import com.pages.DataManagerPage;
import com.pages.DepotPage;
import com.pages.LoginPage;

public class CreateNewDepotTest extends TestBase {
	LoginPage loginPage;
	DashBoardPage dashBoardPage;
	DataManagerPage dataManagerPage;
	DepotPage depotPage;
	CreateDepotPage createDepotPage;

	public CreateNewDepotTest() {
		super();
	}

	@BeforeTest
	public void setUp() {
		initialization();
		loginPage = new LoginPage();
		dashBoardPage = new DashBoardPage();
		dataManagerPage = new DataManagerPage();
		depotPage = new DepotPage();
		createDepotPage = new CreateDepotPage();
	}

	@Test(priority = 1)
	public void naviagteToDepotCreatePage() {
		loginPage.navigateToDashBoardPage();
		dashBoardPage.naviagteToDataManagerPage();
		dataManagerPage.navigateToDepotPage();
		depotPage.clickAddBtn();
	}

	@Test(priority = 2)
	public void createNewDepot() throws InterruptedException {
		createDepotPage.createDepot();
		String alertMessage = createDepotPage.getAlertText();
		System.out.println("Alert text: " + alertMessage);

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
