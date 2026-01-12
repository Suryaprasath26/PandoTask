package com.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.TestBase;

public class DataManagerPage extends TestBase {

	@FindBy(xpath = "//div[@class='el-switch default-switch is-checked']//span[@class='el-switch__core']")
	WebElement toggleBtn;

	@FindBy(xpath = "//span[@class='text-lg'][normalize-space()='Depot']")
	WebElement depot;

	public DataManagerPage() {
		PageFactory.initElements(driver, this);
	}

	public void clickDepotLink(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait until toggle button is clickable
		wait.until(ExpectedConditions.elementToBeClickable(toggleBtn));
		toggleBtn.click();

		// Wait until depot link is clickable
		wait.until(ExpectedConditions.elementToBeClickable(depot));
		depot.click();
	}

	public DepotPage navigateToDepotPage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait until toggle button is clickable
		wait.until(ExpectedConditions.elementToBeClickable(toggleBtn));
		toggleBtn.click();

		// Wait until depot link is clickable
		wait.until(ExpectedConditions.elementToBeClickable(depot));
		depot.click();

		return new DepotPage();
	}
}
