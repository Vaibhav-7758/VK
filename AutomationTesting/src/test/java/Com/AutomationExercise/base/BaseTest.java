package Com.AutomationExercise.base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.AutomationExercise.browserfactory.Driverfactory;
import com.AutomationExercise.pageobjects.Homepage;
import com.AutomationExercise.pageobjects.Testcasepage;
import com.AutomationExercise.pageobjects.Homepage;
import com.AutomationExercise.utilities.BrowserActions;
import com.AutomationExercise.utilities.ReadConfigFile;

public class BaseTest {
	private WebDriver driver;
	private Driverfactory driverFactory;
	protected BrowserActions browserActions;
	protected ReadConfigFile readConfig;
	protected Homepage homepage;
	protected Testcasepage testcasespage;

	@BeforeMethod
	public void launchBrowser() throws IOException {
	driverFactory=new Driverfactory();
	readConfig =new ReadConfigFile();
	driver=driverFactory.initDriver("CHORME");
	browserActions=new BrowserActions(driver);
	browserActions.enterurl(readConfig.readProperty("testUrl"));
	homepage = new Homepage(driver);
	}

	@AfterMethod
	public void terminateBrowser () {
		browserActions.closeBrowser();
	
}
}
