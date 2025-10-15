package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LogIn_page;
import pageObjects.My_Account_Page;
import testBase.BaseTest;

public class LogIn extends BaseTest {

    @Test(groups = {"Regression","Master"})
    void Set_Log_in(){
       try
       {
           HomePage hm = new HomePage(driver);
           hm.click_on_myaccount();
           hm.click_on_login();

           LogIn_page lg = new LogIn_page(driver);
           lg.enter_email(p.getProperty("email"));
           lg.enter_password(p.getProperty("Password"));
           lg.click_submit();

           My_Account_Page myacc= new My_Account_Page(driver);
           boolean status =myacc.verify_myaccount();
           Thread.sleep(2000);
           Assert.assertEquals(status,true);
       }
       catch (Exception e){
           Assert.fail();
       }




    }
}
