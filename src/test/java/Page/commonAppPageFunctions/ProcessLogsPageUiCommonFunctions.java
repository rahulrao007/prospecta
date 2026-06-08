package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;


public class ProcessLogsPageUiCommonFunctions extends Locators {

    Common common;

    public ProcessLogsPageUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    
    public void openProcessLogsDropDownForLatestChange() {
    	common.pause(20);
    	if(!common.isElementDisplayed(processLogExpandedOrNot)) {
    	common.waitForElementToBeVisible(processdropdown, 100);
        common.waitForElementToBeClickable(processdropdown, 60).click();
    	}
    		
        
    }
    
    public void verifyProcessLogsForLatestEntry(String taskOwner, String newStep, String actionPerformed, SoftAssert softassert) {
    	
        
        common.log("Opened process log");
          // Pause for stability
          common.waitForElementToBeVisible(taskownerStatus, 40);
          common.waitForElementToBeVisible(stepStatusProcesslog, 40);
          common.waitForElementToBeVisible(actionPerformedststatus, 40);
          
          common.log("Verify task owner");
          common.log("taskownerStatus - "+common.waitForElementToBeVisible(taskownerStatus, 20).getText());
          softassert.assertTrue(common.waitForElementToBeVisible(taskownerStatus, 20).getText().contains(taskOwner), "task owner failed as actual is : "+taskownerStatus.getText()+" , which does not contains : "+taskOwner);
          
          
          
          common.log("Verify  new step");
          common.log("stepStatusProcesslog - "+common.waitForElementToBeVisible(stepStatusProcesslog, 20).getText());
          common.waitForElementToBeVisible(stepStatusProcesslog, 20);
          softassert.assertTrue(common.waitForElementToBeVisible(stepStatusProcesslog, 20).getText().contains(newStep),"new step failed as actual is : "+stepStatusProcesslog.getText()+" , which does not contains : "+newStep);
        
          
          common.log("Verify action performed");
          common.log("stepStatusProcesslog - "+common.waitForElementToBeVisible(actionPerformedststatus, 20).getText());
          common.waitForElementToBeVisible(actionPerformedststatus, 20);
          softassert.assertTrue(common.waitForElementToBeVisible(actionPerformedststatus, 20).getText().contains(actionPerformed),"action performed failed as actual is : "+actionPerformedststatus.getText()+" , which does not contains : "+actionPerformed);
          
      }
    
    public void closeProcessLogs()
    {
    	common.waitForElementToBeClickable(closeIconForProcessLog, 30);
    	common.jsClick(closeIconForProcessLog);
    }
      
   
}
