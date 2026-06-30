package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	private WebDriver driver;
	private WebDriverWait wait;
	
	public HomePage(WebDriver driver) 
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id = "onetrust-accept-btn-handler")
	private WebElement acceptCookiesBtn;
	
	public void acceptCookies() {

	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesBtn)).click();
	    }
	    catch (Exception e) {
	    	e.printStackTrace();
	    }
	}
	
	@FindBy(linkText="Careers")
	private WebElement careersLink;
	
	public void openWebsite() {
        driver.get("https://www.labcorp.com");
    }

    public void clickCareers() {
    	
        careersLink.click();
    }

}
