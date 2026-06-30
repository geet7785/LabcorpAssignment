package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ApplyPage {
	WebDriver driver;

    public ApplyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//h3")
    private WebElement applyJobTitle;

    public String getApplyJobTitle() {
        return applyJobTitle.getText();
    }
    
    
    


}
