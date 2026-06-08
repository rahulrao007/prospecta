package Page;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.PlatformObjectEntity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import junit.framework.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
 
public class CyclicSendForCorrectionPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;
    CreationOfParentWithChild creationOfParentWithChild;
    
    public CyclicSendForCorrectionPage(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        creationOfParentWithChild = new CreationOfParentWithChild();
        loginPage = new LoginPage(driver);
    }
    public void newRecord() {
        common.waitForElementToBeClickable( newRecordBtn, 15).click();
    }
    public void searchFlow() {
        common.waitForElementToBeVisible(flowSearchInputField, 10);
        common.selectValueFromDropdown(flowSearchInputField, "", "India_Bulk_V2");
        
    }
    public void clickFlow() {
        common.waitForElementToBeVisible(Indiabulk, 10);
        common.jsClick(Indiabulk);
    }
    public void materialType() throws Exception {
    	common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        common.waitUntilElementToBeVisible(dropValue);
        common.type(materialType, "ERSA");
        common.waitForElementToBeClickable(sparePartOption, 30);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);
        common.waitUntilElementToBeVisible(automationNumber);
		String automateNum = common.getUniqueNumber_HHmmssddMMyyyy();
		creationOfParentWithChild.setAutomationNumber(automateNum);
		common.log("Automation Number is: " + automateNum);
		common.type(automationNumber, automateNum);
    }
    public void submitButton() {
        common.waitForElementToBeVisible(submitBtn, 100);
        common.waitForElementToBeClickable(submitBtn , 15).click();
    }
    public String searchRecordno() {
    	common.waitUntilElementToBeVisible(successMessageToast);
    	common.refreshPage();
		common.waitUntilElementToBeVisible(dataTab);
		

		common.log("Click on Material Master from left side menus");
		common.waitUntilElementToBeVisible(search);
		common.type(search, "Material Master");

		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.waitUntilElementToBeVisible(viewDropDownIcon);
		if (!common.isElementDisplayed(defaultViewOption)) {

			common.findElementBy(viewDropDownIcon, "Click on dropdown icon to select view").click();
			
			common.findElementBy(defaultViewOption, "Select the default view").click();
			

		}

    	common.waitUntilElementToBeVisible(searchPlaceHolder);
		common.findElementBy(searchPlaceHolder, "Searching newly created record: "+creationOfParentWithChild.getAutomationNumber()).sendKeys(creationOfParentWithChild.getAutomationNumber());
		common.pause(20);
		common.waitUntilElementToBeVisible(applySearch);
		common.findElement(applySearch).click();

		common.log("Record number: "+firstRecord.getText());
		common.waitUntilElementToBeVisible(firstRecord);
		common.waitUntilElementToBeVisible(firstRecord);
		String recordNum = common.findElement(firstRecord).getText();
		creationOfParentWithChild.setGetRecordNumber(recordNum);
		return recordNum;
    }
    
    public void verifyProcessLogs(String taskOwner, String newStep, String actionPerformed, SoftAssert softassert) {
    	
        
      common.log("Opened process log");
        // Pause for stability
        common.waitForElementToBeVisible(taskownerStatus, 40);
        common.waitForElementToBeVisible(stepStatusProcesslog, 40);
        common.waitForElementToBeVisible(actionPerformedststatus, 40);
        
        common.log("Verify task owner");
        common.log("taskownerStatus - "+common.waitForElementToBeVisible(taskownerStatus, 20).getText());
        softassert.assertTrue(common.waitForElementToBeVisible(taskownerStatus, 20).getText().contains(taskOwner), "task owner failed at"+taskownerStatus);
        
        
        
        common.log("Verify  new step");
        common.log("stepStatusProcesslog - "+common.waitForElementToBeVisible(stepStatusProcesslog, 20).getText());
        common.waitForElementToBeVisible(stepStatusProcesslog, 20);
        softassert.assertTrue(common.waitForElementToBeVisible(stepStatusProcesslog, 20).getText().contains(newStep),"task owner failed "+stepStatusProcesslog);
        common.pause(30);
        
        common.log("Verify action performed");
        common.log("stepStatusProcesslog - "+common.waitForElementToBeVisible(actionPerformedststatus, 20).getText());
        common.waitForElementToBeVisible(actionPerformedststatus, 20);
        softassert.assertTrue(common.waitForElementToBeVisible(actionPerformedststatus, 20).getText().contains(actionPerformed),"action performed  failed "+actionPerformedststatus);
        common.pause(30);
        
        
        common.log("Opening process log");
    	common.pause(30);
        // Wait for the dropdown to be visible and clickable
       common.waitForElementToBeVisible(processdropdown, 100); 
      common.waitForElementToBeClickable(processdropdown, 60).click(); 
        
    }
    
    public void clickThreeDotsForRecord() {
    	common.waitForElementToBeVisible(actionIconForFirstValue, 100);
        common.waitForElementToBeClickable(actionIconForFirstValue, 60).click();
    }
    public void viewProcessLog() {
    	common.waitForElementToBeVisible(Viewprocesslogs, 100);
        common.waitForElementToBeClickable(Viewprocesslogs, 60).click();
        common.pause(30);
    }
    public void processLogsDrop() {
    	common.pause(20);
    	if(!common.isElementDisplayed(taskownerStatus)) {
    	common.waitForElementToBeVisible(processdropdown, 100);
        common.waitForElementToBeClickable(processdropdown, 60).click();
    	}
    		
        
    }
    public void closeProcessLogs() {
    	common.log("Closing process logs");
    	try {
    	common.waitForElementToBeClickable(closeIconForProcessLog, 100);
        common.waitForElementToBeClickable(closeIconForProcessLog, 60).click();
    	}
    	catch(Exception e) {
    		common.waitForElementToBeClickable(closeIconForProcessLog, 100);
    		common.jsClick(closeIconForProcessLog);
    	}
    }
    
    public void homeTab() {
    	common.waitForElementToBeVisible(homeTab, 100);
        common.waitForElementToBeClickable(homeTab, 60).click();
    }
    public void taskOptions() {
    	common.pause(30);
    	common.waitForElementToBeVisible(taskoption, 100);
        common.waitForElementToBeClickable(taskoption, 60).click();
        
    }
    public void inboxTab() {
    	common.waitForElementToBeVisible(inboxtab, 100);
    	common.waitForElementToBeClickable(inboxtab, 60).click();
    }
    public void taskSearch() {
    	common.waitForElementToBeVisible(inboxsearch, 100);
    	common.findElementBy(inboxsearch, "Searching created record in Inbox: "+creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
    	common.pause(20);
    }
    
    public void inboxThreedot(String recordNumber) {
//    	common.waitForElementToBeVisible(actionIconForFirstValueReviewer, 100);
//    	common.waitForElementToBeClickable(actionIconForFirstValueReviewer, 15).click();
    	
    	String dynamicXpathForEllipcisIconOfRecordNum="//*[text()=' "+recordNumber+" ']/ancestor::td/preceding-sibling::td//*[contains(@icon,'ellipsis')]";
      	common.waitForElementToBeVisible(dynamicXpathForEllipcisIconOfRecordNum, 100);
    	common.waitForElementToBeClickable(dynamicXpathForEllipcisIconOfRecordNum, 15).click();
  
    }
    public void approve() {
    	common.pause(30);
    	common.waitUntilElementToBeVisible(approveBtn);
        common.log("Approve option available");
        common.jsClick(approveBtn);
    	//common.jsClick(Approvebutton);
    }
    public void approveDropdown() {
    	common.pause(30);
    	common.waitForElementToBeVisible(approveDropDownIcon, 100);
    	common.waitForElementToBeClickable(approveDropDownIcon, 15).click();
    }
    public void sendForCorrection() {
    	common.waitForElementToBeVisible(sendForCorrectionOption, 100);
    	common.waitForElementToBeClickable(sendForCorrectionOption, 15).click();
    	
    }
    public void correctionComment() {
    	common.waitForElementToBeVisible(correctioncomment, 100);
    	common.waitForElementToBeClickable(correctioncomment, 15).click();
    	common.type(correctioncomment, "Bulk");
    }
    public void submitInbox() {
    	common.waitForElementToBeVisible(submitButtonRejectionFlow,100);
    	common.waitForElementToBeClickable(submitButtonRejectionFlow,15).click();
    	common.waitUntilElementToBeInvisible(rejecttsk);
    	common.pause(20);
    	common.refreshPage();
    }
    public void myTask() {
    	common.pause(20);
    	common.waitForElementToBeVisible(myTasks,100);
    	common.waitForElementToBeClickable(myTasks,25);
    	common.jsClick(myTasks);
    }
    public void myTaskSearch() {
    	common.waitForElementToBeVisible(Mytasksearch, 100);
    	common.findElementBy(Mytasksearch, "Searching created record in Mytask: "+creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
    	common.pause(20);
    }
    public void myTaskThreedot(String recordNumber) {
    	
    	String dynamicXpathForEllipcisIconOfRecordNum="//*[text()=' "+recordNumber+" ']/ancestor::td/preceding-sibling::td//*[contains(@icon,'ellipsis')]";
    	try {
    		common.waitForElementToBeVisible(dynamicXpathForEllipcisIconOfRecordNum, 100);
        	common.waitForElementToBeClickable(dynamicXpathForEllipcisIconOfRecordNum, 15).click();
        	}
        	catch(Exception e)
        	{
        		common.log("exception caught in clicking threeDots of My task,retring in catch block "+e);
        		common.waitForElementToBeVisible(dynamicXpathForEllipcisIconOfRecordNum, 100);
             	common.waitForElementToBeClickable(dynamicXpathForEllipcisIconOfRecordNum,25).click();
        	}
    		
    		
//    	try {
//    	common.waitForElementToBeVisible(threeDotsMyTask, 100);
//     	common.waitForElementToBeClickable(threeDotsMyTask,25);
//    	common.jsClick(threeDotsMyTask);
//    	}
//    	catch(Exception e)
//    	{
//    		common.log("exception caught in clicking threeDots of My task,retring in catch block "+e);
//    		common.waitForElementToBeVisible(threeDotsMyTask, 100);
//         	common.waitForElementToBeClickable(threeDotsMyTask,25);
//        	common.jsClick(threeDotsMyTask);
//    	}
    	
    }
    public void mytaskApprove() {
    	try {
//    	common.waitUntilElementToBeVisible(materialType);
    	common.waitForElementToBeVisible(approveBtn, 30);
    	common.waitForElementToBeClickable(approveBtn,25);
        common.jsClick(approveBtn);
    	}
    	catch(Exception e)
    	{
    		common.log("exception caught in clicking approve of My task,retring in catch block "+e);
    		common.pause(40);
    		common.waitForElementToBeVisible(threeDotsMyTask, 100);
         	common.waitForElementToBeClickable(threeDotsMyTask,25);
        	common.jsClick(threeDotsMyTask);
    		common.waitForElementToBeVisible(approveBtn, 100);
        	common.waitForElementToBeClickable(approveBtn,25);
            common.jsClick(approveBtn);
    	}
    }
    public void approveBtn() {
    	common.pause(30);
    	common.waitForElementToBeVisible(approveButton, 100);
    	common.waitForElementToBeClickable(approveButton, 25);
    	common.jsClick(approveButton);
    	common.waitUntilElementToBeVisible(successMessageToast);
    	common.refreshPage();
    }
    
    public void inboxtabTwo() {
    	common.pause(30);
    	common.log("approving from finance");
    	common.waitForElementToBeVisible(inboxtab, 100);
    	common.waitForElementToBeClickable(inboxtab, 60).click();
    }
    public void taskSearchTwo() {
    	common.waitForElementToBeVisible(inboxsearch, 100);
    	common.findElementBy(inboxsearch, "Searching created record in Inbox: "+creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
    	common.pause(30);
    }
    
    public void inboxthreedotTwo() {
    	common.waitForElementToBeVisible(actionIconForFirstValueReviewer, 100);
    	common.pause(30);
    	common.waitForElementToBeClickable(actionIconForFirstValueReviewer, 15);
    	common.jsClick(actionIconForFirstValueReviewer);
    }
    public void approveTwo() {
    	common.pause(30);
    	common.waitUntilElementToBeVisible(approveBtn);
        common.log("Approve option available");
        common.jsClick(approveBtn);
    	//common.jsClick(Approvebutton);
    }
    public void approveButtonTwo() {
    	common.pause(30);
    	common.waitForElementToBeVisible(approveButton, 200);
    	common.waitForElementToBeClickable(approveButton, 20);
    	common.jsClick(approveButton);
    	common.waitUntilElementToBeVisible(successMessageToast);
    	common.refreshPage();
    }
    public void inboxtabThree() {
    	common.waitForElementToBeVisible(inboxtab, 100);
    	common.waitForElementToBeClickable(inboxtab, 60).click();
    }
    public void tasksearchThree() {
    	common.log("searching the search textbox");
    	common.waitForElementToBeVisible(inboxsearch, 100);
    	common.log("sending record number in text box as : "+creationOfParentWithChild.getGetRecordNumber());
    	common.findElementBy(inboxsearch, "Searching created record in Inbox: "+creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
    	common.pause(30);
    }
    
    public void inboxthreedotThree(String recordNumber) {
    	String dynamicXpathForEllipcisIconOfRecordNum="//*[text()=' "+recordNumber+" ']/ancestor::td/preceding-sibling::td//*[contains(@icon,'ellipsis')]";
      	common.waitForElementToBeVisible(dynamicXpathForEllipcisIconOfRecordNum, 100);
    	common.waitForElementToBeClickable(dynamicXpathForEllipcisIconOfRecordNum, 15).click();
  
    }
    public void approvethree() {
//    	common.waitForElementToBeVisible(materialType, 100);
    	common.pause(30);
    	common.waitUntilElementToBeVisible(approveDropdown);
        common.log("Approve option available");
        common.jsClick(approveDropdown);
    	//common.jsClick(Approvebutton);
    }
    
    public void approveButtonThree() {
    	//common.waitForElementToBeVisible(materialType, 100);
    	common.waitForElementToBeVisible(approveButton, 200);
    	common.waitForElementToBeClickable(approveButton, 20);
    	common.jsClick(approveButton);
    	common.waitUntilElementToBeVisible(successMessageToast);
    	common.refreshPage();
    }
    	
    
    	public void sendforCorrectiontwo(SoftAssert softAssert) {
        	common.waitForElementToBeVisible(sendForCorrectionOption, 100);
        	common.waitForElementToBeClickable(sendForCorrectionOption, 15);
        	common.jsClick(sendForCorrectionOption);
        	common.pause(30);
        	common.waitForElementToBeVisible(SentforCorrectionStep, 20).click();
            softAssert.assertEquals(common.waitUntilElementToBeVisible(ChgInitiator).isDisplayed(), true, "The user ChgInitiator is displayed");
            softAssert.assertEquals(common.waitUntilElementToBeVisible(ChgFinanceStep).isDisplayed(), true, "The user ChgFinanceStep is displayed");
    }
    public void rejectionClosetab() {
    	common.waitForElementToBeVisible(CrossRejectTask, 100);
    	common.waitForElementToBeClickable(CrossRejectTask, 20);
    	common.jsClick(CrossRejectTask);
    }
    public void sendforCorrectionthree(SoftAssert softAssert) {
    	common.waitForElementToBeVisible(sendForCorrectionOption, 100);
    	common.waitForElementToBeClickable(sendForCorrectionOption, 15).click();
    	common.pause(20);
    	common.waitForElementToBeVisible(SentforCorrectionStep, 20);
    	common.jsClick(SentforCorrectionStep);
        softAssert.assertEquals(common.waitUntilElementToBeVisible(ChgInitiator).isDisplayed(), true, "The user ChgInitiator is displayed");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(ChgQuality).isDisplayed(), true, "The user ChgFinanceStep is displayed");
        common.pause(20);
        common.waitForElementToBeClickable(ChgQuality, 20);
        common.jsClick(ChgQuality);
}
    public void searchRecordNumber() {
    	common.pause(30);
    	common.waitForElementToBeVisible(searchingRecordNumber, 100);
    	common.findElementBy(searchingRecordNumber, "Searching created record in Inbox: "+creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
    	common.jsClick(searchingRecordNumber);
    }
    
    public void goTorocessLogsFromInbox() {
    	common.waitForElementToBeVisible(viewProcessLogOption, 20);
    	common.waitForElementToBeClickable(viewProcessLogOption, 20).click();
    	common.log("open process logs");
    	
    	}
    public void clickMaterialMaster() {
    	common.waitForElementToBeVisible(materialMaster, 100);
    	common.waitForElementToBeClickable(materialMaster, 20).click();
    	common.pause(20);
    }
    
//    //Second step  processlog
//    
//    public String searchRecordnoTwo() {
//    	common.waitUntilElementToBeVisible(successMessageToast);
//    	common.refreshPage();
//		common.waitUntilElementToBeVisible(dataTab);
//		
//
//		common.log("Click on Material Master from left side menus");
//		common.waitUntilElementToBeVisible(search);
//		common.type(search, "Material Master");
//
//		common.waitUntilElementToBeVisible(materialMaster);
//		common.findElement(materialMaster).click();
//		common.waitUntilElementToBeVisible(viewDropDownIcon);
//		if (!common.isElementDisplayed(defaultViewOption)) {
//
//			common.findElementBy(viewDropDownIcon, "Click on dropdown icon to select view").click();
//			
//			common.findElementBy(defaultViewOption, "Select the default view").click();
//			
//
//		}
//
//    	common.waitUntilElementToBeVisible(searchPlaceHolder);
//		common.findElementBy(searchPlaceHolder, "Searching newly created record: "+creationOfParentWithChild.getAutomationNumber()).sendKeys(creationOfParentWithChild.getAutomationNumber());
//		common.pause(20);
//		common.waitUntilElementToBeVisible(applySearch);
//		common.findElement(applySearch).click();
//
//		common.log("Record number: "+firstRecord.getText());
//		common.waitUntilElementToBeVisible(firstRecord);
//		common.waitUntilElementToBeVisible(firstRecord);
//		String recordNum = common.findElement(firstRecord).getText();
//		creationOfParentWithChild.setGetRecordNumber(recordNum);
//		return recordNum;
//    }
//    
//    public void clickThreeDotsForRecordTwo() {
//    	common.waitForElementToBeVisible(actionIconForFirstValue, 100);
//        common.waitForElementToBeClickable(actionIconForFirstValue, 60).click();
//    }
//    public void viewProcessLogTwo() {
//    	common.waitForElementToBeVisible(Viewprocesslogs, 100);
//        common.waitForElementToBeClickable(Viewprocesslogs, 60).click();
//        common.pause(30);
//    }
//    public void processLogsDropTwo() {
//    	common.waitForElementToBeVisible(processdropdown, 100);
//        common.waitForElementToBeClickable(processdropdown, 60).click();
//        
//        common.pause(30);
//    }
//    public void closeProcessLogsTwo() {
//    	common.waitForElementToBeVisible(closeIconForProcessLog, 100);
//        common.waitForElementToBeClickable(closeIconForProcessLog, 60).click();
//    }
//    //view processlogs three step
//    public String searchRecordnoThree() {
//    	common.waitUntilElementToBeVisible(successMessageToast);
//    	common.refreshPage();
//		common.waitUntilElementToBeVisible(dataTab);
//		
//
//		common.log("Click on Material Master from left side menus");
//		common.waitUntilElementToBeVisible(search);
//		common.type(search, "Material Master");
//
//		common.waitUntilElementToBeVisible(materialMaster);
//		common.findElement(materialMaster).click();
//		common.waitUntilElementToBeVisible(viewDropDownIcon);
//		if (!common.isElementDisplayed(defaultViewOption)) {
//
//			common.findElementBy(viewDropDownIcon, "Click on dropdown icon to select view").click();
//			
//			common.findElementBy(defaultViewOption, "Select the default view").click();
//			
//
//		}
//
//    	common.waitUntilElementToBeVisible(searchPlaceHolder);
//		common.findElementBy(searchPlaceHolder, "Searching newly created record: "+creationOfParentWithChild.getAutomationNumber()).sendKeys(creationOfParentWithChild.getAutomationNumber());
//		common.pause(20);
//		common.waitUntilElementToBeVisible(applySearch);
//		common.findElement(applySearch).click();
//
//		common.log("Record number: "+firstRecord.getText());
//		common.waitUntilElementToBeVisible(firstRecord);
//		common.waitUntilElementToBeVisible(firstRecord);
//		String recordNum = common.findElement(firstRecord).getText();
//		creationOfParentWithChild.setGetRecordNumber(recordNum);
//		return recordNum;
//    }
//    
//    public void clickThreeDotsForRecordThree() {
//    	common.waitForElementToBeVisible(actionIconForFirstValue, 100);
//        common.waitForElementToBeClickable(actionIconForFirstValue, 60).click();
//    }
//    public void viewProcessLogThree() {
//    	common.waitForElementToBeVisible(Viewprocesslogs, 100);
//        common.waitForElementToBeClickable(Viewprocesslogs, 60).click();
//        common.pause(30);
//    }
//    public void processLogsDropThree() {
//    	common.waitForElementToBeVisible(processdropdown, 100);
//        common.waitForElementToBeClickable(processdropdown, 60).click();
//        
//        common.pause(30);
//    }
//    public void closeProcessLogsThree() {
//    	common.waitForElementToBeVisible(closeIconForProcessLog, 100);
//        common.waitForElementToBeClickable(closeIconForProcessLog, 60).click();
//    }
//    //view processlogs step four
//    public String searchRecordnoFour() {
//    	common.waitUntilElementToBeVisible(successMessageToast);
//    	common.refreshPage();
//		common.waitUntilElementToBeVisible(dataTab);
//		
//
//		common.log("Click on Material Master from left side menus");
//		common.waitUntilElementToBeVisible(search);
//		common.type(search, "Material Master");
//
//		common.waitUntilElementToBeVisible(materialMaster);
//		common.findElement(materialMaster).click();
//		common.waitUntilElementToBeVisible(viewDropDownIcon);
//		if (!common.isElementDisplayed(defaultViewOption)) {
//
//			common.findElementBy(viewDropDownIcon, "Click on dropdown icon to select view").click();
//			
//			common.findElementBy(defaultViewOption, "Select the default view").click();
//			
//
//		}
//
//    	common.waitUntilElementToBeVisible(searchPlaceHolder);
//		common.findElementBy(searchPlaceHolder, "Searching newly created record: "+creationOfParentWithChild.getAutomationNumber()).sendKeys(creationOfParentWithChild.getAutomationNumber());
//		common.pause(20);
//		common.waitUntilElementToBeVisible(applySearch);
//		common.findElement(applySearch).click();
//
//		common.log("Record number: "+firstRecord.getText());
//		common.waitUntilElementToBeVisible(firstRecord);
//		common.waitUntilElementToBeVisible(firstRecord);
//		String recordNum = common.findElement(firstRecord).getText();
//		creationOfParentWithChild.setGetRecordNumber(recordNum);
//		return recordNum;
//    }
//    
//    public void clickThreeDotsForRecordFour() {
//    	common.waitForElementToBeVisible(actionIconForFirstValue, 100);
//        common.waitForElementToBeClickable(actionIconForFirstValue, 60).click();
//    }
//    public void viewProcessLogFour() {
//    	common.waitForElementToBeVisible(Viewprocesslogs, 100);
//        common.waitForElementToBeClickable(Viewprocesslogs, 60).click();
//        common.pause(30);
//    }
//    public void processLogsDropFour() {
//    	common.waitForElementToBeVisible(processdropdown, 100);
//        common.waitForElementToBeClickable(processdropdown, 60).click();
//        
//        common.pause(30);
//    }
//    public void closeProcessLogsFour() {
//    	common.waitForElementToBeVisible(closeIconForProcessLog, 100);
//        common.waitForElementToBeClickable(closeIconForProcessLog, 60).click();
//    }
    
    
    public void selectDropDownValue(String value ,String feildName) {
    	String dynamicXpath="//p[normalize-space()='"+feildName+"']/parent::*/parent::*/parent::*//div/input | /p[normalize-space()='"+feildName+"']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]";
    	common.waitForElementToBeVisible(dynamicXpath, 20);
    	common.waitForElementToBeClickable(dynamicXpath, 20).click();
    	WebElement typeOfField=driver.findElement(By.xpath(dynamicXpath));
    	common.type(typeOfField,value);
    	common.waitUntilElementToBeVisible(optionValue);
        common.waitForElementToBeClickable(optionValue, 30);
        
        common.jsClick(optionValue);
    }
}