package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.Account_Registraction_page;
import pageObjects.HomePage;
import testBase.BaseTest;

public class Registration extends BaseTest {

    @Test(groups = {"Regression","Sanity","Master"})
    void set_registarion(){

        HomePage hm = new HomePage(driver);
        hm.click_on_myaccount();
        hm.click_on_register();

       Account_Registraction_page reg = new Account_Registraction_page(driver);
       reg.set_user_first_name(random_String().toUpperCase());
       reg.set_user_last_name(random_String().toUpperCase());
       reg.set_emailid(random_String()+"@gmail.com");
       reg.set_telePhoneno(random_int());
       String passwords = random_alpha_num();
       reg.set_password(passwords);
       reg.set_confirm_pwd(passwords);
       reg.click_radio_button();
       reg.click_checkbox();
       reg.click_submit();
       String msg = reg.getconfirmmsg();
        Assert.assertEquals(msg,"Your Account Has Been Created!");
    }




}
