package Page;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class CountUpdateTaskFolderVerificationPage extends Locators {
	
	 Common common;
	    IAuthenticationService authenticationService;
	    IEnvironmentService environmentService;
	    CreationOfParentWithChild creationOfParentWithChild;

	    public CountUpdateTaskFolderVerificationPage(WebDriver driver) {
	        super(driver);
	        common = new Common(driver);
	        PageFactory.initElements(this.driver, this);
	        authenticationService = new AuthenticationService();
	        environmentService = new EnvironmentService();
	        creationOfParentWithChild = new CreationOfParentWithChild();
	    }
	    
	    public void goToDifferentTasksTab(String differentTasksName) {
	    	String dynamicTasksTabElement = "//div[(contains(text(),'"+differentTasksName+"'))]";
	    	WebElement taskTabElement = driver.findElement(By.xpath(dynamicTasksTabElement));
	    	common.waitForElementToBeClickable(taskTabElement,40);
	    	common.jsClick(taskTabElement);
	    	common.waitForElementToBeInvisible(searchPlaceHolder, 20);
	    	common.log("Click on "+taskTabElement);
	    }

	    
	    public String enterDataInRecord() throws Exception { 
	    	common.waitUntilElementToBeClickable(materialType).click();
	    	common.findElement(materialType).sendKeys("ERSA");
	    	common.log("Click on Material Field and entered ERSA");
	    	try{
	    		common.waitUntilElementToBeClickable(sparePartMaterialOption).click();
		    	common.log("Click on ERSA dropdown value");
	    	}
	    	catch(StaleElementReferenceException e) {
	    		common.log("StaleElementReferenceException caught in element:"+sparePartMaterialOption );
	    		common.waitUntilElementToBeClickable(sparePartMaterialOption).click();
		    	common.log("Click on ERSA dropdown value");
	    	}
	    	
	    	common.waitUntilElementToBeClickable(automationNumberField).click();
			String generateAutomatedNumber = common.getUniqueNumber_HHmmssddMMyyyy();
	    	common.findElement(automationNumberField).sendKeys(generateAutomatedNumber);
	    	common.log("Click on the Automate Number Field and entered: "+generateAutomatedNumber);
	    	common.waitUntilElementToBeClickable(submitBtn).click();
	    	common.log("Click on Submit button");
	    	common.waitUntilElementToBeVisible(recordCreationSuccessfully);
	    	common.log("Verified record creation ws successfull");
	    	common.refreshPage();
	    	return generateAutomatedNumber;
	    }
	    
	    public void searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(String createdRecordNumber) {
	    	common.waitUntilElementToBeClickable(searchBoxInboxMenu);
	    	common.jsClick(searchBoxInboxMenu);
	    	common.findElement(searchBoxInboxMenu).sendKeys(createdRecordNumber);
	    	common.log("Click on Search and eneter record number: "+createdRecordNumber);
	    	common.pause(10);
	    	String dynamicRecordElipsisIcon = "//p[normalize-space()='"+createdRecordNumber+"']/ancestor::tr//mat-icon";
	    	common.waitForElementToBeClickable(dynamicRecordElipsisIcon,20).click();
	    	common.log("Click on the elipsis icon");
	    }
	    
	    public void performActionsOnCreatedRecord(String actionButton) {
	    	String dynamicActionButtonXpath = "//button[contains(normalize-space(),'"+actionButton+"')]";
	    	common.waitForElementToBeClickable(dynamicActionButtonXpath, 30).click();
	    	common.log("Click on the "+actionButton);
	    }
	    
	    public void sendCreatedRecordForCorrection() {
	    	common.waitUntilElementToBeClickable(approveBtnDownArrow).click();
	    	common.log("Click on the Arrow button");
			common.waitForElementToBeVisible(headerData,30);
	    	common.waitUntilElementToBeClickable(sendForCorrectionOption).click();
	    	common.log("Click on the Send For Correction button");
	    	common.waitUntilElementToBeClickable(sendForCorrectionToStepButton).click();
	    	//common.waitUntilElementToBeClickable(reviewerSendForCorrection).click();

	    	common.log("Click on the Send For Correction to Step button and chosed Reviewer");
	    	common.waitUntilElementToBeClickable(enterTextForRejection).click();
	    	common.findElement(enterTextForRejection).sendKeys("Rejected for automation purpose");
	    	common.log("Click on the Comments and entered Rejected for automation purpose");
	    	common.waitUntilElementToBeClickable(submitButtonRejectionFlow).click();
	    	common.log("Click on the Submit button");
	    } 
	    
	    public int getCurrentCountOfTotalRecordsInDifferentTasks() {
	    	common.waitUntilElementToBeVisible(totalRecordsInTasks);
	    	common.waitForElementToBeVisible(totalRecordsInTasks, 25);
	    	String totalCountText = common.findElement(totalRecordsInTasks).getText(); 
	    	common.log("Total records are: "+totalCountText);
	        String[] parts = totalCountText.split("of");
	        String totalCountStr = parts[1].trim();
	        int totalCount = Integer.parseInt(totalCountStr);
	        common.log("Total:"+totalCount);       
	        return totalCount;
	    }
	    
	    public void enterDetailsForDelegate() {
	    	common.waitUntilElementToBeClickable(selectUserDropdown).click();
	    	common.findElement(selectUserDropdown).sendKeys("Automate_AT85_Initiator@yopmail.com");
	    	common.log("Click on Select User and entered Automate_AT85_Initiator@yopmail.com");
	    	common.waitUntilElementToBeClickable(at85Initiator).click();
	    	common.log("Click on AT85 Initiator");
	    	common.waitUntilElementToBeClickable(commentBox).click();
	    	common.findElement(commentBox).sendKeys("Delegated for automation purpose");
	    	common.log("Click on AT85 Initiator and enetered: Delegated for automation purpose");
	    	common.waitUntilElementToBeClickable(confirmBtn).click();
	    	common.log("Click on Confirm button");
	    	common.waitUntilElementToBeVisible(recordDelegatedSuccessfully);
	    	common.log("Record has been delegated successfully");
	    	common.refreshPage();
	    }
	    
	    public void verifyRecordGotDelegatedSucessfully(String createdRecordNumber, SoftAssert softAssert) {
	    	String dynamicRecordNumberXpath= "//p[normalize-space()='"+createdRecordNumber+"']";
	    	boolean isCreatedRecordVisible = common.waitForElementToBeVisible(dynamicRecordNumberXpath,30).isDisplayed();
	    	softAssert.assertTrue(isCreatedRecordVisible,"Record should be present, but it was not found");
	    	common.log("Tasks Folder is present");
	    }
	    
	    public void reassignCreatedRecord() {
	    	common.keyPressUsingActionClass(Keys.ESCAPE);
	    	try{
	    		common.waitUntilElementToBeClickable(reassignIcon).click();
		    	common.log("Click on the Reassign icon");
	    	}
	    	catch(StaleElementReferenceException e) {
	    		common.log("StaleElementReferenceException caught in element: "+reassignIcon);
	    		common.waitUntilElementToBeClickable(reassignIcon).click();
		    	common.log("Click on the Reassign icon");
	    	}
	    	common.waitUntilElementToBeClickable(at85Admin).click();
	    	common.log("Click on the AT85Admin");
	    	common.waitUntilElementToBeClickable(confirmCancelPopup).click();
	    	common.log("Click on the Confirm icon");
	    	common.waitForElementToBeVisible(recordReassignSuccessfully,30);
	    	common.log("Record has been Reassigned successfully");
	    }
	    
	    public void verifyTotalCountUpdateInMyTasks(int initialCountOfRecordsInInbox, int updatedCountOfRecordsInInbox, SoftAssert softAssert) {
	    		softAssert.assertTrue(updatedCountOfRecordsInInbox > initialCountOfRecordsInInbox,"Count increased");
	            common.log("Verified that the Updated Total count in inbox is:"+updatedCountOfRecordsInInbox+" and the Initial Total Count was: "+initialCountOfRecordsInInbox);    
	    } 
	    
	    public void goToHomeTab() {
	    	common.waitUntilElementToBeClickable(homeTab).click();
	    	common.log("Click on Home Tab");
	    }
	    

	    public void clickOnCrossIconForAutoClaim() {
	    	common.waitUntilElementToBeClickable(crossIconNewRecord).click();
	    	common.log("Click on the cross icon");
			common.waitForElementToBeClickable(confirmCancelPopup,30).click();
	    	common.waitUntilElementToBeVisible(recordAutoClaimedSuccessfully);
	    	common.log("Record has been auto claimed successfully");
	    }
	   
	    
}

