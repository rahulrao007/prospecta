package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import junit.framework.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class CopyFromPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;
    String sapNumber;

    public CopyFromPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        creationOfParentWithChild = new CreationOfParentWithChild();


    }

    public void copy_Data_From_Existing_Record(SoftAssert softAssert) throws IOException {

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master Tab");
        common.type(search, "Material Master");
        common.pause(5);
        common.jsClick(materialMaster);

        common.log("Click on New Record Button");
        common.waitUntilElementToBeVisible(buttonNewRecord);
        common.jsClick(buttonNewRecord);

        common.waitUntilElementToBeVisible(sequentialFlowWF1);
        common.pause(10);
        common.findElementBy(sequentialFlowWF1, "Click on Sequential Flow WF1").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(submitDropDownIcon);
        common.pause(10);
        common.log("Click on Submit DropDown Icon");
        common.jsClick(submitDropDownIcon);
        common.pause(5);

        common.waitUntilElementToBeVisible(copyFromButton);
        common.log("Click on Copy From Option");
        common.jsClick(copyFromButton);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchRecordNumber);
        common.jsClick(searchRecordNumber);
        ArrayList<String> getRecordNumberFromExcel = Common.getColumnDataComponentTestData("QAA-TC-417", "Record no");
        String recordNumberToCopy = "00000000" + getRecordNumberFromExcel.get(0);
        //  MT00253774
        common.findElement(searchRecordNumber).sendKeys(recordNumberToCopy);
        common.pause(15);
        common.log("Click on first record to copy");
        if (common.isElementDisplayed(firstRecordToCopy)) {
            common.findElement(firstRecordToCopy).click();
        } else {
            common.log("Clear the copy field");
            common.type(searchRecordNumber, "MT00253782");
            common.pause(15);
            common.findElement(firstRecordToCopy).click();
        }
        String getValueOfRecordNumberInbox = common.findElement(searchRecordNumber).getAttribute("value");
        transformationRules.setRecordNumberFromExcel(getValueOfRecordNumberInbox);
        common.log("Value under Record Number is " + transformationRules.getRecordNumberFromExcel());

        common.pause(15);
        common.log("Verify That Basic Material value Should Contains the 'Copy From' Data");
        common.waitUntilElementToBeVisible(basicMaterialValue1);
        String baseMaterialValue = common.findElement(basicMaterialValue1).getAttribute("value").trim();
