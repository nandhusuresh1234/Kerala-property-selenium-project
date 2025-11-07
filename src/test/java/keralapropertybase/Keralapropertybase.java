package keralapropertybase;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import keralapropertymain.Keralapropertymain;



public class Keralapropertybase {

	public static WebDriver driver;
	public  Keralapropertymain a;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	
	@BeforeTest
	
	public void KeralapropertyBase2() {
		 reporter = new ExtentSparkReporter("./Reports/report1.html");
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "Windows 11");
		extent.setSystemInfo("Testername", "Abc");
		extent.setSystemInfo("Browser Name", "Chrome");
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	@BeforeMethod
	
	public void before(Method method)
	{
		a= new Keralapropertymain(driver);
		test=extent.createTest(method.getName());
	}
	
	@AfterMethod
	
	public void aftmthd(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case failed is: "+result.getName());
			test.log(Status.FAIL, "test case failed is: "+result.getThrowable());
			
		}
		else if(result.getStatus()==ITestResult.SKIP){
			test.log(Status.SKIP, "test case skipped is: "+result.getName());
			
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is: "+result.getName());
		}
	}
	@AfterTest
	public void tearDown() {
		extent.flush();
	}
	
}
