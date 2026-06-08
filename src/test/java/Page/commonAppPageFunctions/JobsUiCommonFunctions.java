package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Page.ValidationData;

public class JobsUiCommonFunctions extends Locators{

	Common common;
    public JobsUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

    
    public void searchPackagesinjobs(String packageName) {
	    common.waitForElementToBeClickable(jobsIcon,10).click();
	    common.waitForElementToBeClickable(JobSearch,10).click();
	    common.type(JobSearch,packageName);
    	WebElement job = common.waitUntilElementToBeVisible(jobComplete);
	    String jobStatus = job.getText();
	    int retry = 0;
	    
	    common.log("This is jobstatus: "+jobStatus);
	    
	     
	    while(jobStatus.equals("RUNNING")) {
	    	
	    	
		    common.waitForElementToBeClickable(JobSearch,10).click();
		    common.type(JobSearch,packageName);
	    	job = common.waitUntilElementToBeClickable(jobComplete);
	    	jobStatus = job.getText();
	    	if(jobStatus.equals("COMPLETED")) {
	    		break;
	    	}else {
	    		common.pause(10);
	    		common.waitForElementToBeClickable(upcomingJob,10).click();
	    		retry++;
	    		common.waitForElementToBeClickable(currentJob, 10).click();
	    	}
	    	
	    	if(retry >= 10) {
	    		break;
	    	}
	    }
	    if(jobStatus.equals("COMPLETED")) {
	    	common.log("package completed");
	    }else if(jobStatus.equals("FAILED")){
	    	common.log("package failed");
	    }else {
	    	common.log("something went wrong");
	    }
	    common.pause(10);
	    common.waitForElementToBeClickable(closeBtn,30).click();
	    
        }
    
    public void clickOnJob() {
    	common.waitUntilElementToBeClickable(jobsIcon).click();
    	common.log("Click on Job icon");
    }
    
    public void verifyJobProcessMessageAndStatus(String className, SoftAssert softAssert) {
    	WebElement dynamicJobMessage = common.waitForElementToBeVisible("(//tr//p[contains(text(),'Syncing "+className+" under 001')])[1]", 30);
    	softAssert.assertTrue(dynamicJobMessage.isDisplayed(), "Job notification is not visible");
    	common.log("Job notification is visible");
    	
    	for (int i = 0; i < 10; i++) {
    		WebElement dynamicStatusIcon = common.waitForElementToBeVisible("(//tr//p[contains(text(),'Syncing "+className+" under 001')])[1]/ancestor::td/following-sibling::td//span", 10);
    		String statusText = dynamicStatusIcon.getText().trim();
    		common.log("Current job status: " + statusText);
    		
    		if ("COMPLETED".equalsIgnoreCase(statusText)) {
    			common.log("Job status changed to Completed.");
    			break;
    			} else if ("RUNNING".equalsIgnoreCase(statusText)) {
    				common.log("Job is still running.");
    		        common.waitUntilElementToBeClickable(upcomingJob).click();
    		        common.log("Click on Upcoming Job Section");
    		        common.pause(10);
    		        common.waitUntilElementToBeClickable(currentJob).click();
                    common.log("Click on Current Job Section");
    		        }
    		}
    	WebElement dynamicStatusIcon = common.waitForElementToBeVisible("(//tr//p[contains(text(),'Syncing "+className+" under 001')])[1]/ancestor::td/following-sibling::td//span", 10);
    	String finalStatus = dynamicStatusIcon.getText().trim();
    	softAssert.assertEquals(finalStatus, "COMPLETED", "Job status did not match 'COMPLETED'.");
		common.log("Job process have been Completed.");
    	}
    
    public void closeJobSection() {
    	common.waitUntilElementToBeClickable(closeJobsIcon).click();
    	common.log("Click on Cross icon and closed Job section");
    }

}