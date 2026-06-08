package Page;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Utils.Entity.AutoClaimEntity;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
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

import static org.testng.Assert.*;

public class DefaultAndRestricationsPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public DefaultAndRestricationsPage(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    /**
     * To Verify Restrictions for Header , Hierarchy and Grid
     *
     * @throws IOException
     * @throws InterruptedException
     * @author Ganesh
     */
    @SuppressWarnings("unlikely-arg-type")
    public void verify_RestricationValues_At_Initiator(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.waitUntilElementToBeVisible(sequentialFlowWF1);
        common.findElementBy(sequentialFlowWF1, "Click on Sequential Flow WF1").click();

        common.waitUntilElementToBeVisible(materialTypeOneColumn);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Material_type");
        common.jsClick(materialTypeOneColumn);
        common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
        common.pause(20);
        common.findElement(materialTypeOneColumn).sendKeys(Keys.DOWN);
        common.findElement(materialTypeOneColumn).sendKeys(Keys.ENTER);
        common.pause(5);
        String getValueOfMaterialType = common.findElement(materialTypeOneColumn).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        ArrayList<String> getIndustrySector = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Industry_sector");
        common.log("Select Industry Sector");
        common.waitUntilElementToBeVisible(industrySec);
        common.findElement(industrySec).click();
        common.findElement(industrySec).sendKeys(getIndustrySector.get(0));
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(industrySec).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(industrySec).sendKeys(Keys.ENTER);
        //		common.waitUntilElementToBeVisible(longDescription);
//		ArrayList<String> getLongDescription = Common.getColumnDataComponentTestData("QAA-TC-521",
//				"Long Description");
//		creationOfParentWithChild.setLongDescription(getLongDescription.get(0));
//		common.findElement(longDescription).sendKeys(creationOfParentWithChild.getLongDescription());
//		common.log("Get Long Description Value: " + getLongDescription.get(0));
//		String getValueOfLongDescription = common.findElement(longDescription).getAttribute("value");
//		common.log("Value under Long Description is " + getValueOfLongDescription);

        common.waitUntilElementToBeVisible(automationNumber);
        creationOfParentWithChild.setAutomationNumber(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + creationOfParentWithChild.getAutomationNumber());
        common.findElement(automationNumber).sendKeys(creationOfParentWithChild.getAutomationNumber());

        common.waitUntilElementToBeVisible(maximumStockLevel);
        ArrayList<String> getMaximumStockLevel = Common
                .getColumnDataComponentTestData("QAA-TC-521", "Maximum Stock Level");
        creationOfParentWithChild.setMaximumStockLevel(getMaximumStockLevel.get(0));
        common.findElement(maximumStockLevel).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
        common.log("Get Maximum Stock level Value: " + getMaximumStockLevel.get(0));
        String getValueOfMaximumStockLevel = common.findElement(maximumStockLevel).getAttribute("value");
        common.log("Value under Maximum Stock Level is " + getValueOfMaximumStockLevel);

        common.waitUntilElementToBeVisible(reorderPoint);
        ArrayList<String> getReorderPoint = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Reorder Point");
        creationOfParentWithChild.setMaximumStockLevel(getReorderPoint.get(0));
        common.findElement(reorderPoint).sendKeys(creationOfParentWithChild.getMaximumStockLevel());
        common.log("Get Reorder point Value: " + getReorderPoint.get(0));
        String getValueOfReordeePoint = common.findElement(reorderPoint).getAttribute("value");
        common.log("Value under Reorde Point is " + getValueOfReordeePoint);

        common.log("Select value for volume Unit");
        common.jsClick(volumeUnitField);
        common.fieldClear(volumeUnitField,"Clear the volume unit field");
        common.findElement(volumeUnitField).sendKeys("1");
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
        common.pause(5);

        common.scrollToElement(enterDenominator);
        ArrayList<String> demoMeterValue = Common.getColumnDataComponentTestData("QAA-TC-521",
                "X ( Denominator");
        common.log("Verify that deafualt values of X denometer is " + demoMeterValue.get(0));
        creationOfParentWithChild.setDenometorValue(demoMeterValue.get(0));
        softAssert.assertEquals(enterDenominator.getAttribute("value"), demoMeterValue.get(0),
                "Assertion Failed for X denometer due default value is Not matched");

        ArrayList<String> divisionFieldValue = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Division");
        common.log("Verify that default values of Division " + divisionFieldValue.get(0));
        creationOfParentWithChild.setDivisonValue(divisionFieldValue.get(0));
        common.log("Clear the Existing value of Division");
        common.scrollToElement(authorizationGroup);

        common.log("Verify that Division field for search post restriction : " + divisionFieldValue.get(1));
        common.pause(20);
        common.jsClick(divisionField);
        common.pause(30);

        common.log("Verify that Division field should contains only Restricted value : " + divisionFieldValue.get(0));

        common.findElement(divisionField).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(divisionField).sendKeys(Keys.ENTER);

        ArrayList<String> purchaseGropValue = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Purchasing Group");
        creationOfParentWithChild.setPurchaseGroupvalue(purchaseGropValue.get(0));
        common.scrollToElement(purchasingOrgInputField);
        common.log("Clear the Existing value of Purchasing Group");
        common.jsClick(purchasingGroupValueClearBtn);
        common.pause(10);
        common.jsClick(purchasingGroupInputField);
        common.jsClick(purchasingGroupInputField);
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);

        common.log("Verify that Purchase group field should contains only Restricted value : " + purchaseGropValue.get(0));
        common.pause(10);
        common.findElement(purchasingGroupInputField).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(purchasingGroupInputField).sendKeys(Keys.ENTER);

        common.pause(20);
        /*
         * common.log("Click on Plus Icon to open sales tax Grid");
         * common.jsClick(plusIconForSalesTaxGrid);
         *
         * common.waitUntilElementToBeVisible(taxClassificationField);
         *
         * ArrayList<String> taxFieldValue =
         * Common.getColumnDataComponentTestData("QAA-TC-521", "Field");
         * common.log("Verify that deafualt values for field is " + taxFieldValue.get(0)
         * ); creationOfParentWithChild.setFieldValue(taxFieldValue.get(0));
         * softAssert.assertEquals(taxField.getAttribute("value"), taxFieldValue.get(0),
         * "Assertion Failed for field  due default value is Not matched");
         *
         * ArrayList<String> taxClassification =
         * Common.getColumnDataComponentTestData("QAA-TC-521", "Tax Classification");
         * common.findElement(taxClassificationField).click(); common.pause(10);
         * common.waitUntilElementToBeVisible(availableOptions); common.pause(10);
         * common.findElement(taxClassificationField).sendKeys(taxClassification.get(1))
         * ;
         *
         * common.
         * log("Verify that Tax Classification field for search post restriction : " +
         * taxClassification.get(1)); softAssert.assertTrue(
         * driver.findElements(By.xpath("//span[@class='mat-option-text']")).size()!=1,
         * "Assertion failed due to search bar of Tax Classification is Not restricted for given value"
         * ); common.pause(10);
         * common.findElement(taxClassificationField).sendKeys(keysPressed);
         * common.waitUntilElementToBeVisible(availableOptions);
         *
         * common.
         * log("Verify that Tax classification field should contains only Restricated value : "
         * + taxClassification.get(0));
         * creationOfParentWithChild.setTaxClassificationValue(taxClassification.get(0))
         * ; softAssert.assertTrue(
         * driver.findElements(By.xpath("//span[@class='mat-option-text']")).size()==1
         * && common.findElement(availableOptions).getText().split("--")[0].trim()
         * .contains(taxClassification.get(0)),
         * "Assertion failed due multiple values are Available in Tax Classification  field"
         * );
         *
         * common.pause(10);
         * common.findElement(taxClassificationField).sendKeys(Keys.DOWN);
         * common.findElement(taxClassificationField).sendKeys(Keys.ENTER);
         *
         * common.pause(20); common.log("Click on Save Button of sales tax grid");
         * common.jsClick(uSaveBtn);
         */
        if (!common.isElementDisplayed(storageLocation)) {

            common.waitUntilElementToBeVisible(storageDataTabInGrid);
            common.findElementBy(storageDataTabInGrid, "Click on Stroage Data Option to open Storage Location").click();
        }

        common.waitUntilElementToBeVisible(storageLocation);
        common.findElementBy(storageLocation, "Click on Stroage Location").click();

        common.pause(15);

        common.waitUntilElementToBeVisible(jumpTo);
        common.findElementBy(jumpTo, "Click on Jump To List").click();

        common.waitUntilElementToBeVisible(storageDataUnderList);
        common.log("Click on Storage data Under List");
        common.jsClick(storageDataUnderList);

        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(40);

//		common.waitUntilElementToBeVisible(successMessageToast);
//		String strSuccess = common.findElement(successMessageToast).getText();
//		common.log("Message display: "+strSuccess);
//		common.pause(10);

        common.waitUntilElementToBeVisible(homeTab);
        common.waitForElementToBeClickable(driver, homeTab, 30);
        common.log("Verified Home tab");
        common.pause(15);
    }

    /**
     * 5
     * Verify view_ProcessLog_for_that_record
     */
    public void view_ProcessLog_for_that_record(SoftAssert softAssert) throws Exception {
        goToMaterialMasterSection();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter value of Automation Number in search bar");
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(10);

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

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);
            common.waitUntilElementToBeVisible(divisionBefore);

            common.log("Verifying Division value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(divisionBefore).getText(), "",
                    "Before Division value  in form " + common.findElement(divisionBefore).getText());

            common.log("Verifying Division value shown correct in forms After");
            softAssert.assertEquals(common.findElement(divisionAfter).getText(), creationOfParentWithChild.getDivisionValue(),
                    "After Division value in form " + common.findElement(divisionAfter).getText());

            common.log("Verifying Denometor value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(xDenometorBefore).getText(), "",
                    "Before Denometor value  in form " + common.findElement(xDenometorBefore).getText());

            common.log("Verifying Denometor value shown correct in forms After");
            softAssert.assertEquals(common.findElement(xDenometorAfter).getText(), creationOfParentWithChild.getDenometorValue(),
                    "After Denometor value in form " + common.findElement(xDenometorAfter).getText());

