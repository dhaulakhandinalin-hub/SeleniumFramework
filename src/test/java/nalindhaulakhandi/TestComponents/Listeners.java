package nalindhaulakhandi.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {
	ExtentTest test;
	ExtentReports extent=ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>();//Thread safe
	@Override
    public void onTestStart(ITestResult result) {		//when any test runs, this result variable given by ITestListener will have the details of the test which is running, so we can use that to create a test in extent report with the same name as the test which is running
		test=extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);//assigns unique test ID created for each thread and set that in ThreadLocal variable	
	}

    @Override
    public void onTestSuccess(ITestResult result) {
    	extentTest.get().log(Status.PASS, "Test is Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	extentTest.get().log(Status.FAIL, "Test is Failed");
    	extentTest.get().fail(result.getThrowable());//to get the error message in the report
    	try 
    	{
    	  driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());//to get the driver instance which is used in the test which is failed, so that we can take screenshot of that test
		} catch (Exception e) 
    	{
			e.printStackTrace();
		}
    	//Screenshot, Attach it to the report
    	String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
    	
    }

    @Override
    public void onStart(ITestContext context) {
    	
    }

    @Override
    public void onFinish(ITestContext context) {
    	extent.flush();
    	
    }

}
