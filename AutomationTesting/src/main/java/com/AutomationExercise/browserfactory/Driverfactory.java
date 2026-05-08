package com.AutomationExercise.browserfactory;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Driverfactory {
	private WebDriver driver;
	
	public WebDriver initDriver(String browserName) {
		browserName = browserName.toLowerCase().trim();
		switch (browserName){
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "fire":
				driver = new FirefoxDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
				default:
					System.out.println("Invalid browsername specified");
					System.out.println("Supported browser are CHROME/FIREFOX/EDGE");
					break;
		}
		return driver;
				
		}
		
	
	
	
	
	
	
	}


