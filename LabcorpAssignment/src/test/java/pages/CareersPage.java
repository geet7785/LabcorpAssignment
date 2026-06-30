package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CareersPage {
	

private WebDriverWait wait;
	
	public CareersPage(WebDriver driver) 
	{
		
		PageFactory.initElements(driver, this);
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}
	
	@FindBy(id = "typehead")
    private WebElement searchBox;

    public void searchJob(String jobTitle) {
    	wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(jobTitle);
        searchBox.sendKeys(Keys.ENTER);
    }
    
    public void openJob(String jobTitle) {

        WebElement job = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'/job/') and .//span[contains(text(),'" + jobTitle + "')]]")));

        job.click();
    }
    
    @FindBy(xpath="//h1[@class='job-title']")
    		private WebElement jobTitle;
    
    @FindBy(xpath = "//button[contains(text(),'See all')]")
    private WebElement seeAllBtn;
    
    @FindBy(xpath = "//ul[@class='location-list au-target']//li[@class='each-location']/span[2]")
    private List<WebElement> locations;
    
    @FindBy(xpath = "//button[@aria-label='Close popup']")
    private WebElement closePopupBtn;
    
    @FindBy(xpath = "//span[contains(@class,'jobId')]")
    private WebElement jobId;
    
    public String getJobTitle() 
    {
    	return jobTitle.getText();
    }
    
    public void clickSeeAll() 
    {
    	seeAllBtn.click();
    }
    
    public List<String> getLocations() {

        List<String> locationList = new ArrayList<>();

        for(WebElement location : locations) {
            locationList.add(location.getText());
        }

        return locationList;
    }
    
    public void closePopup() 
    {
    	closePopupBtn.click();
    }
    
    public String getJobId() {

        return jobId.getText()
                .replace("Job ID :", "")
                .trim();
    }
    
    @FindBy(xpath="//div[@class='jd-info au-target']/div[1]")
    private WebElement recrMsg;
    
    public String getRecruitingMessage() {
        return recrMsg.getText();
    }
    
    @FindBy(xpath="//div[@class='jd-info au-target']/div[2]/ul[1]/li[1]")
    private WebElement firstJobReq;
    
    public String getFirstJobRequirement() 
    {
    	return firstJobReq.getText();
    }
    
    @FindBy(xpath="//div[@class='jd-info au-target']/div[2]/ul[1]/li[3]")
    private WebElement thirdJobReq;
    
    public String getThirdJobRequirement() 
    {
    	return thirdJobReq.getText();
    }
    
    @FindBy(partialLinkText = "Apply Now")
    private WebElement applyNowBtn;
    
    public void clickApplyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(applyNowBtn)).click();
    }

}
