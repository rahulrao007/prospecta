package Page;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class OneColumnLayout extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public OneColumnLayout(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    /**
     * To Verify that All the fields should be visible as one column layout
     *
     * @throws IOException
     * @throws InterruptedException
     * @author Ganesh
     */
    public void verify_All_the_fields_should_be_visible_as_one_column_layout(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search,"Material master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(30);
        common.waitUntilElementToBeVisible(sequentialFlowWF1);
        common.log("Click on Sequential Flow WF1");
        common.jsClick(sequentialFlowWF1);

        common.pause(30);
        common.waitUntilElementToBeVisible(settingIconOneColumn);
        common.log("Click on Setting Icon");
        common.jsClick(settingIconOneColumn);

        common.waitUntilElementToBeVisible(oneColumnLayoutView);
        common.findElementBy(oneColumnLayoutView, "Click on one Column Layout View").click();

        common.waitUntilElementToBeVisible(materialTypeOneColumn);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
                "Material_type");
        common.findElement(materialTypeOneColumn).click();
        common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
        common.pause(10);
        common.jsClick(materialTypeOneColumn);
        common.pause(5);
        common.fieldClear(materialTypeOneColumn,"Clear the field material type one column");
        common.pause(5);
        common.jsClick(materialTypeOneColumn);
        common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
        common.pause(10);

        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(materialTypeOneColumn).sendKeys(Keys.DOWN);
        common.findElement(materialTypeOneColumn).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialTypeOneColumn).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.waitUntilElementToBeVisible(materialGroupOneColumn);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
                "Material Group");
        common.findElement(materialGroupOneColumn).sendKeys(getMatrialGroup.get(0));
        common.pause(8);
        common.findElement(materialGroupOneColumn).sendKeys(Keys.DOWN);
        common.findElement(materialGroupOneColumn).sendKeys(Keys.ENTER);
        String getValueOfMaterialGroup = common.findElement(materialGroupOneColumn).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

//		common.waitUntilElementToBeVisible(materialDescription);
//		ArrayList<String> getMaterialDesc = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
//				"Material Description");
//		creationOfParentWithChild.setMaterialDesc(getMaterialDesc.get(0));
//		common.findElement(materialDescription).sendKeys(creationOfParentWithChild.getMaterialDesc());
//		common.log("Get material Description Value: " + getMaterialDesc.get(0));
//		String getValueOfMaterialDesc = common.findElement(materialDescription).getAttribute("value");
//		common.log("Value under Material Description is " + getValueOfMaterialDesc);

        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
                "Industry_sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(8);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