//			common.pause(15);
//			common.log("Click on Sales tax Header");
//			common.jsClick(salesTaxGridHeader);
//
//			common.waitUntilElementToBeVisible(extractSalesTaxGridHeaderButton);
//			common.log("Click to Extarct Sales Tax grid data details");
//			common.jsClick(extractSalesTaxGridHeaderButton);
//			common.pause(15);
//
//			common.waitUntilElementToBeVisible(fieldBefore);
//
//			common.log("Verifying Field value shown Empty in forms Before");
//			softAssert.assertEquals(common.findElement(fieldBefore).getText(),"",
//					"Before Field value  in form " + common.findElement(fieldBefore).getText());
//
//			common.log("Verifying Field value shown correct in forms After");
//			softAssert.assertEquals(common.findElement(fieldAfter).getText(),creationOfParentWithChild.getFieldValue(),
//					"After Field value in form " + common.findElement(fieldAfter).getText());
//			
//
//			common.log("Verifying Tax classification value shown Empty in forms Before");
//			softAssert.assertEquals(common.findElement(taxClassificationBefore).getText(),"",
//					"Before classification value  in form " + common.findElement(taxClassificationBefore).getText());
//
//			common.log("Verifying classification value shown correct in forms After");
//			softAssert.assertEquals(common.findElement(taxClassificationAfter).getText(),creationOfParentWithChild.getTaxClassificationValue(),
//					"After classification value in form " + common.findElement(taxClassificationAfter).getText());
//			
//			common.log("Close View details page ");
//			common.jsClick(crossIconViewEmailLogs);
//			common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(15);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.log("Value is: " + e.getText());
//				// common.log(e.getText());
//			}
//			// common.pause(5);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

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
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(sequentialFlowWF1SummaryOption);
        common.jsClick(sequentialFlowWF1SummaryOption);
        common.log("Click on Sequential Flow WF1 Option");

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

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDescription(), longDescription.getAttribute("value"),
                "Long Description in form :  " + creationOfParentWithChild.getLongDescription());

        common.log("Verifying One Column Layout at the Summary Section");
        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Click on Close Button").click();
    }

    /*
     * verify_One_Column_Data_After_Approval_from_reviewver
     *
     */

    public void verify_restricated_Values_In_Reviewer(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.findElement(inboxMenu).click();
        common.findElement(inboxMenu).click();

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Enter value of Record Number in search bar");
        common.waitForLoad(driver);
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(10);
        common.jsClick(approveBtn);
        common.pause(30);

        common.waitUntilElementToBeVisible(enterDenominator);

        ArrayList<String> demoMeterValue = Common.getColumnDataComponentTestData("QAA-TC-521",
                "X ( Denominator");
        common.log("Verify that deafualt values of X denometer is " + demoMeterValue.get(0));
        softAssert.assertEquals(enterDenominator.getAttribute("value"), demoMeterValue.get(0),
                "Assertion Failed for X denometer due default value is Not matched");

        ArrayList<String> divisionFieldValue = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Division");
        common.log("Verify that default values of Division " + divisionFieldValue.get(0));
        creationOfParentWithChild.setDivisonValue(divisionFieldValue.get(0));
        softAssert.assertEquals(divisionField.getAttribute("value").split("--")[0].trim(), divisionFieldValue.get(0),
                "Assertion Failed for Division due default value is Not matched");
        common.log("Clear the Existing value of Division");
        common.scrollToElement(authorizationGroup);
        common.jsClick(divisionOptionCloseButton);

        common.pause(5);
        common.jsClick(divisionField);
        common.pause(10);
        common.waitUntilElementToBeVisible(availableOptions);

        common.log("Verify that Division field should contains only Restricted value : " + divisionFieldValue.get(0));

        common.pause(10);
        common.findElement(divisionField).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(divisionField).sendKeys(Keys.ENTER);


        common.waitUntilElementToBeVisible(generalItemCatgroup);
        ArrayList<String> getGeneralItemCatGroup = Common
                .getColumnDataComponentTestData("Material_master_OneColumnLayout", "Reviewer/ General Item Cat. Group");
        common.findElement(generalItemCatgroup).sendKeys(getGeneralItemCatGroup.get(0));
        common.pause(25);
        common.findElement(generalItemCatgroup).sendKeys(Keys.DOWN);
        common.findElement(generalItemCatgroup).sendKeys(Keys.ENTER);
        String getValueOfGeneralItemCatGroup = common.findElement(generalItemCatgroup).getAttribute("value");
        creationOfParentWithChild.setGeneralItemCaGroup(getValueOfGeneralItemCatGroup);
        common.log("Value under General Item Cat Group is " + creationOfParentWithChild.getGeneralItemCaGroup());

        //common.scrollPage();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        common.pause(20);

//		ArrayList<String> taxClassification = Common.getColumnDataComponentTestData("QAA-TC-521",
//				"Tax Classification");
//		common.jsClick(taxClaasificationOptions);
//		common.pause(20);
//		common.findElement(taxClaasificationOptions).click();
//		common.waitUntilElementToBeVisible(availableOptions);
//
//		common.log("Verify that Tax classification field should contains only Restricated value : " + taxClassification.get(0));
//		softAssert.assertTrue(
//				driver.findElements(By.xpath("//span[@class='mat-option-text']")).size()==1
//				&& common.findElement(availableOptions).getText().split("--")[0].trim()
//				.contains(taxClassification.get(0)),
//				"Assertion failed due multiple values are Available in Tax Classification field In reviewer");
//
//		common.pause(10);
//		common.findElement(taxClassificationReviewer).sendKeys(Keys.DOWN);
//		common.findElement(taxClassificationReviewer).sendKeys(Keys.ENTER);
//		
//
//		ArrayList<String> taxFieldValue = Common.getColumnDataComponentTestData("QAA-TC-521",
//				"Field");
//		common.log("Verify that deafualt values for field is " + taxFieldValue.get(0) );
//		softAssert.assertEquals(taxFieldReviewer.getAttribute("value"), taxFieldValue.get(0),
//				"Assertion Failed for field  due default value is Not matched in reviewer");

        ArrayList<String> purchaseGropValue = Common.getColumnDataComponentTestData("QAA-TC-521",
                "Purchasing Group");
        creationOfParentWithChild.setPurchaseGroupvalue(purchaseGropValue.get(0));
        common.scrollToElement(purchasingOrgInputField);
        common.log("Clear the Existing value of Purchasing Group");
        common.jsClick(purchasingGroupValueClearBtn);
        common.pause(10);
        common.jsClick(purchasingGroupInputField);
        common.pause(10);
        common.waitUntilElementToBeVisible(availableOptions);

        common.log("Verify that Purchase group field should contains only Restricted value : " + purchaseGropValue.get(0));

        common.pause(10);
        common.findElement(purchasingGroupInputField).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(purchasingGroupInputField).sendKeys(Keys.ENTER);

        common.pause(20);

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.pause(10);
    }

    public void goToMaterialMasterSection() throws Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.startTime();
        common.refreshPage();
        common.pause(20);
        common.log("Click on Data Tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(5);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(5);
        }
    }

    public void viewMaterialMasterProcessLog(SoftAssert softAssert) throws Exception {

        common.refreshPage();
        common.pause(10);
        common.log("Click on InProgress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on first value action icon");
        common.jsClick(firstActionIconForInbox);

        common.waitUntilElementToBeVisible(viewPLog);
        common.log("Select view process log option");
        common.jsClick(viewPLog);
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.isElementDisplayed(statusReady)) {
                common.findElement(processLogTitle).click();
            }

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(viewChangesReviewer);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            common.pause(25);

            if (common.isElementDisplayed(generalItemCatGroupBefore)) {
                common.waitUntilElementToBeVisible(generalItemCatGroupBefore);
                common.log("Verifying General Item Cat Group value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(generalItemCatGroupBefore).getText(), "",
                        "Before General Item Cat Group value  in form " + common.findElement(generalItemCatGroupBefore).getText());

                common.log("Verifying General Item Cat Group value shown correct in forms After");
                softAssert.assertEquals(common.findElement(generalItemCatGroupAfter).getText(), creationOfParentWithChild.getGeneralItemCaGroup().split("--")[0].trim(),
                        "After General Item Cat Group value in form " + common.findElement(generalItemCatGroupAfter).getText());
            }

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(15);

