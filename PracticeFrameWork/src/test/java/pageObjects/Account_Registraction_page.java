package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Account_Registraction_page extends BasePage {

   // WebDriver driver;

   public Account_Registraction_page(WebDriver driver) {
       super(driver);
    }

    @FindBy(id = "input-firstname")
    WebElement First_name_loc;

    @FindBy(id = "input-lastname")
    WebElement user_last_name_loc;

    @FindBy(id = "input-email")
    WebElement email_id_loc;

    @FindBy(id = "input-telephone")
    WebElement telephone_loc;

    @FindBy(id = "input-password")
    WebElement password_loc;

    @FindBy(id = "input-confirm")
    WebElement confirm_password_loc;

    @FindBy(xpath = "(//label[@class='radio-inline']//input)[1]")
    WebElement radio_button_loc;

    @FindBy(xpath = "//div[@class='pull-right']//input[1]")
    WebElement check_box_loc;

    @FindBy(xpath = "//input[@type='submit']")
    WebElement click_submit_loc;

    //Your Account Has Been Created!
    @FindBy(xpath = "//div[@id='content']//h1")
    WebElement conifm_msg_loc;

    public void set_user_first_name(String firstname) {
        First_name_loc.sendKeys(firstname);
    }

    public void set_user_last_name(String lastname) {
        user_last_name_loc.sendKeys(lastname);
    }

    public void set_emailid(String mailid) {
        email_id_loc.sendKeys(mailid);
    }

    public void set_telePhoneno(String tel_num) {
        telephone_loc.sendKeys(tel_num);
    }

    public void set_password(String pwd) {
        password_loc.sendKeys(pwd);
    }

    public void set_confirm_pwd(String confrm_pwd) {
        confirm_password_loc.sendKeys(confrm_pwd);
    }

    public void click_radio_button() {
        radio_button_loc.click();
    }

    public void click_checkbox() {
        check_box_loc.click();
    }

    public void click_submit() {
        click_submit_loc.click();
    }

    public String getconfirmmsg() {
        try {
            return (conifm_msg_loc.getText());
        }
        catch (Exception e) {
            return (e.getMessage());
        }
    }
}