//		common.waitUntilElementToBeVisible(longDescription);
//		ArrayList<String> getLongDescription = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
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

        common.waitUntilElementToBeVisible(maximumStockLevel);
        ArrayList<String> getMaximumStockLevel = Common
                .getColumnDataComponentTestData("Material_master_OneColumnLayout", "Maximum Stock Level");
        creationOfParentWithChild.setMaximumStockLevel(getMaximumStockLevel.get(0));
        common.findElement(maximumStockLevel).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
        common.log("Get Maximum Stock level Value: " + getMaximumStockLevel.get(0));
        String getValueOfMaximumStockLevel = common.findElement(maximumStockLevel).getAttribute("value");
        common.log("Value under Maximum Stock Level is " + getValueOfMaximumStockLevel);

        common.waitUntilElementToBeVisible(reorderPoint);
        ArrayList<String> getReorderPoint = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
                "Reorder Point");
        creationOfParentWithChild.setMaximumStockLevel(getReorderPoint.get(0));
        common.findElement(reorderPoint).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
        common.log("Get Reorder point Value: " + getReorderPoint.get(0));
        String getValueOfReordeePoint = common.findElement(reorderPoint).getAttribute("value");
        common.log("Value under Reorde Point is " + getValueOfReordeePoint);

        common.pause(5);
        common.log("Select value for volume Unit");
        common.jsClick(volumeUnitField);
        common.fieldClear(volumeUnitField,"Clear the volume unit field");
        common.findElement(volumeUnitField).sendKeys("1");
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);

        if (!common.isElementDisplayed(storageLocation)) {

            common.waitUntilElementToBeVisible(storageDataTabInGrid);
            common.findElementBy(storageDataTabInGrid, "Click on Strage Data Option to open Storage Location").click();
        }

        common.waitUntilElementToBeVisible(storageLocation);
        common.findElementBy(storageLocation, "Click on Storage Location").click();

        common.pause(15);

        common.waitUntilElementToBeVisible(jumpTo);
        common.findElementBy(jumpTo, "Click on Jump To List").click();

        common.waitUntilElementToBeVisible(storageDataUnderList);
        common.findElementBy(storageDataUnderList, "Click on Storage data Under List").click();

        common.findElementBy(submitButton, "Click on Submit Button").click();
        common.pause(40);

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);

        common.pause(30);
    }

    /**
     * Verify view_ProcessLog_for_that_record
     */
    public void view_ProcessLog_for_that_record(SoftAssert softAssert) throws Exception {

        //goToFunctionLocationSection();

        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.log("Select view process log option");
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

    /**
     * verify_OneColumn_layout_In_Summary
     */
    public void verify_OneColumn_layout_In_Summary(SoftAssert softAssert) throws Exception {
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.jsClick(actionIconForFirstValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(sequentialFlowWF1SummaryOption);
        common.jsClick(sequentialFlowWF1SummaryOption);
        common.log("Click on Sequential Flow WF1 Option");
        common.pause(20);

        common.waitUntilElementToBeVisible(settingIconOneColumn);
        common.findElementBy(settingIconOneColumn, "Click on Setting Icon").click();

        common.waitUntilElementToBeVisible(oneColumnLayoutView);
        common.findElementBy(oneColumnLayoutView, "Click on one Column Layout View").click();

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialTypeOneColumn.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Material Group shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroupOneColumn.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());

        common.log("Verifying Industry Sector shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySector.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

//		common.log("Verifying Long Description shown correct in Sunmmary form");
//		softAssert.assertEquals(creationOfParentWithChild.getLongDescription(), longDescription.getAttribute("value"),
//				"Long Description in form :  " + creationOfParentWithChild.getLongDescription());

        common.log("Verifying One Column Layout at the Summary Section");
        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.waitForElementToBeClickable(driver, summaryCloseButtonforMatrialMaster, 100);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButtonforMatrialMaster);
        common.pause(50);
    }

    /*
     * verify_One_Column_Data_After_Approval_from_reviewver
     *
     */

    public void verify_One_Column_Data_Layout_from_reviewver(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.findElement(inboxMenu).click();
        common.findElement(inboxMenu).click();

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Enter value of Record Number in search bar");
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(10);
        common.jsClick(approveBtn);
        common.pause(10);

        common.waitUntilElementToBeVisible(settingIconOneColumn);
        common.findElementBy(settingIconOneColumn, "Click on Setting Icon").click();

        common.waitUntilElementToBeVisible(oneColumnLayoutView);
        common.findElementBy(oneColumnLayoutView, "Click on one Column Layout View").click();

        common.waitUntilElementToBeVisible(qualityView);
        ArrayList<String> getQualityView = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
                "Reviewer/ Quality View");
        common.findElement(qualityView).sendKeys(getQualityView.get(0));
        common.pause(8);
        common.findElement(qualityView).sendKeys(Keys.DOWN);
        common.findElement(qualityView).sendKeys(Keys.ENTER);
        String getValueOfQualityView = common.findElement(qualityView).getAttribute("value");
        creationOfParentWithChild.setQualityView(getValueOfQualityView);
        common.log("Value under Quality View is " + creationOfParentWithChild.getQualityView());

//		common.waitUntilElementToBeVisible(materialIsConfigurable);
//		ArrayList<String> materialConfigurables = Common.getColumnDataComponentTestData(
//				"Material_master_OneColumnLayout", "Reviewer/ Material is Configurable");
//
//		String materialConfigurable = materialConfigurables.get(0);
//		if (materialConfigurable.contains("Enabled")) {
//
//			common.findElementBy(materialIsConfigurable, "Enable the Material Configurale option").click();
//		}
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);

        common.pause(8);
        common.log("Verify the error Message after Click on Approved Without entering General Item Cat Group Value");
        common.waitUntilElementToBeVisible(errorMessageAfterApprove);
        softAssert.assertTrue(common.findElement(errorMessageAfterApprove).isDisplayed());

        common.waitUntilElementToBeVisible(closeErrorButton);
        common.findElementBy(closeErrorButton, "Click on Close Error Window Button").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(generalItemCatgroup);
        ArrayList<String> getGeneralItemCatGroup = Common
                .getColumnDataComponentTestData("Material_master_OneColumnLayout", "Reviewer/ General Item Cat. Group");
        common.findElement(generalItemCatgroup).sendKeys(getGeneralItemCatGroup.get(0));
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(generalItemCatgroup).sendKeys(Keys.DOWN);
        common.findElement(generalItemCatgroup).sendKeys(Keys.ENTER);
        String getValueOfGeneralItemCatGroup = common.findElement(generalItemCatgroup).getAttribute("value");
        creationOfParentWithChild.setGeneralItemCaGroup(getValueOfGeneralItemCatGroup);
        common.log("Value under General Item Cat Group is " + creationOfParentWithChild.getGeneralItemCaGroup());

        common.log("Verify Column layout should be One Column format At reviewer Stage");
        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.pause(10);
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(50);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Home tab verified");
        common.pause(10);
    }
    /*
     * verify_One_Column_Data_Layout_from_Approver
     *
     */

    public void verify_One_Column_Data_Layout_from_Approver(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Enter value of Record Number in search bar");
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(10);
        common.jsClick(approveBtn);
        common.pause(10);

        common.waitUntilElementToBeVisible(settingIconOneColumn);
        common.findElementBy(settingIconOneColumn, "Click on Setting Icon").click();

        common.waitUntilElementToBeVisible(oneColumnLayoutView);
        common.findElementBy(oneColumnLayoutView, "Click on one Column Layout View").click();

        common.pause(10);
        common.log("Verify Column layout should be One Column format At Approval Stage");
        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.pause(8);
        common.waitUntilElementToBeVisible(approveButton);
        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.log("Data tab verified");

        common.waitUntilElementToBeVisible(inboxMenu);
        common.pause(10);
    }

    /**
     * view_ProcessLog_of_record_After_Copy_Data
     */
    public void view_ProcessLog_of_Data_After_Approval(SoftAssert softAssert) throws Exception {
//		common.waitUntilElementToBeVisible(dataTab);
//		common.findElementBy(dataTab, "Click on Data tab").click();
//		common.pause(5);
//		common.findElement(dataTab).click();
//		common.pause(10);
//
//		if (common.isElementDisplayed(unexpectedAlert)) {
//			common.refreshPage();
//			common.pause(10);
//		}
//		common.log("Click on Material master from left nav");
//		common.waitUntilElementToBeVisible(search);
//		common.pause(5);
//
//		common.type(search, "Material Master");
//		common.waitUntilElementToBeVisible(materialMaster);
//		common.findElement(materialMaster).click();
//		common.pause(10);
//
//		if (!common.isElementDisplayed(defaultView)) {
//			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
//			common.pause(2);
//			common.findElementBy(defaultViewOption, "Click on Default view option").click();
//			common.pause(10);
//		}
//
//		common.waitUntilElementToBeVisible(searchButton);
//		common.log("Enter value of Record Number in search bar");
//		common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
//		common.waitUntilElementToBeVisible(applyButton);
//		common.jsClick(applyButton);

        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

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

    /**
     * verify_One_Column_Data_Layout_In_Initiator_Summary_After_Approval
     */

    public void verify_One_Column_Data_Layout_In_Initiator_Summary_After_Approval(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
        common.jsClick(materialMaster);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter value of Record Number in search bar: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.pause(5);
        common.waitUntilElementToBeVisible(applyButton);
        common.log("Click on apply button");
        common.jsClick(applyButton);
        common.pause(10);
        common.waitUntilElementToBeVisible(statusOfRecord);
        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("Status of record is: " + strStatus);
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(sequentialFlowWF1SummaryOption);
        common.jsClick(sequentialFlowWF1SummaryOption);
        common.log("Click on Sequential Flow WF1 Option");
        common.pause(10);

        common.waitUntilElementToBeVisible(settingIconOneColumn);
        common.findElementBy(settingIconOneColumn, "Click on Setting Icon").click();

        common.waitUntilElementToBeVisible(oneColumnLayoutView);
        common.findElementBy(oneColumnLayoutView, "Click on one Column Layout View").click();

        common.pause(10);
        common.log("Verifying One Column Layout at the Summary Section");
        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.waitForElementToBeClickable(driver, summaryCloseButtonforMatrialMaster, 150);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButtonforMatrialMaster);
        common.pause(5);
    }

    public void goToFunctionLocationSection() throws Exception {
        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);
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
}