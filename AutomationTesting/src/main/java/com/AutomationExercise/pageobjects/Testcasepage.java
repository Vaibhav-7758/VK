package com.AutomationExercise.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Testcasepage extends basepage {
	final private By pageHeading= By.xpath("//h2[@class='title text-center']");

	public Testcasepage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	public boolean validatetestcaseHeading() {
		return driver.findElement(pageHeading).isDisplayed();
	}

}
