package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.TestBase;

public class DepotPage extends TestBase {

	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement addBtn;

	public DepotPage() {
		PageFactory.initElements(driver, this);
	}

	public CreateDepotPage clickAddBtn() {

		addBtn.click();

		return new CreateDepotPage();
	}

}
