package Page;

import static org.testng.Assert.assertEquals;
import java.io.IOException;
import java.util.ArrayList;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class SaveAsDraftPage extends Locators {
	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	CreationOfParentWithChild creationOfParentWithChild;

	public SaveAsDraftPage(WebDriver driver) throws Exception {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
	}

	/**
	 * To Verify Save as Draft functionality
	 * 
	 * @throws IOException
	 * @throws InterruptedException
	 * @author Ganesh
	 *
	 */
	public void add_New_Material_Master_For_Qaa71() throws IOException, InterruptedException {

		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(search);
		common.type(search,"material master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.log("Click on Material Master Tab");
		common.jsClick(materialMaster);

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn); 

		common.waitUntilElementToBeVisible(sequentialFlowWF1);
		common.log("Click on Sequential Flow WF1");
		common.jsClick(sequentialFlowWF1);

		common.waitUntilElementToBeVisible(materialTypeOneColumn);
		common.pause(15);
		ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-392","Material_type");
		common.jsClick(materialTypeOneColumn);
		common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
		common.pause(8);
		common.findElement(materialTypeOneColumn).sendKeys(Keys.DOWN);
		common.findElement(materialTypeOneColumn).sendKeys(Keys.ENTER);
		String getValueOfMaterialType = common.findElement(materialTypeOneColumn).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		common.waitUntilElementToBeVisible(materialGroupOneColumn);
		common.pause(15);
		ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-392","Material Group");
		common.jsClick(materialGroupOneColumn);
		common.findElement(materialGroupOneColumn).sendKeys(getMatrialGroup.get(0));
		common.pause(8);
		common.findElement(materialGroupOneColumn).sendKeys(Keys.DOWN);
		common.findElement(materialGroupOneColumn).sendKeys(Keys.ENTER);
		String getValueOfMaterialGroup = common.findElement(materialGroupOneColumn).getAttribute("value");
		creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
		common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

		common.waitUntilElementToBeVisible(industrySector);
		common.pause(15);
		ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-392","Industry_sector");
		common.jsClick(industrySector);
		common.findElement(industrySector).sendKeys(getIndustryType.get(0));
		common.pause(8);
		common.waitUntilElementToBeVisible(dropValue1);
		common.findElement(industrySector).sendKeys(Keys.DOWN);
		common.findElement(industrySector).sendKeys(Keys.ENTER);
		String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
		creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
		common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

//		common.waitUntilElementToBeVisible(longDescription);
//		common.pause(15);
//		ArrayList<String> getLongDescription = Common.getColumnDataComponentTestData("QAA-TC-392",
//				"Long Description");
//		creationOfParentWithChild.setLongDescription(getLongDescription.get(0));
//		common.findElement(longDescription).sendKeys(creationOfParentWithChild.getLongDescription());
//		common.log("Get Long Description Value: " + getLongDescription.get(0));
//		String getValueOfLongDescription = common.findElement(longDescription).getAttribute("value");
//		common.log("Value under Long Description is " + getValueOfLongDescription);

		common.waitUntilElementToBeVisible(automationNumber);
		common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
		String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
		creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
		common.log("Value under Automation Number: " + getValueOfAutomationNumber);

		common.scrollToElement(maximumStockLevel);
		common.waitUntilElementToBeVisible(maximumStockLevel);
		common.pause(15);
		ArrayList<String> getMaximumStockLevel = Common.getColumnDataComponentTestData("QAA-TC-392",
				"Maximum Stock Level");
		creationOfParentWithChild.setMaximumStockLevel(getMaximumStockLevel.get(0));
		common.jsClick(maximumStockLevel);
		common.findElement(maximumStockLevel).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
		common.log("Get Maximum Stock level Value: " + getMaximumStockLevel.get(0));
		String getValueOfMaximumStockLevel = common.findElement(maximumStockLevel).getAttribute("value");
		common.log("Value under Maximum Stock Level is " + getValueOfMaximumStockLevel);

		common.waitUntilElementToBeVisible(reorderPoint);
		common.pause(15);
		ArrayList<String> getReorderPoint = Common.getColumnDataComponentTestData("QAA-TC-392",
				"Reorder Point");
		creationOfParentWithChild.setMaximumStockLevel(getReorderPoint.get(0));
		common.jsClick(reorderPoint);
		common.findElement(reorderPoint).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
		common.log("Get Reorder point Value: " + getReorderPoint.get(0));
		String getValueOfReordeePoint = common.findElement(reorderPoint).getAttribute("value");
		common.log("Value under Reorder Point is " + getValueOfReordeePoint);

		common.jsClick(volumeUnitField);
		common.fieldClear(volumeUnitField,"Clear the volume unit field");
		common.log("Value for volume Unit");
		common.findElement(volumeUnitField).sendKeys("1");
		common.pause(5);
		common.waitUntilElementToBeVisible(dropValue1);
		common.jsClick(dropValue1);

		if(!common.isElementDisplayed(storageLocation)) {

			common.waitUntilElementToBeVisible(storageDataTabInGrid);
			common.findElementBy(storageDataTabInGrid, "Click on Storage Data Option to open Storage Location").click();
		}

		common.waitUntilElementToBeVisible(storageLocation);
		common.findElementBy(storageLocation, "Click on Storage Location").click();

		common.pause(30);

		common.waitUntilElementToBeVisible(jumpTo);
		common.findElementBy(jumpTo, "Click on Jump To List").click();

		common.waitUntilElementToBeVisible(storageDataUnderList);
		common.log("Click on Storage data Under List");
		common.jsClick(storageDataUnderList);
		
		common.pause(15);

		common.log("Click on Submit Button");
        common.jsClick(submitButton); 

		common.pause(40);

		common.waitUntilElementToBeVisible(dataTab);
		common.waitUntilElementToBeClickable(dataTab);
		common.log("Data tab verified");
	}

	/**
	 * Verify view_ProcessLog_for_that_record
	 */
	public void view_ProcessLog_for_that_record() throws Exception {
		goToFunctionLocationSection();	

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Search the record: "+creationOfParentWithChild.getAutomationNumber());
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.log("Click on apply");
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);

		common.waitUntilElementToBeVisible(getRecordNumber);
		String getUserRecord = getRecordNumber.getText();
		creationOfParentWithChild.setGetRecordNumber(getUserRecord);
		common.log("User record id is: " + getUserRecord);

		common.pause(15);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.jsClick(actionIconForFirstValue); 

        common.waitUntilElementToBeVisible(viewPLog);
        common.log("Click on View Progress Log");
        common.jsClick(viewPLog); 
        common.waitUntilElementToBeVisible(closeIconForProcessLog);


		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.pause(15);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			assertEquals(status, "READY");

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}

	/**
	 * save_As_Draft_From_Reviewers_Account
	 */
	public void save_As_Draft_From_Reviewers_Account(SoftAssert softAssert) throws Exception {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab,"Click on Home tab").click();

		common.waitUntilElementToBeVisible(inboxMenu);
		common.log("Click on Inbox menu");
		common.findElement(inboxMenu).click();
		common.findElement(inboxMenu).click();

		common.waitUntilElementToBeVisible(searchByRecordNumber);
		common.log("Search record: "+creationOfParentWithChild.getGetRecordNumber());
		common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
		common.pause(10);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);

		common.log("Click on action menu for first row");
		common.findElement(firstActionIconForInbox).click();

		common.log("Click on approve");
		common.waitUntilElementToBeVisible(approveBtn);
		common.findElement(approveBtn).click();
		common.pause(10);

		common.waitUntilElementToBeVisible(authorizationGroup);
		ArrayList<String> getAuthorizationGroupValues = Common.getColumnDataComponentTestData("QAA-TC-392","Reviewer/ Authorization Group");
		common.findElement(authorizationGroup).sendKeys(getAuthorizationGroupValues.get(0));
		common.pause(8);
		String getAuthorizationGroup = common.findElement(authorizationGroup).getAttribute("value");
		creationOfParentWithChild.setAuthorizationGroupValue(getAuthorizationGroup);
		common.log("Value under  Authorization Group is " + creationOfParentWithChild.getAuthorizationGroupValue());

		common.log("Click on dropdown button beside approve button.");
		common.waitUntilElementToBeVisible(approveDropDownIcon);
		common.findElement(approveDropDownIcon).click();

		common.pause(10);
		common.waitUntilElementToBeVisible(draft);
		common.log("Click on Save As Draft option");
		common.jsClick(draft);

		common.pause(20);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);

		common.refreshPage();	
		//		common.waitUntilElementToBeVisible(dataTab);
		//		common.findElementBy(dataTab, "Click on Data Tab").click();
		//		common.pause(10);
		//		
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab,"Click on Home tab").click();	

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());

		common.pause(10);
		common.log("Verify the 'Nothing to see here' message after save draft option");
		common.waitUntilElementToBeVisible(nothingToSeeMsg);
		softAssert.assertEquals(common.findElement(nothingToSeeMsg).getText(), "Nothing to see here");

		common.log("Click on the My request Tab");
		common.waitUntilElementToBeVisible(myReqTab);
		common.findElement(myReqTab).click();
		common.pause(5);

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());

		common.pause(10);
		common.waitUntilElementToBeVisible(firstIconMyRequestTab);
		common.log("Click on action menu for first row");
		common.findElement(firstIconMyRequestTab).click();
		common.pause(10);

		common.log("Click on approve");
		common.waitUntilElementToBeVisible(approveBtn);
		common.findElement(approveBtn).click();
		common.pause(10);

		common.log("Verify the data in this field Authorization Group. = Save as draft");
		common.waitUntilElementToBeVisible(authorizationGroup);
		String actualValue  = common.findElement(authorizationGroup).getAttribute("value");
		common.log("authorization group value: "+actualValue);
		String expectedValue = creationOfParentWithChild.getAuthorizationGroupValue();
		softAssert.assertEquals(actualValue, expectedValue , "Save as draft value is found");

		common.waitUntilElementToBeVisible(qualityView);
		ArrayList<String> getQualityView = Common.getColumnDataComponentTestData("QAA-TC-392","Reviewer/ Quality View");
		common.findElement(qualityView).sendKeys(getQualityView.get(0));
		common.pause(8);
		common.findElement(qualityView).sendKeys(Keys.DOWN);
		common.findElement(qualityView).sendKeys(Keys.ENTER);
		String getValueOfQualityView = common.findElement(qualityView).getAttribute("value");
		creationOfParentWithChild.setQualityView(getValueOfQualityView);
		common.log("Value under Quality View is " + creationOfParentWithChild.getQualityView());

