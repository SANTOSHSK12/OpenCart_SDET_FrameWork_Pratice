package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogIn_page extends BasePage {

   public LogIn_page(WebDriver driver){
        super(driver);
    }

    @FindBy(id = "input-email")
    WebElement email_field_loc;

   @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement Password_field_loc;

   @FindBy(xpath = "//input[@type='submit']")
    WebElement submit_button_loc;

   public void enter_email(String emails){
       email_field_loc.sendKeys(emails);
   }
   public void enter_password(String pwds){
       Password_field_loc.sendKeys(pwds);
   }
   public void click_submit(){
       submit_button_loc.click();
   }






}