//		softAssert.assertEquals(baseMaterialValue,"COPY FROM");

        common.waitUntilElementToBeVisible(transientFieldCopyMessage);
        softAssert.assertEquals(transientFieldCopyMessage.getText(), "All fields but Transient fields, for selected hierarchies will get copied.", "Verified copy message for transient field");
        common.log("Verified copy message for transient field: " + common.findElement(transientFieldCopyMessage).getText());

        sapNumber = sapNumberInput.getAttribute("value");
        common.log("Value of SAP Number before copy: " + common.findElement(sapNumberInput).getAttribute("value"));

        common.waitUntilElementToBeVisible(plant0001Option);
        softAssert.assertTrue(common.isElementDisplayed(plant0001Option));
        common.log("Verified Plant:0001 -- PLANT 0001 option available before copying");

        common.waitUntilElementToBeVisible(copyButton);
        common.findElementBy(copyButton, "Click on Copy  Option").click();

        common.waitUntilElementToBeVisible(confirmButton);
        common.findElementBy(confirmButton, "Click on Confirm Button").click();

        common.waitUntilElementToBeVisible(basicMaterialValue2);

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.log("Verify That Basic Material value Should Contains the 'Copy From' Data");
        softAssert.assertEquals(common.findElement(basicMaterialValue2).getAttribute("value").trim(), "COPY FROM");

        common.log("Value of SAP Number after copy: " + common.findElement(sapNumberInput).getAttribute("value"));
        common.assertTwoValuesAreEqual(sapNumber, sapNumberInput.getText());

        common.waitUntilElementToBeVisible(plant0001Option);
        softAssert.assertTrue(common.isElementDisplayed(plant0001Option));
        common.log("Verified Plant:0001 -- PLANT 0001 option available after copying");

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit Button");
        common.jsClick(submitBtn);
        common.pause(30);

    }

    /**
     * view_ProcessLog_of_record_After_Copy_Data
     */
    public void view_ProcessLog_of_record_After_Copy_Data(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter the Automation number in Search Bar");
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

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
            softAssert.assertEquals(status, "READY");

            common.log("Click on View changes");
            common.waitUntilElementToBeVisible(viewChangesRequestor);
            common.jsClick(viewChangesRequestor);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            softAssert.assertFalse(common.isElementDisplayed(sapNumberLabelProcessLog));
            common.log("Verified SAP Number field not present in process log");

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);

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
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(viewDropDownIcon);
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

    /*
     * verify_Of_Copied_Data_At_Reviewer_Level
     */

    public void verify_Of_Copied_Data_At_Reviewer_Level(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.findElement(inboxMenu).click();
        common.findElement(inboxMenu).click();

        common.pause(30);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Enter the Record number in Search Bar");
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(10);
        common.findElement(approveBtn).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(basicMaterialValue);
        common.log("Verify That Basic Material value Should Contains the 'Copy From' Data");
        softAssert.assertEquals(common.findElement(basicMaterialValue).getAttribute("value").trim(), "COPY FROM");

        common.waitUntilElementToBeVisible(qualityView);
        ArrayList<String> getQualityView = Common.getColumnDataComponentTestData("QAA-TC-417", "Reviewer/ Quality View");
        common.findElement(qualityView).sendKeys(getQualityView.get(0));
        common.pause(8);
        common.findElement(qualityView).sendKeys(Keys.DOWN);
        common.findElement(qualityView).sendKeys(Keys.ENTER);
        String getValueOfQualityView = common.findElement(qualityView).getAttribute("value");
        creationOfParentWithChild.setQualityView(getValueOfQualityView);
        common.log("Value under Quality View is " + creationOfParentWithChild.getQualityView());


//		common.waitUntilElementToBeVisible(materialIsConfigurable);
//		ArrayList<String> materialConfigurables = Common.getColumnDataComponentTestData("QAA-TC-417","Reviewer/ Material is Configurable");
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
        ArrayList<String> getGeneralItemCatGroup = Common.getColumnDataComponentTestData("QAA-TC-417", "Reviewer/ General Item Cat. Group");
        common.findElement(generalItemCatgroup).sendKeys(getGeneralItemCatGroup.get(0));
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(generalItemCatgroup).sendKeys(Keys.DOWN);
        common.findElement(generalItemCatgroup).sendKeys(Keys.ENTER);
        String getValueOfGeneralItemCatGroup = common.findElement(generalItemCatgroup).getAttribute("value");
        creationOfParentWithChild.setGeneralItemCaGroup(getValueOfGeneralItemCatGroup);
        common.log("Value under General Item Cat Group is " + creationOfParentWithChild.getGeneralItemCaGroup());

        common.pause(8);
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.jsClick(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.pause(20);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");

    }

    /*
     * verify_Copy_From_Opion_In_Approval_Phase
     *  */

    public void verify_Copy_From_Opion_In_Approval_Phase(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Enter the Record number in Search Bar");
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(15);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(20);
        common.jsClick(approveBtn);

        common.waitUntilElementToBeVisible(basicMaterialValue);
        common.log("Verify That Basic Material value Should Contains the 'Copy From' Data");
        softAssert.assertEquals(common.findElement(basicMaterialValue).getAttribute("value").trim(), "COPY FROM");

        common.pause(15);
        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Click on Approve Button");
        common.pause(40);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");
        common.pause(10);

    }

    /**
     * view_ProcessLog_of_record_After_Copy_Data
     */
    public void view_ProcessLog_of_Data_After_Approval(SoftAssert softAssert) throws Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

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
        common.log("Enter the Record number in Search Bar");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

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
            //	softAssert.assertEquals(status, "COMPLETED");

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

    public void verify_Of_Copied_Data_At_Initiator_Level_After_Approval_Level(SoftAssert softAssert) {
        common.pause(10);
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.jsClick(dataTab);
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter the Record number in Search Bar");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(sequentialFlowWF1SummaryOption);
        common.jsClick(sequentialFlowWF1SummaryOption);
        common.log("Click on Sequential Flow WF1 Option");

        common.pause(30);
        common.log("Verify That Basic Material value Should Contains the 'Copy From' Data");
        common.waitUntilElementToBeVisible(basicMaterialValue);
        String baseMaterialValue = common.findElement(basicMaterialValue).getAttribute("value").trim();
        softAssert.assertEquals(baseMaterialValue, "COPY FROM");

    }
}