//		common.waitUntilElementToBeVisible(materialIsConfigurable);
//		ArrayList<String> materialConfigurables = Common.getColumnDataComponentTestData("QAA-TC-392","Reviewer/ Material is Configurable");
//
//		String materialConfigurable = materialConfigurables.get(0);
//		if(materialConfigurable.contains("Enabled")) {
//			common.findElementBy(materialIsConfigurable ,"Enable the Material Configurale option").click();
//		}

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		//common.findElementBy(approveButtonReviewer, "Click on Approve Button").click();

		common.log("Verify the error Message after Click on Approved Without entering General Item Cat Group Value");
		common.waitUntilElementToBeVisible(errorMessageAfterApprove);		
		softAssert.assertTrue(common.findElement(errorMessageAfterApprove).isDisplayed());

		common.waitUntilElementToBeVisible(closeErrorButton);
		common.findElementBy(closeErrorButton, "Click on Close Error Window Button").click();

		common.waitUntilElementToBeVisible(generalItemCatgroup);
		common.jsClick(generalItemCatgroup);
		ArrayList<String> getGeneralItemCatGroup = Common.getColumnDataComponentTestData("QAA-TC-392","Reviewer/ General Item Cat. Group");
		common.type(generalItemCatgroup,getGeneralItemCatGroup.get(0));
		common.pause(15);
		common.findElement(generalItemCatgroup).sendKeys(Keys.DOWN);
		common.findElement(generalItemCatgroup).sendKeys(Keys.ENTER);
		String getValueOfGeneralItemCatGroup = common.findElement(generalItemCatgroup).getAttribute("value");
		creationOfParentWithChild.setGeneralItemCaGroup(getValueOfGeneralItemCatGroup);
		common.log("Value under General Item Cat Group is " + creationOfParentWithChild.getGeneralItemCaGroup());

		common.pause(20);
		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.jsClick(approveButtonReviewer);
		common.log("Click on Approve Button");
		//common.findElementBy(approveButtonReviewer, "Click on Approve Button").click();
		common.pause(50);
		common.waitUntilElementToBeVisible(homeTab);
	}


	/**
	 * Verify view_ProcessLog_for_that_record
	 */
	public void view_ProcessLog_for_that_record_After_Approve_Record_From_Reviewer(SoftAssert softAssert) throws Exception {

		common.log("Click on the In Progress Tab");
		common.waitUntilElementToBeVisible(inProgressMenu);
		common.findElement(inProgressMenu).click();

		common.log("Enter the record number in search Bar");
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.pause(15);
		common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
		common.pause(20);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.log("Click on action menu for first row");
		common.findElement(firstActionIconForInbox).click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);
		common.pause(15);

		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			if(!common.isElementDisplayed(statusReady)) {
				common.findElement(processLogTitle).click();
			}
			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}

	/* 
	 * 
	 * verify_Save_Draft_Functionality_From_Approvers_Account
	 * 
	 *  
	 *  */

	public void verify_Save_Draft_Functionality_From_Approvers_Account(SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
		common.log("Enter the record number in search Bar");
		common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
		common.pause(10);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.log("Click on action menu for first row");
		common.findElement(firstActionIconForInbox).click();

		common.log("Click on approve");
		common.waitUntilElementToBeVisible(approveBtn);

		common.findElement(approveBtn).click();
		common.pause(5);

		common.log("Verify the data in this field Authorization Group. = Save as draft");
		common.waitUntilElementToBeVisible(authorizationGroup);
		String actualValue  = common.findElement(authorizationGroup).getAttribute("value");
		String expectedValue = creationOfParentWithChild.getAuthorizationGroupValue();
		softAssert.assertEquals(actualValue, expectedValue , "Save as draft value is found");

		common.waitUntilElementToBeVisible(approveButtonApprover);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonApprover);
		//common.findElementBy(approveButtonApprover, "Click on Approve Button").click();
		common.pause(3);

		String successStr = common.findElement(successMessageToast).getText();
		common.log("Message display:  " + successStr);

		common.pause(30);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.pause(10);
	}

	public void view_ProcessLog_of_Data_After_Approval(SoftAssert softAssert) throws Exception {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab,"Click on Data tab").click();
		common.pause(5);
		common.findElement(dataTab).click();
		common.pause(10);

		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(5);

		common.type(search, "Material Master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.pause(10);
		common.waitUntilElementToBeVisible(viewDropDownIcon);
		if (!common.isElementDisplayed(defaultView)) {
			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
			common.pause(2);
			common.findElementBy(defaultViewOption, "Click on Default view option").click();
			common.pause(10);
		}
		common.waitUntilElementToBeVisible(searchButton);
		common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);

		common.pause(5);
		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);
			common.findElement(processLogTitle).click();

			common.pause(10);
			String status = common.findElement(statusCompleted).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "COMPLETED");

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}

	public void goToFunctionLocationSection() throws Exception {
		common.pause(25);
		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.log("Click on Data tab");
		common.pause(10);

		if (!common.isElementDisplayed(defaultView)) {
			common.waitUntilElementToBeVisible(viewDropDownIcon);
			common.jsClick(viewDropDownIcon);
			common.log("Click on view drop down Icon");

			common.pause(20);
			common.waitUntilElementToBeVisible(defaultViewOption);
			common.jsClick(defaultViewOption);
			common.log("Click on Default view option");
		}
	}


}


