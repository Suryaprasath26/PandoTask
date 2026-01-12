package com.tests;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.base.TestBase;
import com.pages.LoginPage;

public class LoginPageTest extends TestBase {

	LoginPage loginPage;

	public LoginPageTest() {
		super();
	}

	@BeforeTest
	public void setUp() {
		initialization();
		loginPage = new LoginPage();
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void homePageUrlTest() {
		String actualUrl = loginPage.validateUrl();
		Assert.assertEquals(actualUrl, "https://qa.pandostaging.in/");
	}

	@Test(priority = 2)
	public void LoginTest() {
		loginPage.Login();
	}

}
