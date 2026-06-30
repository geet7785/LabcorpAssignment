package stepdefinitions;

import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ApplyPage;
import pages.CareersPage;
import pages.HomePage;
import utils.DriverFactory;

public class UISteps {
	private HomePage hp= new HomePage(DriverFactory.getDriver());
	private CareersPage cp= new CareersPage(DriverFactory.getDriver());
	private ApplyPage ap= new ApplyPage(DriverFactory.getDriver());
	
	@Given("User launches LabCorp website")
	public void user_launches_labcorp_website() 
	{
		hp.openWebsite();
		hp.acceptCookies();
	}
	
	@When("User clicks on Careers")
	public void user_clicks_on_careers() 
	{
		hp.clickCareers();
	}
	
	@And("User searches for {string}")
	public void user_searches_for(String jobTitle) {
        cp.searchJob(jobTitle);
    }
	
	@And ("User opens the first matching job")
	public void user_opens_the_first_matching_job() 
	{
		cp.openJob("QA Test Automation Developer");
	}
	
	@Then("User verifies Job Title")
	public void user_verifies_job_Title() 
	{
		Assert.assertEquals(cp.getJobTitle(), "QA Test Automation Developer");
	}
	
	@And("User verifies Job Location")
    public void user_verifies_job_location() {
		 cp.clickSeeAll();

		    List<String> locations = cp.getLocations();

		    Assert.assertTrue(locations.contains("Durham, North Carolina, United States of America"));
		    Assert.assertTrue(locations.contains("Remote, United States of America"));

		    cp.closePopup();

    }

    @And("User verifies Job Id")
    public void user_verifies_job_id() {
    	Assert.assertEquals(cp.getJobId(), "2618801");

    }
    @Then("User verifies recruiting message")
    public void user_verifies_recruiting_message() 
    {
    	Assert.assertTrue(cp.getRecruitingMessage().contains("Labcorp is recruiting a QA Test Automation Developer"));
    }
    
    @And("User verifies first job requirement")
    public void user_verified_first_job_requirement() 
    {
    	Assert.assertTrue(
    	        cp.getFirstJobRequirement()
    	          .contains("Develop AI-driven test agents"));
    }
    
    @And("User verifies third job requirement")
    public void user_verified_third_job_requirement() 
    {
    	Assert.assertTrue(
    	        cp.getThirdJobRequirement()
    	          .contains("Integrate test automation solutions"));
    }
    
    @And("User clicks Apply Now")
    public void user_clicks_apply_now() {

        cp.clickApplyNow();

        String parentWindow = DriverFactory.getDriver().getWindowHandle();

        for(String window : DriverFactory.getDriver().getWindowHandles()) {

            if(!window.equals(parentWindow)) {
            	DriverFactory.getDriver().switchTo().window(window);
                break;
            }
        }
    }
    
    @Then("User verifies Apply page is displayed")
    public void user_verifies_apply_page_is_displayed() {

        Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("apply"));
    }
    
    @And("User verifies Job Title on Apply page")
    public void user_verifies_job_title_on_apply_page() {

    	Assert.assertEquals(ap.getApplyJobTitle(),
    	        "QA Test Automation Developer");

    }

}
