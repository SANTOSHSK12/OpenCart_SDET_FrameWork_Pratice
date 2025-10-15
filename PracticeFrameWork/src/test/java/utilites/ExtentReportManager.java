package utilites;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestClass;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseTest;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {

    ExtentSparkReporter spartkreport;
    ExtentReports extent;
    String repName;
    ExtentTest test;

    public  void onStart(ITestContext context) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss"); //Taken the date formate
        Date dt = new Date(); // Made it as Date
        String current_date_times_stamp = format.format(dt);
        repName =  "Test_Report -"+current_date_times_stamp+".html"; //report name

        spartkreport = new ExtentSparkReporter(System.getProperty("user.dir")+"\\reports\\"+repName); //given th elocation of report

        spartkreport.config().setDocumentTitle("OpenCart Automation Report");
        spartkreport.config().setReportName("OpenCart Functional Testing");
        spartkreport.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spartkreport);
        extent.setSystemInfo("Application","OpenCart");
        extent.setSystemInfo("Module","Admin");
        extent.setSystemInfo("Sub Module","Customer");
        extent.setSystemInfo("User Name",System.getProperty("user.dir"));
        extent.setSystemInfo("Environement","QA");

        List<String> IncludeGroups =  context.getCurrentXmlTest().getIncludedGroups();//take the group name from .xml file
        if(!IncludeGroups.isEmpty())
        {
        extent.setSystemInfo("Groups",IncludeGroups.toString());
        }
    }

    public void onTestSuccess(ITestResult result) {

       test =  extent.createTest(result.getTestClass().getName()); //it will create the new TEstcase and taken the name from result variable
        test.assignCategory(result.getMethod().getGroups()); //taken the name of group from that class
        test.log(Status.PASS,result.getName()+" got successfully executed"); //name of the class is taken

    }

    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());

        test.log(Status.FAIL,result.getName()+"got failed");
        test.log(Status.INFO,result.getThrowable().getMessage());

        try {
            String img_path = new BaseTest().captureScreen(result.getName()); //call the Screenshot method from BaseTest class
            test.addScreenCaptureFromPath(img_path);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public void onTestSkipped (ITestResult result) {

       test =  extent.createTest(result.getTestClass().getName());
       test.assignCategory(result.getMethod().getGroups());
       test.log(Status.SKIP,result.getName()+"got skipped");
       test.log(Status.INFO,result.getThrowable().getMessage());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }







}
