package automation.testngframework;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class MyListner extends Basetest implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		
		Reporter.log("[TestCase "+result.getName()+"has started]",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		Reporter.log("[TestCase "+result.getName()+"has successfully executed]",true);

	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("[TestCase"+result.getName()+"has failed]");
		
		String ldt = LocalDateTime.now().toString();
		String DateTime = ldt.replaceAll(":", "-");
	
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		 File dest = new File(".\\Errorshots/"+result.getName()+DateTime+".png");
		try {
			FileHandler.copy(src, dest);
			
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();	
		}
	}
	
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
		Reporter.log("[TestCase "+result.getName()+"has failed success of percentage]",true);

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
		Reporter.log("[TestCase "+result.getName()+"has failed due to timeout ]",true);

	}

	@Override
	public void onStart(ITestContext context) {
		
		Reporter.log("<test> "+context.getName()+"has started]",true);

	}
	
	@Override
	public void onFinish(ITestContext context) {
		
		Reporter.log("<test> "+context.getName()+"has Finished]",true);

	}

}
