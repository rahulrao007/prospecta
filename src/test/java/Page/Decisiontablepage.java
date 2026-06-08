package Page;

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

public class Decisiontablepage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;

    CreationOfParentWithChild creationOfParentWithChild;
    private WebDriver getIndustrySector;


    public Decisiontablepage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);

        authenticationService = new AuthenticationService();

        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void verify_Decision_Rule_Creation(SoftAssert softAssert, String excelTab) throws IOException {
        common.pause(20);
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.log("Click on Material Master Data Tab");
        common.pause(10);
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(10);
        common.waitUntilElementToBeVisible(Decisiontableautomation);
        common.jsClick(Decisiontableautomation);
        //common.jsClick(Decisiontableautomation);
        common.log("Clicked on flow DecisionTableAutomation");
        common.pause(20);

        // Material type
        common.waitUntilElementToBeVisible(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-457", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(20);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-457", "Industry Sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(8);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

        common.log("Value for volume Unit");
        common.jsClick(volumeUnitField);
        common.fieldClear(volumeUnitField,"Clear the volume unit field");
        common.findElement(volumeUnitField).sendKeys("1");
        common.pause(15);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);


        if (!common.isElementDisplayed(storageLocation)) {
            common.log("Click on Storage Data");
            common.jsClick(storageData);
            common.pause(5);
            common.waitUntilElementToBeVisible(storageLocation);
        }
        common.log("Click on Storage Location");
        common.findElement(storageLocation).click();
        common.pause(5);
        common.jsClick(storageLocation);
        common.pause(10);
        common.waitUntilElementToBeVisible(inputStorageBin);
        common.pause(15);

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(20);

        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");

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


    public String view_ProcessLog_For_That_Record(SoftAssert softAssert) throws Exception {
        goToFunctionLocationSection();
        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(50);
        common.waitUntilElementToBeVisible(getRecordNumber);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("<b>User record id is: " + getUserRecord + "</b>");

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

            common.pause(5);
            String status = common.findElement(statusCreated).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "Created");

            common.log("Close View process log page ");
            common.jsClick(crossP);
            common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }
        return getUserRecord;

    }

    public void verify_Decision_Rule_Creation_With_New_Data(SoftAssert softAssert, String excelTab) throws IOException {

        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(30);
        common.waitUntilElementToBeVisible(Decisiontableautomation);
        common.log("Click on Decision Table Automation");
        common.jsClick(Decisiontableautomation);
        common.log("Clicked on flow ");

        // Material type
        common.waitUntilElementToBeVisible(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-457", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(1));
        common.pause(20);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-457", "Industry Sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(1));
        common.pause(20);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

        common.log("Select value for volume Unit");
        common.fieldClear(volumeUnitField, "Clearing Volume Unit field");
        volumeUnitField.sendKeys("1");
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);

        if (!common.isElementDisplayed(storageLocation)) {
            common.findElementBy(storageData, "Click on Storage Data").click();

            common.waitUntilElementToBeVisible(storageLocation);
            common.log("Click on Storage Location");
            common.jsClick(storageLocation);
            common.waitUntilElementToBeVisible(inputStorageBin);
        }

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(dataTab,20);
        common.jsClick(dataTab);
        common.log("Data tab verified");

    }

    public String view_ProcessLog_For_That_Record_With_New_Data(SoftAssert softAssert) throws Exception {
        goToFunctionLocationSection();
        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(50);
        common.waitUntilElementToBeVisible(getRecordNumber);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("<b>User record id is: " + getUserRecord + "</b>");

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

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "Ready");

            common.log("Close View process log page ");
            common.jsClick(crossP);
            common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }
        return getUserRecord;

    }

    public void send_For_Correction_From_Reviewer(String recordNumber, SoftAssert softAssert)
            throws Exception {
        /* XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_506"); */

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action menu for first row").click();
        common.pause(10);

        common.jsClick(approveBtn);
        common.pause(10);
        common.jsClick(approveBtnDownArrow);
        common.pause(10);
        common.jsClick(sendForCorrectionButton);
        common.pause(10);

        common.log("Enter rejection comment");
        common.findElement(rejectionCommentBox).sendKeys("Rejected new record");

        common.log("Click on Submit for rejection Flow");
        common.findElement(submitButtonRejectionFlow).click();
        common.pause(20);

    }

    public void clearAllFieldData() {
        common.fieldClear(materialType, "");
        common.fieldClear(industrySector, "");
        common.pause(10);
    }

    public void verify_Rejected_Record_Approval_At_Initiator(String recordNumber, SoftAssert softAssert)
            throws Exception {

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(myReqTab);
        common.findElementBy(inboxMenu, "Click on My Req menu").click();
        common.findElement(myReqTab).click();
        common.jsClick(myReqTab);
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.findElementBy(firstIconMyRequestTab, "Click on first value action icon").click();

        common.pause(10);

        common.jsClick(approveBtn);
        common.pause(40);


        clearAllFieldData();

        // Material type
        common.waitUntilElementToBeVisible(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-457", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(2));
        common.pause(20);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        // Industry Scetor
        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-457", "Industry Sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(2));
        common.pause(20);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());
        common.pause(10);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();
        common.pause(20);

    }

    public void verify_Rejected_Record_Approval_At_Approver(String recordNumber, SoftAssert softAssert)
            throws Exception {
        /* XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_506"); */

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.pause(10);

        common.jsClick(approveBtn);
        common.pause(30);

        common.waitUntilElementToBeVisible(generalItemCatGroupInput);
        common.jsClick(generalItemCatGroupInput);
        common.pause(10);
        common.log("Enter value in General Item Category Group: 0004 -- Make to order/Assem.");
        common.type(generalItemCatGroupInput, "0004");
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(generalItemCatGroupInput).sendKeys(Keys.DOWN);
        common.findElement(generalItemCatGroupInput).sendKeys(Keys.ENTER);
        common.pause(20);

        common.waitUntilElementToBeVisible(Matisconfigurable);
        common.findElementBy(Matisconfigurable, "Verify enabled material is configurable checkbox");
        common.jsClick(Matisconfigurable);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.pause(10);
    }

    public String view_Process_Logs_App(SoftAssert softAssert, String secondrecordNumber) {

        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data Tab");
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(10);

        common.type(search, "Material Master");
        common.pause(10);
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.log("Click on Material Master Data Tab");
        common.pause(10);

        common.findElementBy(searchPlaceHolder,
                "Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.jsClick(applySearch);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(5);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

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
        return secondrecordNumber;

    }

    public void all_Field_Summary_Verification(SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        // Material Type
        common.log("Verifying Material Type shown correct in Sunmmary form "
                + creationOfParentWithChild.getMaterialType());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        // Industry Sector
        common.log("Verifying Industry Sector shown correct in Sunmmary form "
                + creationOfParentWithChild.getIndustrySector());
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySec.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        // Volume unit
        common.log("Verifying Volume unit shown correct in Sunmmary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value"),
                "Volume unit in form :  " + creationOfParentWithChild.getVolumeUnit());
    }

    public void summary_Verification(SoftAssert softAssert) throws Exception {
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(Decisiontableautomation);
        common.jsClick(Decisiontableautomation);
        common.log("Click on Decision Type Automation Flow");

        common.pause(50);
        all_Field_Summary_Verification(softAssert);

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.log("Click on Close Button");
    }

}
