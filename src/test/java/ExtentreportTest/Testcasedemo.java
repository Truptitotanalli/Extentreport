package ExtentreportTest;

import org.testng.annotations.BeforeTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Testcasedemo {

	
	ExtentReports extent;
	
	@BeforeTest
	public void conf() {
		
		// ExtentReport ,ExtentsparkReport
	String path = System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("web automation report");
		reporter.config().setDocumentTitle("Test Results");
		
		//Extentsparkreporter is the helper class for extentreport
	 extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester","Trupti");
		
	}
	
}
