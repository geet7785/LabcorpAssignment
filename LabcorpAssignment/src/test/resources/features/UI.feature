Feature: LabCorp Careers

  Scenario: Verify Job Details

Given User launches LabCorp website
When User clicks on Careers
And User searches for "QA Test Automation Developer"
And User opens the first matching job
Then User verifies Job Title
And User verifies Job Location
And User verifies Job Id
Then User verifies recruiting message
And User verifies first job requirement
And User verifies third job requirement
And User clicks Apply Now
Then User verifies Apply page is displayed
And User verifies Job Title on Apply page