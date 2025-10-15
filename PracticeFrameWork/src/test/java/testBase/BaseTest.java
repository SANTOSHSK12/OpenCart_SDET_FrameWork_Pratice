package testBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.SimpleTimeZone;

public class BaseTest {

    public static WebDriver driver;
    public  Properties p;
    SimpleDateFormat date;

    @BeforeClass(groups = {"Regression","Master","Sanity"})
    public void setUp() throws IOException {
       FileReader file = new FileReader(System.getProperty("user.dir")+"\\src\\test\\test\\congig.properties");
       //C:\Users\SantoshSK\Downloads\astmprod-tx-core-6f825d9cd9d6\PracticeFrameWork\src\test\test\congig.properties
       p= new Properties();
       p.load(file);
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("url"));
        driver.manage().window().maximize();

    }

    @AfterClass(groups = {"Regression","Master","Sanity"})
    public void tear_down() {
        driver.quit();
    }

    public String random_String() {
        String generateString = RandomStringUtils.randomAlphabetic(5);
        return generateString;
    }

    public String random_int() {
        String randomNumber = RandomStringUtils.randomNumeric(10);
        return randomNumber;
    }

    public String random_alpha_num() {
        String one = RandomStringUtils.randomAlphabetic(3);
        String two = RandomStringUtils.randomNumeric(3);
        return (one + "#" + two);
    }

    public String captureScreen(String tname){
       String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        TakesScreenshot takesScreenshot =(TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

       String targetFilePath =  System.getProperty("user.dir")+"\\screenShots\\"+tname+"_"+timeStamp+".png";
       File targetFile = new File(targetFilePath);

       sourceFile.renameTo(targetFile);

       return targetFilePath;
    }
}
