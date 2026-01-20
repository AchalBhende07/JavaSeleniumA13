package pomhybrid;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class admin {
	
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
    private WebElement add_plus;

    @FindBy(xpath = "//div[@class='oxd-select-wrapper']")
    private WebElement user_role;

    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
    private WebElement status;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement password;

    @FindBy(xpath = "//div[@class='oxd-autocomplete-wrapper']")
    private WebElement employee_name;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement username;

    @FindBy(xpath = "(//input[@type='password'])[2]")
    private WebElement confirm_password;

    @FindBy(xpath = "//button[@type='submit' and text()=' Save ']")
    private WebElement save;

    public admin(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }

    public WebElement add_plus()
    {
        return add_plus;
    }
    public WebElement user_role()
    {
        return user_role;
    }
    public WebElement status()
    {
        return status;
    }
    public WebElement password()
    {
        return password;
    }
    public WebElement employee_name()
    {
        return employee_name;
    }
    public WebElement confirm_password()
    {
        return confirm_password;
    }
    public WebElement save()
    {
        return save;
    }

    
    

}
