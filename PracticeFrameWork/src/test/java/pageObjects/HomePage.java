package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    //WebDriver driver;

    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//span[@class='hidden-xs hidden-sm hidden-md' and text()='My Account']")
    WebElement my_account_loc;

    @FindBy(xpath = "(//ul[@class='dropdown-menu dropdown-menu-right']//li//a)[1]")
    WebElement register_button_loc;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//li[2]")
    WebElement login_button_loc;

    public void click_on_myaccount(){
        my_account_loc.click();
    }

    public void click_on_register(){
        register_button_loc.click();
    }

    public void click_on_login(){
        login_button_loc.click();
    }


}
