package com.pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.TestBase;

public class CreateDepotPage extends TestBase {

	@FindBy(css = "input[placeholder='Enter Depot Name']")
	WebElement depotName;

	@FindBy(xpath = "//input[@placeholder='Enter Reference Id']")
	WebElement refId;

	@FindBy(xpath = "//input[@placeholder='Enter Depot Short Code']")
	WebElement depotShortCode;

	@FindBy(xpath = "//input[@placeholder='Enter GSTIN']")
	WebElement gstIn;

	@FindBy(xpath = "//input[@placeholder='Enter Address']")
	WebElement address;

	@FindBy(xpath = "//input[@placeholder='Enter City']")
	WebElement city;

	@FindBy(xpath = "//input[@placeholder='Enter State']")
	WebElement state;

	@FindBy(xpath = "//input[@placeholder='Enter Pin Code']")
	WebElement pinCode;

	@FindBy(xpath = "(//input[@placeholder='Select'])[2]")
	WebElement region;

	@FindBy(xpath = "//span[text()='North']")
	WebElement selectNorth;

	@FindBy(xpath = "//input[@placeholder='Enter Phone']")
	WebElement phno;

	@FindBy(xpath = "//span[normalize-space()='Create']")
	WebElement createBtn;

	@FindBy(css = "div[role='alert']")
	WebElement alert;

	public CreateDepotPage() {
		PageFactory.initElements(driver, this);
	}

	public void createDepot() {
		depotName.sendKeys("Depot Port" + Keys.ENTER);
		depotName.clear();

		refId.sendKeys("2578" + Keys.TAB);
		refId.clear();

		depotShortCode.sendKeys("19" + Keys.TAB);
		depotShortCode.clear();

		gstIn.sendKeys("GSTOI29E928" + Keys.TAB);
		gstIn.clear();

		address.sendKeys("Address test" + Keys.TAB);
		address.clear();
		
		city.sendKeys("Trichy" + Keys.TAB);
		city.clear();
		
		state.sendKeys("Tamilnadu" + Keys.TAB);
		state.clear();
		
		pinCode.sendKeys("895145" + Keys.TAB);
		pinCode.clear();
		
		region.click();
		selectNorth.click();

		phno.sendKeys("8064788698" + Keys.TAB);
		phno.clear();
	
		//
		depotName.sendKeys("Depot Port 1" + Keys.ENTER);
		System.out.println("Entered Depot Name: " + depotName.getAttribute("value"));

		refId.sendKeys("2892" + Keys.TAB);
		System.out.println("Entered Ref id: " + refId.getAttribute("value"));

		depotShortCode.sendKeys("126" + Keys.TAB);
		System.out.println("Entered Dept short code :" + depotShortCode.getAttribute("value"));

		gstIn.sendKeys("GSTOI29E927" + Keys.TAB);
		System.out.println("Entered GST : " + gstIn.getAttribute("value"));
		
		address.sendKeys("Address 56" + Keys.TAB);
		System.out.println("Entered Address : " + address.getAttribute("value"));
		
		city.sendKeys("Trichy " + Keys.TAB);
		System.out.println("Entered City : " + city.getAttribute("value"));
		
		state.sendKeys("Tamilnadu " + Keys.TAB);
		System.out.println("Entered State: " + state.getAttribute("value"));
		
		pinCode.sendKeys("895140 " + Keys.TAB);
		System.out.println("Entered pincode: " + pinCode.getAttribute("value"));
		
		phno.sendKeys("8064788698" + Keys.TAB);
		System.out.println("Entered phNo: " + phno.getAttribute("value"));

		createBtn.click();

	}

	public String getAlertText() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement alertEl = wait.until(ExpectedConditions.visibilityOf(alert));
		return alertEl.getText();
	}

}
