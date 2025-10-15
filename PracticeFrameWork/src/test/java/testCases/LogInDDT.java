package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LogIn_page;
import pageObjects.My_Account_Page;
import testBase.BaseTest;
import utilites.DataProviders;

public class LogInDDT extends BaseTest {

    @Test(dataProvider = "LogInData",dataProviderClass = DataProviders.class,groups = "Master") //getting the dataprovider from diffrent class so need to add this
    void verify_logIn_TTD(String email,String pwd,String expres){

        HomePage hm = new HomePage(driver);
        hm.click_on_myaccount();
        hm.click_on_login();

        LogIn_page lg = new LogIn_page(driver);
        lg.enter_email(email);
        lg.enter_password(pwd);
        lg.click_submit();

        My_Account_Page myacc= new My_Account_Page(driver);
        boolean status =myacc.verify_myaccount();

        if(expres.equalsIgnoreCase("valid"))
        {
            if(status==true){
                Assert.assertTrue(true);
                myacc.click_on_logout();
            }
            else{
                Assert.assertTrue(false);
            }
        }
        if(expres.equalsIgnoreCase("Invalid"))
        {
            if(status==true)
            {
                Assert.assertTrue(false);
            }
            else {
                Assert.assertTrue(true);
            }

        }
    }
}
