package com.AutomationExercise.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage extends basepage{

	final private By testcaseElement=By.xpath("(//a[@href='/test_cases'])[1]");
	
	public Homepage(WebDriver driver) {
		super(driver);
		
	
}
	public String validatehomepageTitle() {
		return driver.getTitle();
		
	}
	
	public Testcasepage clickonTestCaseBtn() {
		driver.findElement(testcaseElement).click();
		return new Testcasepage(driver);
	}
	

}
