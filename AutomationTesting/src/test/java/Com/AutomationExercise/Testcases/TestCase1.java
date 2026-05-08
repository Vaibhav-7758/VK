package Com.AutomationExercise.Testcases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.AutomationExercise.pageobjects.basepage;

import Com.AutomationExercise.base.BaseTest;

import com.AutomationExercise.pageobjects.Homepage;

public class TestCase1 extends BaseTest{
	@Test
	public void validatetestcasePage() {
		String expectedhomepageTitle=readConfig.readProperty("expectedhomepageTitle");
		String actualTitle= homepage.validatehomepageTitle();
		Assert.assertEquals(actualTitle, expectedhomepageTitle );
		Reporter.log("Testcase1 validated with homepage displayed",true);
		testcasespage = homepage.clickonTestCaseBtn();
		Boolean ActualTestcaseHeading=testcasespage.validatetestcaseHeading();
		Assert.assertTrue(ActualTestcaseHeading);
		Reporter.log("Testcases validated with testcasespage displayed",true);
		
	}

}
