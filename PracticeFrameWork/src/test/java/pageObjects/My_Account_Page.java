package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class My_Account_Page extends BasePage{

    public My_Account_Page(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//div[@class='col-sm-9']//h2[1]")
    WebElement myaccount_text_loc;

    @FindBy(xpath = "(//a[@class='list-group-item'])[13]")
    WebElement logout_button_loc;


    public boolean verify_myaccount(){
        try{
            return (myaccount_text_loc.isDisplayed());
        }
        catch (Exception e){
            return false;
        }

    }
    public void click_on_logout(){
        logout_button_loc.click();

    }
}