//			common.log("Click on view email logs");
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.log("Value is: " + e.getText());
//				// common.log(e.getText());
//			}
//			// common.pause(5);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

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
     * verify_One_Column_Data_Layout_from_Approver
     *
     */

    public void verify_Restricated_Values_In_Approver(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Enter value of Record Number in search bar: " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(10);
        common.jsClick(approveBtn);
        common.pause(30);

        common.pause(8);
        common.waitUntilElementToBeVisible(approveButton);
        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Verified Inbox menu");
        common.waitUntilElementToBeClickable(inboxMenu);
        common.pause(10);
    }

    public void verify_Summary_at_Initiator_after_approval(SoftAssert softAssert) throws Exception {
        common.pause(10);

        goToMaterialMasterSection();
        common.pause(10);

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Record number in search Box");
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(10);
        common.waitUntilElementToBeVisible(firstRecord);

        if (common.isElementDisplayed(statusOfRecord)) {
            String strStatus = common.findElement(statusOfRecord).getText();
            common.log("Status of record is: " + strStatus);
        } else {
            common.log("Record not in System status");
        }
//		if (strStatus.equals("Error"))
//		{
//			common.findElementBy(clearSearchField, "Clear search field").click();
//			common.pause(10);
//			common.findElement(statusFilter).sendKeys("System");
//			common.pause(5);
//			common.waitUntilElementToBeVisible(actionIconForFirstValue);
//		}

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.log("Click on Sequential Flow WF 1 Option");
        common.waitUntilElementToBeVisible(sequentialFlowWF1SummaryOption);
        common.jsClick(sequentialFlowWF1SummaryOption);

        common.waitUntilElementToBeVisible(headerData);
        common.pause(40);

        common.log("Verifying X denometor Value shown correct in Summary form");
        softAssert.assertEquals(enterDenominator.getAttribute("value"), creationOfParentWithChild.getDenometorValue(),
                "Assertion Failed for X denometer due default value is Not matched in summary");

        common.log("Verifying Division Value shown correct in Summary form");
        softAssert.assertEquals(divisionField.getAttribute("value").split("--")[0].trim(), creationOfParentWithChild.getDivisionValue(),
                "Assertion Failed for Division due default value is Not matched in Summary");

        common.log("Verifying Purchasing Group Value shown correct in Summary form");
        softAssert.assertEquals(purchasingGroupInputField.getAttribute("value").split("--")[0].trim(), creationOfParentWithChild.getPurchaseGroupvalue()
                , "Assertion failed for Purchasing Group value due default value is Not matched in Summary");

//		common.log("Verifying Tax Field shown correct in Summary form" );
//		softAssert.assertEquals(taxFieldSummary.getAttribute("value"), creationOfParentWithChild.getFieldValue(),
//				"Assertion Failed for Tax Field  due default value is Not matched in summary");
//		
//		common.log("Verifying Tax classification shown correct in Summary form" );
//		softAssert.assertEquals(taxClassificationSummary.getAttribute("value"), creationOfParentWithChild.getTaxClassificationValue(),
//				"Assertion Failed for Tax classification  due default value is Not matched in summary");

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Click on Close Button").click();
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

        if(!formsAndRules.isDisplayed()) {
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
        common.log("Enter value of Record Number in search bar");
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
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter value of Record Number in search bar");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(sequentialFlowWF1SummaryOption);
        common.jsClick(sequentialFlowWF1SummaryOption);
        common.log("Click on Sequential Flow WF1 Option");

        common.waitUntilElementToBeVisible(settingIconOneColumn);
        common.findElementBy(settingIconOneColumn, "Click on Setting Icon").click();

        common.waitUntilElementToBeVisible(oneColumnLayoutView);
        common.findElementBy(oneColumnLayoutView, "Click on one Column Layout View").click();

        common.pause(10);
        common.log("Verifying One Column Layout at the Summary Section");
        softAssert.assertFalse(common.isElementDisplayed(twoColumnLayout));

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Click on Close Button").click();
    }

    public void goToFunctionLocationSection() throws Exception {
        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Functional Location");
        common.pause(15);
        common.jsClick(functionalLocationTab);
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

    /**
     * To verify defaults and restriction in forms
     *
     * @throws IOException
     * @throws InterruptedException
     */
    public void applyDefaultsAndRestrictionInFormsForMaterialMaster(SoftAssert softAssert) throws Exception {

        common.type(searchInApplicableField, "Lab/Office");
        common.jsClick(applicableFieldLabOffice);

        String eleSearchedValue = String.valueOf(driver.findElement(By.xpath("//mark[normalize-space()='Lab/Office']")));
        assertTrue(eleSearchedValue.contains("mark"));
        common.log("Verified searched field is highlighted in Yellow color: " +eleSearchedValue);

        common.jsClick(labOfficeFieldForDR);
        common.log("Click on Lab/Office field");
        common.findElement(restrictiveValue);
        common.log("Verified Header as Restrictive value");
        common.jsClick(restrictiveValueTypeToSearch);
        common.log("Click on Restrictive value search field");
        common.waitUntilElementToBeVisible(restrictiveValueInput);
        common.jsClick(restrictiveValueInput);
        common.type(restrictiveValueInput,"Laboratory 1");
        common.waitUntilElementToBeVisible(laboratory1Option);
        common.jsClick(laboratory1Option);
        common.log("Selected Laboratory 1 under Lab/Office");
        common.moveToElementAndClick(applicableFieldValuesHeader);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(searchInApplicableField);
        common.type(searchInApplicableField, "Volume unit");
        common.waitUntilElementToBeVisible(applicableFieldVolumeUNit);
        common.jsClick(applicableFieldVolumeUNit);
        common.jsClick(applicableFieldVolumeUNit);
        common.waitUntilElementToBeVisible(restrictiveValue);
        common.findElement(restrictiveValue);
        common.log("Verified Header as Restrictive value");
        common.waitUntilElementToBeVisible(restrictiveValueTypeToSearch);
        common.jsClick(restrictiveValueTypeToSearch);
        common.log("Click on Restrictive value search field");
        common.waitUntilElementToBeVisible(restrictiveValueInput);
        common.jsClick(restrictiveValueInput);
        common.type(restrictiveValueInput, "QA");
        common.waitUntilElementToBeVisible(qaOption);
        common.jsClick(qaOption);
        common.log("Selected QA under Volume Unit");
        common.moveToElementAndClick(applicableFieldValuesHeader);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(searchInApplicableField);
        common.type(searchInApplicableField, "MRP Type");
        common.waitUntilElementToBeVisible(applicableFieldMRPType);
        common.jsClick(applicableFieldMRPType);
        common.waitUntilElementToBeVisible(restrictiveValue);
        common.findElement(restrictiveValue);
        common.waitUntilElementToBeVisible(restrictiveValueTypeToSearch);
        common.log("Verified Header as Restrictive value");
        common.jsClick(restrictiveValueTypeToSearch);
        common.log("Click on Restrictive value search field");
        common.waitUntilElementToBeVisible(restrictiveValueInput);
        common.jsClick(restrictiveValueInput);
        common.type(restrictiveValueInput, "No planning");
        common.waitUntilElementToBeVisible(noPlanningOption);
        common.jsClick(noPlanningOption);
        common.log("Selected No planning under MRP Type");
        common.moveToElementAndClick(applicableFieldValuesHeader);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(searchInApplicableField);
        common.type(searchInApplicableField, "ABC indicator");
        common.waitUntilElementToBeVisible(applicableFieldABCIndicator);
        common.findElement(applicableFieldABCIndicator).click();
        common.waitUntilElementToBeVisible(restrictiveValue);
        common.findElement(restrictiveValue);
        common.log("Verified Header as Restrictive value");
        common.jsClick(restrictiveValueTypeToSearch);
        common.log("Click on Restrictive value search field");
        common.waitUntilElementToBeVisible(restrictiveValueInput);
        common.jsClick(restrictiveValueInput);
        common.type(restrictiveValueInput, "significant material");
        common.waitUntilElementToBeVisible(significantMaterialOption);
        common.jsClick(significantMaterialOption);
        common.log("Selected Significant material under ABC Indicator");
        common.waitUntilElementToBeVisible(searchInApplicableField);
        common.moveToElementAndClick(applicableFieldValuesHeader);

        common.waitForLoad(driver);
        common.type(searchInApplicableField, "Industry Sector");
        common.waitUntilElementToBeVisible(applicableFieldIndustrySector);
        common.jsClick(applicableFieldIndustrySector);
        common.waitUntilElementToBeVisible(defaultValue);
        common.findElement(defaultValue);
        common.log("Verified Header as Default value");
        common.type(defaultValueTypeToSearch, "Plant engin./construction");
        common.waitUntilElementToBeVisible(plantEngineOption);
        common.jsClick(plantEngineOption);
        common.log("Selected Plant engin./construction under Industry Sector");
        common.waitUntilElementToBeVisible(searchInApplicableField);
        common.moveToElementAndClick(applicableFieldValuesHeader);

        common.waitForLoad(driver);
        common.type(searchInApplicableField, "Production Unit");
        common.jsClick(applicableFieldProductionUnit);
        common.waitUntilElementToBeVisible(defaultValue);
        common.findElement(defaultValue);
        common.waitUntilElementToBeVisible(defaultValueTypeToSearch);
        common.log("Verified Header as Default value");
        common.type(defaultValueTypeToSearch, "1/minute");
        common.jsClick(productionUnitOption);
        common.log("Selected 1/minute under Production Unit");

        common.waitUntilElementToBeVisible(saveButton);
        common.jsClick(saveButton);
        common.log("Click on save button");

        common.waitUntilElementToBeVisible(SuccessMessage);
        common.findElement(SuccessMessage);

        String successMessage=common.findElement(SuccessMessage).getText();
        common.log("Success message after applying Defaults And Restriction in Forms is :"+successMessage);

        common.waitUntilElementToBeVisible(crossIconApplicationFieldValue);
        common.jsClick(crossIconApplicationFieldValue);
        common.log("Closing Fields Value screen");

        common.waitUntilElementToBeVisible(crossIconS);
        common.jsClick(crossIconS);
        common.log("Closing the Form");
        common.pause(5);

    }

    public void verifyAppliedRestrictionsAndDefaultsFormInFlow() throws Exception {
        goToMaterialMasterSectionForDefaultAndRestriction();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        if (common.isElementDisplayed(defaultRescritionOption)) {
            common.log("Click on Default and Restriction flow option");
            common.jsClick(defaultRescritionOption);
        }

        common.waitUntilElementToBeVisible(headerData);

        common.jsClick(volumeUnitField);
        common.type(volumeUnitField, "QA");
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        if (common.isElementDisplayed(dropValue2)) {
            common.log("Script failed 2 options were there");
            profileIcon.click();
        } else {
            common.log("Verified only one value appears for Volume Unit");
        }
        volumeUnitField.sendKeys(Keys.DOWN);
        volumeUnitField.sendKeys(Keys.ENTER);
        common.pause(5);

        common.scrollToElement(labOfficeField);
        common.jsClick(labOfficeField);
        common.type(labOfficeField, "Laboratory 1");
        common.pause(5);

        if (common.isElementDisplayed(dropValue2)) {
            common.log("Script failed 2 options were there");
            profileIcon.click();
        } else {
            common.log("Verified only one value appears for Lab/Office");
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        common.pause(10);

        common.log("Expanding the plant");
        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.findElementBy(plantDataTreeIcon, "Adding new Plant Hierarchy").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(plant0001Plus);
        common.pause(10);
        common.jsClick(plant0001Plus);
        common.log("Selecting Plant 0001");
        common.pause(5);

        common.scrollToElement(mrpType);
        common.jsClick(mrpType);
        common.fieldClear(mrpType,"Clear the MRP type field");
        common.log("Enter the 'No planning' in MRP type field");
        common.type(mrpType, "No planning");
        common.waitUntilElementToBeVisible(dropValue1);
        if (common.isElementDisplayed(dropValue2)) {
            common.log("Script failed 2 options were there");
            profileIcon.click();
        } else {
            common.log("Verified only one value appears for MRP Type");
        }
        common.jsClick(dropValue1);

        common.waitUntilElementToBeVisible(AbcIndicatorField);
        common.scrollToElement(AbcIndicatorField);
        common.jsClick(AbcIndicatorField);
        common.type(AbcIndicatorField, "Significant Material");
        common.waitUntilElementToBeVisible(dropValue1);
        if (common.isElementDisplayed(dropValue2)) {
            common.log("Script failed 2 options were there");
            profileIcon.click();
        } else {
            common.log("Verified only one value appears for ABC Indicator");
        }
        common.jsClick(dropValue1);

        common.waitUntilElementToBeVisible(industrySector);
        common.scrollToElement(industrySector);
        common.waitUntilElementToBeVisible(industrySector);
        String defaultValueI = common.findElement(industrySector).getAttribute("value");
        common.log("Verify the Default value for industry sector: " + defaultValueI);
        common.assertTwoValuesAreEqual("A -- Plant engin./construction", defaultValueI);

        common.scrollToElement(productionUnit);
        common.waitUntilElementToBeVisible(productionUnit);
        common.jsClick(productionUnit);
        String defaultValueProd = common.findElement(productionUnit).getAttribute("value");
        common.log("Verify the Default value for production unit:" + defaultValueProd);
        common.assertTwoValuesAreEqual("PMI -- 1/minute", defaultValueProd);

        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        common.waitUntilElementToBeVisible(errorMessage);
        common.log("Number setting combination not followed error appear");

        common.jsClick(materialType);
        common.log("Select material type: ERSA");
        common.type(materialType, "ERSA");
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        common.waitUntilElementToBeInvisible(headerData);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Data tab verified");

    }

    /**
     * Go To Material Master Section for Default and Restriction
     */
    public void goToMaterialMasterSectionForDefaultAndRestriction() throws Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.startTime();
        common.refreshPage();
        common.pause(20);
        common.log("Click on Data Tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side menu");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(5);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
            common.pause(5);
        }
    }

    /**
     * Verify Sign out Scenario
     */
    public void initiatorSignOut() throws Exception {
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.pause(5);
            common.jsClick(signOut);
        }
    }

    /**
     * Remove Existing Applied form
     */
    public void removeExistingAppliedForm() throws Exception {
        common.type(searchInForms, "Default and restriction");
        common.pause(2);

        common.findElement(defaultAndRestrictionOption);

        common.jsClick(actionIConForDefaultAndRestrictionForm);
        common.log("Click on action button for Default and restriction");

        common.jsClick(dropValueForDefaultAndRestriction);
        common.log("Selecting Default and restriction value from drop down");
        common.pause(10);

        if (common.isElementDisplayed(crossIconForLabOffice)) {
            common.jsClick(crossIconForLabOffice);
            common.log("Removing Lab/office Field");
            common.waitUntilElementToBeVisible(confirmationPopup);
            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(15);
        }

        if (common.isElementDisplayed(crossIconForVolUnit)) {
            common.jsClick(crossIconForVolUnit);
            common.log("Removing Volume unit Field");
            common.waitUntilElementToBeVisible(confirmationPopup);

            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(15);
        }
        if (common.isElementDisplayed(crossIconForIndustrySector)) {
            common.jsClick(crossIconForIndustrySector);
            common.log("Removing Industry Sector Field");
            common.waitUntilElementToBeVisible(confirmationPopup);

            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(15);
        }
        if (common.isElementDisplayed(crossIconForMRPType)) {
            common.jsClick(crossIconForMRPType);
            common.log("Removing MRP Type Field");
            common.waitUntilElementToBeVisible(confirmationPopup);

            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(15);
        }
        if (common.isElementDisplayed(crossIconForProductionUnit)) {
            common.jsClick(crossIconForProductionUnit);
            common.log("Removing Production Unit Field");
            common.waitUntilElementToBeVisible(confirmationPopup);

            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(15);
        }

        if (common.isElementDisplayed(crossIconForABCIndicator)) {
            common.jsClick(crossIconForABCIndicator);
            common.log("Removing ABC Indicator Field");
            common.waitUntilElementToBeVisible(confirmationPopup);

            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(15);
        }
        if (common.isElementDisplayed(crossIconForProductionUnit)) {
            common.jsClick(crossIconForProductionUnit);
            common.log("Removing Production Unit Field");
            common.waitUntilElementToBeVisible(confirmationPopup);

            common.waitUntilElementToBeVisible(confirmDelete);
            common.findElementBy(confirmDelete, "Click on Yes option").click();
            common.pause(10);

        }
        common.findElement(saveButton).click();
        common.log("Click on save button");
        common.waitUntilElementToBeVisible(SuccessMessage);
        common.findElement(SuccessMessage);

        String successMessage=common.findElement(SuccessMessage).getText();
        common.log("Success message after removing Existing Applied Form :"+successMessage);

    }

    public void configureHeaderToHierarchyDependencyRule() throws Exception {
        common.waitUntilElementToBeVisible(dependencyRule);
        common.jsClick(dependencyRule);

        common.waitUntilElementToBeVisible(rulesHeader);

        if (common.isElementDisplayed(headerPlantRule)) {
            common.log("Header + Plant Rule already there");
            common.log("Close the dependency rule page");
            common.jsClick(crossIconDependencyRule);
        } else {
            common.log("Click on add button");
            common.jsClick(addButtonDependencyRule);

            common.log("Click on new rule option");
            common.jsClick(newRuleOption);

            common.waitUntilElementToBeVisible(inputSourceField);
            common.log("Select Material type as a source field");
            common.jsClick(inputSourceField);
            common.type(inputSourceField, "Material type");

            common.waitUntilElementToBeVisible(materialTypeOption);
            common.log("Select Material type as a source field");
            common.jsClick(materialTypeOption);

            common.waitUntilElementToBeVisible(inputTargetField);
            common.log("Select Plant as a target field");
            common.jsClick(inputTargetField);
            common.type(inputTargetField, "Plant");

            common.waitUntilElementToBeVisible(plantOption);
            common.log("Select Plant Option as a target field");
            common.jsClick(plantOption);

            common.log("Click on Save Dependency Rule");
            common.jsClick(saveDependencyRule);

            common.waitUntilElementToBeVisible(successMessageToast);

            common.log("Click on New Condition button");
            common.jsClick(newConditionButton);

            common.waitUntilElementToBeVisible(inputValueSourceField);
            common.log("Select Spare part option for source field");
            common.jsClick(inputValueSourceField);
            common.type(inputValueSourceField, "Spare part");

            common.waitUntilElementToBeVisible(sparePartOptionSource);
            common.log("Select spare Part Option");
            common.jsClick(sparePartOptionSource);

            common.waitUntilElementToBeVisible(inputValueTargetField);
            common.log("Select Plant 0001 option for target field");
            common.jsClick(inputValueTargetField);
            common.type(inputValueTargetField, "Plant 0001");

            common.waitUntilElementToBeVisible(plant0001OptionTarget);
            common.log("Select Plant 0001 Option");
            common.jsClick(plant0001OptionTarget);

            common.jsClick(saveCondition);
            common.log("Click on Save condition");

            common.waitUntilElementToBeVisible(addNewConditionButton);
            common.log("Click on add new Condition button");
            common.jsClick(addNewConditionButton);

            common.waitUntilElementToBeVisible(inputValueSourceField);
            common.log("Select Spare part option for source field");
            common.jsClick(inputValueSourceField);
            common.type(inputValueSourceField, "Spare part");

            common.waitUntilElementToBeVisible(sparePartOptionSource);
            common.log("Select spare Part Option");
            common.jsClick(sparePartOptionSource);

            common.waitUntilElementToBeVisible(inputValueTargetField);
            common.log("Select Plant 0002 option for target field");
            common.jsClick(inputValueTargetField);
            common.type(inputValueTargetField, "Plant 0002");

            common.waitUntilElementToBeVisible(plant0002OptionTarget);
            common.log("Select Plant 0002 Option");
            common.jsClick(plant0002OptionTarget);

            common.jsClick(saveCondition);
            common.log("Click on Save condition");

            //commented for future use
//            common.waitUntilElementToBeVisible(elipssisIconRule1);
//            common.log("Click on ellipsis icon for create rule");
//            common.jsClick(elipssisIconRule1);
//
//            common.waitUntilElementToBeVisible(renameOption);
//            common.log("Select rename option");
//            common.jsClick(renameOption);
//
//            common.waitUntilElementToBeVisible(inputFieldRuleName);
//            common.log("Enter rule name Header+Plant");
//            common.jsClick(inputFieldRuleName);
//            common.moveToElementAndClick(inputFieldRuleName);
//
//            Actions actions = new Actions(driver);
//            actions.sendKeys(Keys.META,"a");
//            actions.sendKeys(Keys.DELETE);
//            actions.sendKeys(Keys.CONTROL,"a");
//            actions.sendKeys(Keys.DELETE);
//            actions.sendKeys("Header+Plant");

            common.log("Click on close Dependency Rule");
            common.waitUntilElementToBeVisible(crossIconDependencyRule);
            common.jsClick(crossIconDependencyRule);

        }
        common.log("Close Dependency Form");
        common.jsClick(closeDependencyForm);
        common.log("Close Form N Rules");
        common.jsClick(closeFormNRules);

    }

    public void verifyConfiguredHeaderToHierarchyDependencyRuleOnTransactionScreen() throws Exception {
        common.waitUntilElementToBeVisible(materialType);
        common.log("Click on Material type field");
        common.jsClick(materialType);

        common.waitUntilElementToBeVisible(sparePartOption);
        common.log("Select spare part option");
        common.jsClick(sparePartOption);

        common.jsClick(plantDataTreeIcon);
        common.log("Click on Plant data tree icon");
        Assert.assertTrue(common.isElementDisplayed(Plant0001HierarchyLabel));
        Assert.assertTrue(common.isElementDisplayed(Plant0002HierarchyLabel));
        common.log("Verified Plant 0001 and Plant 0002 option is there");
        Assert.assertFalse(common.isElementDisplayed(plant0003Grid));
        common.log("Verified Plant 0003 option is not there");
    }
    public void configureHierarchyToHeaderDependencyRule() throws Exception {
        common.waitUntilElementToBeVisible(dependencyRule);
        common.jsClick(dependencyRule);

        common.waitUntilElementToBeVisible(rulesHeader);

        if (common.isElementDisplayed(plantHeaderRule)) {
            common.log("Plant + Header Rule already there");
            common.log("Close the dependency rule page");
            common.jsClick(crossIconDependencyRule);
        } else {
            common.log("Click on add button");
            common.jsClick(addButtonDependencyRule);

            common.log("Click on new rule option");
            common.jsClick(newRuleOption);

            common.waitUntilElementToBeVisible(inputSourceField);
            common.log("Select Plant as a Source field");
            common.jsClick(inputSourceField);
            common.type(inputSourceField, "Plant");

            common.waitUntilElementToBeVisible(plantOption);
            common.log("Select Plant Option as a source field");
            common.jsClick(plantOption);

            common.waitUntilElementToBeVisible(inputTargetField);
            common.log("Select Material type as a target field");
            common.jsClick(inputTargetField);
            common.type(inputTargetField, "Base Unit of Measure");

            common.waitUntilElementToBeVisible(buomOption);
            common.log("Select Base Unit of Measure as a target field");
            common.jsClick(buomOption);

            common.log("Click on Save Dependency Rule");
            common.jsClick(saveDependencyRule);

            common.waitUntilElementToBeVisible(successMessageToast);

            common.log("Click on New Condition button");
            common.jsClick(newConditionButton);

            common.waitUntilElementToBeVisible(inputValueSourceField);
            common.log("Select Plant 0001 option for source field");
            common.jsClick(inputValueSourceField);
            common.type(inputValueSourceField, "Plant 0001");
            common.waitUntilElementToBeVisible(plant0001OptionTarget);
            common.log("Select Plant 0001 Option");
            common.jsClick(plant0001OptionTarget);

            common.waitUntilElementToBeVisible(inputValueTargetField);
            common.log("Select Base Unit of Measure option for target field");
            common.jsClick(inputValueTargetField);
            common.type(inputValueTargetField, "Percentage");

            common.waitUntilElementToBeVisible(percentageOptionTarget);
            common.log("Select Percentage Option");
            common.jsClick(percentageOptionTarget);

            common.jsClick(saveCondition);
            common.log("Click on Save condition");

            common.log("Click on close Dependency Rule");
            common.waitUntilElementToBeVisible(crossIconDependencyRule);
            common.jsClick(crossIconDependencyRule);

        }
        common.log("Close Dependency Form");
        common.jsClick(closeDependencyForm);
        common.log("Close Form N Rules");
        common.jsClick(closeFormNRules);

    }
    public void verifyConfiguredHierarchyToHeaderDependencyRuleOnTransactionScreen() throws Exception {
        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.jsClick(plantDataTreeIcon);

        common.waitUntilElementToBeVisible(plant0001Plus);
        common.jsClick(plant0001Plus);

        common.waitUntilElementToBeVisible(valuationData);
        common.waitUntilElementToBeClickable(baseUnitOfMeasureInputField);
        common.pause(10);

        common.log("Value of Base unit of measure field: "+baseUnitOfMeasureInputField.getAttribute("value"));
        Assert.assertEquals(baseUnitOfMeasureInputField.getAttribute("value"),"% -- Percentage");
    }
    public void configureHierarchyToGridDependencyRule() throws Exception {
        common.waitUntilElementToBeVisible(dependencyRule);
        common.jsClick(dependencyRule);

        common.waitUntilElementToBeVisible(rulesHeader);

        if (common.isElementDisplayed(plantGridRule)) {
            common.log("Plant + Grid Rule already there");
            common.log("Close the dependency rule page");
            common.jsClick(crossIconDependencyRule);
        } else {
            common.log("Click on add button");
            common.jsClick(addButtonDependencyRule);

            common.log("Click on new rule option");
            common.jsClick(newRuleOption);

            common.waitUntilElementToBeVisible(inputSourceField);
            common.log("Select Plant as a Source field");
            common.jsClick(inputSourceField);
            common.type(inputSourceField, "Plant");

            common.waitUntilElementToBeVisible(plantOption);
            common.log("Select Plant Option as a source field");
            common.jsClick(plantOption);

            common.waitUntilElementToBeVisible(inputTargetField);
            common.log("Select Unit Weight as a target field");
            common.jsClick(inputTargetField);
            common.type(inputTargetField, "Unit Weight");

            common.waitUntilElementToBeVisible(unitWeightOption);
            common.log("Select Unit Weight as a target field");
            common.jsClick(unitWeightOption);

            common.log("Click on Save Dependency Rule");
            common.jsClick(saveDependencyRule);

            common.waitUntilElementToBeVisible(successMessageToast);

            common.log("Click on New Condition button");
            common.jsClick(newConditionButton);

            common.waitUntilElementToBeVisible(inputValueSourceField);
            common.log("Select Plant 0001 option for source field");
            common.jsClick(inputValueSourceField);
            common.type(inputValueSourceField, "Plant 0001");
            common.waitUntilElementToBeVisible(plant0001OptionTarget);
            common.log("Select Plant 0001 Option");
            common.jsClick(plant0001OptionTarget);

            common.waitUntilElementToBeVisible(inputValueTargetField);
            common.log("Select Unit1 option for target field");
            common.jsClick(inputValueTargetField);
            common.type(inputValueTargetField, "Unit1");

            common.waitUntilElementToBeVisible(unit1OptionTarget);
            common.log("Select Unit1 Option");
            common.jsClick(unit1OptionTarget);

            common.jsClick(saveCondition);
            common.log("Click on Save condition");

            common.log("Click on close Dependency Rule");
            common.waitUntilElementToBeVisible(crossIconDependencyRule);
            common.jsClick(crossIconDependencyRule);

        }
        common.log("Close Dependency Form");
        common.jsClick(closeDependencyForm);
        common.log("Close Form N Rules");
        common.jsClick(closeFormNRules);

    }
    public void verifyConfiguredHierarchyToGridDependencyRuleOnTransactionScreen() throws Exception {
        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.log("Click on plant tree icon");
        common.jsClick(plantDataTreeIcon);

        common.waitUntilElementToBeVisible(plant0001Plus);
        common.log("Select Plant 0001 option");
        common.jsClick(plant0001Plus);

        common.waitUntilElementToBeVisible(valuationData);
        common.waitUntilElementToBeClickable(materialType);

        common.log("Click on + icon for AUOM table grid");
        common.jsClick(addTableRecord);

        common.waitUntilElementToBeVisible(unitWeightFieldGrid);
        common.log("Close the form");
        common.jsClick(closeFormview);

        common.log("Click on + icon for AUOM table grid again");
        common.jsClick(addTableRecord);

        common.waitUntilElementToBeVisible(unitWeightFieldGrid);
        common.pause(10);

        common.log("Value of Unit Weight field: "+unitWeightFieldGrid.getAttribute("value"));
        Assert.assertEquals(unitWeightFieldGrid.getAttribute("value"),"U! -- Unit1");

    }
    public void configureHierarchyToHierarchyDependencyRule() throws Exception {
        common.waitUntilElementToBeVisible(dependencyRule);
        common.jsClick(dependencyRule);

        common.waitUntilElementToBeVisible(rulesHeader);

        if (common.isElementDisplayed(plantPlantRule)) {
            common.log("Plant + Plant Rule already there");
            common.log("Close the dependency rule page");
            common.jsClick(crossIconDependencyRule);
        } else {
            common.log("Click on add button");
            common.jsClick(addButtonDependencyRule);

            common.log("Click on new rule option");
            common.jsClick(newRuleOption);

            common.waitUntilElementToBeVisible(inputSourceField);
            common.log("Select MRp type as a Source field");
            common.jsClick(inputSourceField);
            common.type(inputSourceField, "MRP Type");

            common.waitUntilElementToBeVisible(mrpTypeOptionSource);
            common.log("Select MRP Type Option as a source field");
            common.jsClick(mrpTypeOptionSource);

            common.waitUntilElementToBeVisible(inputTargetField);
            common.log("Select Purchasing org as a target field");
            common.jsClick(inputTargetField);
            common.type(inputTargetField, "Purchasing org");

            common.waitUntilElementToBeVisible(purchaseOrgOptionTarget);
            common.log("Select Purchasing org as a target field");
            common.jsClick(purchaseOrgOptionTarget);

            common.log("Click on Save Dependency Rule");
            common.jsClick(saveDependencyRule);

            common.waitUntilElementToBeVisible(successMessageToast);

            common.log("Click on New Condition button");
            common.jsClick(newConditionButton);

            common.waitUntilElementToBeVisible(inputValueSourceField);
            common.log("Select M1 option for source field");
            common.jsClick(inputValueSourceField);
            common.type(inputValueSourceField, "M1");
            common.waitUntilElementToBeVisible(m1MrpTypeOptionSource);
            common.log("Select MPS, fixing type -1-' Option");
            common.jsClick(m1MrpTypeOptionSource);

            common.waitUntilElementToBeVisible(inputValueTargetField);
            common.log("Select Unit1 option for target field");
            common.jsClick(inputValueTargetField);
            common.type(inputValueTargetField, "0001");

            common.waitUntilElementToBeVisible(purchaseOrg0001OptionTarget);
            common.log("Select 0001 Option");
            common.jsClick(purchaseOrg0001OptionTarget);

            common.jsClick(saveCondition);
            common.log("Click on Save condition");

            common.log("Click on close Dependency Rule");
            common.waitUntilElementToBeVisible(crossIconDependencyRule);
            common.jsClick(crossIconDependencyRule);

        }
        common.log("Close Dependency Form");
        common.jsClick(closeDependencyForm);
        common.log("Close Form N Rules");
        common.jsClick(closeFormNRules);

    }
    public void verifyConfiguredHierarchyToHierarchyDependencyRuleOnTransactionScreen() throws Exception {
        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.log("Click on plant tree icon");
        common.jsClick(plantDataTreeIcon);

        common.waitUntilElementToBeVisible(plant0001Plus);
        common.log("Select Plant 0001 option");
        common.jsClick(plant0001Plus);

        common.waitUntilElementToBeVisible(valuationData);
        common.waitUntilElementToBeClickable(mrpTypeInputField);

        common.log("Select MRP type field value M1");
        common.jsClick(mrpTypeInputField);
        common.type(mrpTypeInputField, "M1");
        common.waitUntilElementToBeVisible(m1MrpTypeOption);
        common.jsClick(m1MrpTypeOption);

        common.waitUntilElementToBeVisible(purchasingOrg);
        common.pause(10);

        common.log("Value of Purchasing org field: "+purchasingOrg.getAttribute("value"));
        Assert.assertEquals(purchasingOrg.getAttribute("value"),"0001 -- 0001");

    }


}