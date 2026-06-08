package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertEquals;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class CancelFunctionalityPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;

    public CancelFunctionalityPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        creationOfParentWithChild = new CreationOfParentWithChild();


    }

    /**
     * Verify Cancel Functionality
     *
     * @throws InterruptedException
     * @throws IOException
     */

    public void verify_Record_should_be_saved_with_unique_record_no() throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.jsClick(materialMaster);
        common.pause(10);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);
        common.pause(5);

        common.waitUntilElementToBeVisible(sequentialFlowWF1);
        common.log("Click on Sequential Flow WF1");
        common.jsClick(sequentialFlowWF1);
        common.pause(10);

        common.waitUntilElementToBeVisible(materialTypeOneColumn);
        common.pause(15);
        common.jsClick(materialTypeOneColumn);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-405", "Material_type");
        common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
        common.pause(10);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);
        common.pause(10);

        String getValueOfMaterialType = common.findElement(materialTypeOneColumn).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.waitUntilElementToBeVisible(materialGroupOneColumn);
        common.jsClick(materialGroupOneColumn);
        common.pause(15);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-405", "Material Group");
        common.findElement(materialGroupOneColumn).sendKeys(getMatrialGroup.get(0));
        common.pause(20);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(materialGroupOneColumn).sendKeys(Keys.DOWN);
        common.findElement(materialGroupOneColumn).sendKeys(Keys.ENTER);
        String getValueOfMaterialGroup = common.findElement(materialGroupOneColumn).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

        common.waitUntilElementToBeVisible(industrySector);
        common.jsClick(industrySector);
        common.pause(15);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-405", "Industry_sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(20);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

//        common.waitUntilElementToBeVisible(longDescription);
//        common.pause(15);
//        ArrayList<String> getLongDescription = Common.getColumnDataComponentTestData("QAA-TC-405",
//                "Long Description");
//        creationOfParentWithChild.setLongDescription(getLongDescription.get(0));
//        common.findElement(longDescription).sendKeys(creationOfParentWithChild.getLongDescription());
//        common.log("Get Long Description Value: " + getLongDescription.get(0));
//        String getValueOfLongDescription = common.findElement(longDescription).getAttribute("value");
//        common.log("Value under Long Description is " + getValueOfLongDescription);

        common.waitUntilElementToBeVisible(automationNumber);
        common.pause(15);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        transformationRules.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.pause(5);
        common.scrollToElement(maximumStockLevel);
        common.jsClick(maximumStockLevel);
        common.pause(15);
        ArrayList<String> getMaximumStockLevel = Common.getColumnDataComponentTestData("QAA-TC-405",
                "Maximum Stock Level");
        creationOfParentWithChild.setMaximumStockLevel(getMaximumStockLevel.get(0));
        common.findElement(maximumStockLevel).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
        common.log("Get Maximum Stock level Value: " + getMaximumStockLevel.get(0));
        String getValueOfMaximumStockLevel = common.findElement(maximumStockLevel).getAttribute("value");
        common.log("Value under Maximum Stock Level is " + getValueOfMaximumStockLevel);

        common.waitUntilElementToBeVisible(reorderPoint);
        common.pause(15);
        ArrayList<String> getReorderPoint = Common.getColumnDataComponentTestData("QAA-TC-405",
                "Reorder Point");
        creationOfParentWithChild.setMaximumStockLevel(getReorderPoint.get(0));
        common.findElement(reorderPoint).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
        common.log("Get Reorder point Value: " + getReorderPoint.get(0));
        String getValueOfReordeePoint = common.findElement(reorderPoint).getAttribute("value");
        common.log("Value under Reorder Point is " + getValueOfReordeePoint);

        if (!common.isElementDisplayed(storageLocation)) {

            common.waitUntilElementToBeVisible(storageDataTabInGrid);
            common.log("Click on Storage Data Option to open Storage Location");
            common.jsClick(storageDataTabInGrid);
            common.pause(5);
        }
        common.waitUntilElementToBeVisible(storageLocation);
        common.jsClick(storageLocation);
        common.log("Click on Storage Location");
        common.jsClick(storageLocation);

        common.pause(15);

        common.log("Select value for volume Unit");
        common.jsClick(volumeUnitField);
        common.fieldClear(volumeUnitField,"Clear the field volume unit");
        common.findElement(volumeUnitField).sendKeys("1");
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);

        common.waitUntilElementToBeVisible(jumpTo);
        common.findElementBy(jumpTo, "Click on Jump To List").click();

        common.waitUntilElementToBeVisible(storageDataUnderList);
        common.findElementBy(storageDataUnderList, "Click on Storage data Under List").click();

        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.pause(40);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Home page verified");

    }

    /**
     * Verify view_ProcessLog_for_that_record
     */
    public void view_ProcessLog_for_that_record(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Automation number in search Box");
        common.type(searchButton, transformationRules.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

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


    public void goToFunctionLocationSection() throws Exception {
        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.pause(5);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(20);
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
     * cancel_Request_from_Reviewers_Account
     */
    public void cancel_Request_from_Reviewrs_Account() throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.findElement(inboxMenu).click();
        common.jsClick(inboxMenu);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Enter Record number in search Box");
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.pause(15);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on Cancel Option");
        common.pause(10);
        common.waitUntilElementToBeVisible(cancelBtn);
        common.jsClick(cancelBtn);
        common.pause(5);

        common.waitUntilElementToBeVisible(reasonTextBox);
        ArrayList<String> getComment = Common.getColumnDataComponentTestData("QAA-TC-405", "Comment");
        common.log("Enter the Reason to cancel record");
        common.findElement(reasonTextBox).sendKeys(getComment.get(0));

        common.pause(10);
        common.waitUntilElementToBeVisible(confirmBtn);
        common.pause(30);
        common.log("Click on Confirm Button");
        common.jsClick(confirmBtn);
        common.pause(50);
       common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");
    }

    /**
     * view_ProcessLog_of_record_After_Copy_Data
     */
    public void view_ProcessLog_After_Cancel_Request(SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(20);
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
        common.log("Enter Record number in search Box");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(30);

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

            common.pause(10);
            if (!common.isElementDisplayed(statusCancel))
            {
                common.refreshPage();
                common.pause(30);
                common.waitUntilElementToBeVisible(processLogTitle);
                common.jsClick(processLogTitle);
            }
            common.waitUntilElementToBeVisible(statusCancel);
            String status = common.findElement(statusCancel).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "CANCELLED");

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
}