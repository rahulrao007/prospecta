package Page;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.PlatformObjectEntity;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class DuplicateRuleWithRejectionPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    public static String automationNumberDupliateCheckPO;
    public static String automationNumberForDuplicateRuleRejection;

    public DuplicateRuleWithRejectionPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
    }

    private static String recordNumber = "";
    private String automationNumberValue = "";

    /**
     * Verify Duplicate Rule with Rejection for Platform object
     *
     * @throws IOException
     */
    public void add_Duplicate_record_In_Platform_Object(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");

        goToPlatformObject();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Duplicate Rule with Rejection U");
        common.findElement(flowDuplicateRuleWithRejection).click();

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(1).getCell(0).getStringCellValue());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        platformObjectEntity.setTextNumValue(sheet.getRow(1).getCell(1).getStringCellValue());
        common.log("Enter Text Numeric Value: " + platformObjectEntity.getTextNumValue());
        common.type(textNumValueInput, platformObjectEntity.getTextNumValue());

        platformObjectEntity.setAutomationNumberDuplicateRule(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + platformObjectEntity.getAutomationNumberDuplicateRule());
        automationNumberForDuplicateRuleRejection = platformObjectEntity.getAutomationNumberDuplicateRule();
        common.type(automationNumberWF9, platformObjectEntity.getAutomationNumberDuplicateRule());

        platformObjectEntity.setListDropdownValue(sheet.getRow(1).getCell(2).getStringCellValue());
        common.log("Select List Dropdown");
        common.jsClick(listDropdown);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        common.pause(10);
        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify possible duplicates records should found.");
        common.waitUntilElementToBeVisible(duplicateRecord);
        softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(), "Dupicate reocrd are not found");
        String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
        common.log("Duplicate record is :  " + duplicateRecordValue);

        common.log("Click on ignore button");
        common.jsClick(ignoreButton);
        common.pause(20);

        if (common.isElementDisplayed(ignoreButton)){
            common.log("Click on ignore button inside if");
            common.moveToElementAndClick(ignoreButton);
            common.pause(10);
//            common.jsClick(ignoreButton);
        }

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

    }

    public void edit_Duplicate_record_In_Platform_Object(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");

        goToPlatformObject();
        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, automationNumberForDuplicateRuleRejection);
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.jsClick(actionIconForFirstValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(edit);
        common.jsClick(edit);
        common.log("Click on Edit Button");

        common.log("Select Duplicate Rule With Rejection flow");
        common.jsClick(flowDuplicateRuleWithRejection);

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(1).getCell(0).getStringCellValue());
        common.fieldClear(textCharInput, "Clear the existing value of TExt Char");
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        platformObjectEntity.setNewListDropdownValue(sheet.getRow(1).getCell(2).getStringCellValue());
        common.log("Update List Dropdown");
        common.findElement(listDropdown).click();
        common.fieldClear(listDropdown, "Clear the existing value from List Dropdown");
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get New List Dropdown from Excel: " + platformObjectEntity.getNewListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getNewListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on Save button");
        common.jsClick(uSaveBtn);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify possible duplicates records should found.");
        common.waitUntilElementToBeVisible(duplicateRecord);
        softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(), "Dupicate reocrd are not found");
        String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
        common.log("Duplicate record is :  " + duplicateRecordValue);

        common.jsClick(ignoreButton);
        common.log("Click on ignore button");

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

    }

    public void add_New_record_Value_In_Platform_Object(SoftAssert softAssert) throws IOException {

        String newTextcharValue = "poject" + common.generateRandomNumber(5);
        platformObjectEntity.setNewTextChar(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.waitUntilElementToBeClickable(textCharInput);
        common.log( "Clear the existing value from text char");
        common.type(textCharInput,platformObjectEntity.getNewTextChar());

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        submitBtn.click();
        common.pause(20);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    public void add_New_record_Value_In_Platform_Object_after_Edit(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");

        String newTextcharValue = "poject" + common.generateRandomNumber(7);
        platformObjectEntity.setNewTextChar(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar());

        common.moveToElement(textCharInput);
        common.waitUntilElementToBeVisible(clearListDropDownValue);
        common.log("Clear existing value of list dropdown");
        common.jsClick(clearListDropDownValue);
        platformObjectEntity.setNewListDropdownValue(sheet.getRow(2).getCell(1).getStringCellValue());
        common.log("Select List Dropdown");
        common.jsClick(listDropdown);
        common.jsClick(listDropdown);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getNewListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getNewListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on save button");
        common.jsClick(uSaveBtn);
        common.pause(30);

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    public void add_New_record_Value_In_Platform_Object_after_Edit_rejection_rule(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");

        String newTextcharValue = "poject" + common.generateRandomNumber(7);
        platformObjectEntity.setNewTextChar(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar());

        platformObjectEntity.setNewListDropdownValue(sheet.getRow(1).getCell(5).getStringCellValue());
        common.log("Update List Dropdown");
        common.findElement(listDropdown).click();
        common.fieldClear(listDropdown, "Clear the existing value from List Dropdown");
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get New List Dropdown from Excel: " + platformObjectEntity.getNewListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getNewListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on save button");
        common.jsClick(uSaveBtn);
        common.pause(30);

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);
    }

    public void viewProcessLog(SoftAssert softAssert) throws Exception {

        common.refreshPage();
        common.pause(20);

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, platformObjectEntity.getAutomationNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);

            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));
            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(3);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(15);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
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
            // common.pause(5);
        }
    }

    public void viewProcessLogDuplicateRejectionRule(SoftAssert softAssert) throws Exception {
        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, platformObjectEntity.getAutomationNumberDuplicateRule());
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED", "Process Log Status verification Failed");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

            //	common.log("Click on view email logs");

//			common.findElement(viewEmailLogs).click();
//			common.pause(40);
//			if (common.isElementDisplayed(viewDetailsHeader)) {
//				common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//				List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//				common.log("Columns in email logs page : >>");
//				for (WebElement e : eleColumns) {
//					common.pause(3);
//					common.log("Value is: " + e.getText());
//				}
//			}
//			common.pause(15);
//			common.log("Close View email logs page ");
//			common.jsClick(closeButtonViewEmailLogs);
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
            // common.pause(5);
        }
    }

    public void verifyDetailsOnSummaryPage(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on action button for first value");
        common.jsClick(summaryOption);
        common.log("Click on Summary option");
        //		common.pause(5);
        common.log("Click on Duplicate Rule With Rejection");
        common.waitUntilElementToBeVisible(flowDuplicateRuleWithRejection).click();
        common.pause(10);

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar(),
                "Assertion Failed for TEXT CHAR");

        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

//		softAssert.assertEquals(listDropdown.getAttribute("value").split("--")[0].trim(), platformObjectEntity.getNewListDropdownValue().split("--")[0].trim(),
//				"Assertion Failed for List Dropdown");

        common.jsClick(closeIcon);
        common.log("Click on close icon");
    }

    public void add_Duplicate_textChar_Value_from_Reviewer() throws IOException {
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();
        common.pause(8);

        common.log("Click on approve");
        common.jsClick(approveButtonApprover);

        common.waitUntilElementToBeVisible(textCharInput);

        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    public void verify_Process_Logs_In_Reviewers_Account(SoftAssert softAssert) throws Exception {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");

        common.refreshPage();
        common.pause(8);
        
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Homa tab");

        common.waitUntilElementToBeVisible(inProgressMenu).click();
        common.jsClick(inProgressMenu);
        common.log("Click on In Progress tab");

        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.findElement(statusReady).isDisplayed()) {
                common.findElement(processLogTitle).click();
            }

            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED", "Process Log Status verification Failed");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            common.log("Verifying TEXT CHAR shown correct in forms Before");
            softAssert.assertEquals(common.findElement(textCharBefore).getText(), platformObjectEntity.getNewTextChar(),
                    "Before Text Char in form " + common.findElement(textCharBefore).getText());

            common.log("Verifying TEXT CHAR shown correct in forms After");
            softAssert.assertEquals(common.findElement(textCharAfter).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),
                    "After Text Char in form " + common.findElement(textCharAfter).getText());

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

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
//			// common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void send_For_Correction_From_Approval(SoftAssert softAssert) throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action icon for first value");

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(textCharInput);

//		common.log("Click on Approve Button");
//		common.waitUntilElementToBeVisible(approveButton).click();
//		common.pause(20);
        common.log("Click on my down");
        common.waitUntilElementToBeVisible(approveDropDownIcon);
        common.findElement(approveDropDownIcon).click();

        common.pause(5);
        common.log("Click on Send For Correction Option");
        common.findElement(sendForCorrectionOption).click();
        common.pause(5);

        common.log("Enter rejection comment");
        common.findElement(rejectionCommentBox).sendKeys("Rejected new record");

        common.log("Click on Submit for rejection Flow");
        common.findElement(submitButtonRejectionFlow).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(myReqTab);
        common.log("Verified My request tab");
        common.assertElementPresent(myReqTab);

        if (common.isElementDisplayed(ignoreButton)) {
            common.waitUntilElementToBeVisible(ignoreButton);
            common.log("Verify that Ignore button should present after click on Submit button");
            softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

            common.log("Verify possible duplicates records should found.");
            common.waitUntilElementToBeVisible(duplicateRecord);
            softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(), "Duplicate record are not available");
            String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
            common.log("Duplicate record is :  " + duplicateRecordValue);

            common.findElementBy(ignoreButton, "Click on ignore button").click();

            boolean value = common.isElementDisplayed(errorMessage);
            softAssert.assertFalse(value);
            String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
            common.log("Error message is :  " + strProcessLog);

            common.findElementBy(approveBtnDownArrow, "Click on Approve button Dropdown").click();
            common.log("Click on Send For Correction Button");
            common.waitUntilElementToBeVisible(sendForCorrectionButton).click();

            common.log("Send for correction to: " + sheet.getRow(1).getCell(3).getStringCellValue());
            common.type(sendForCorrectionToStepButton, sheet.getRow(1).getCell(3).getStringCellValue());
            common.pause(5);
            common.findElement(sendForCorrectionToStepButton).sendKeys(Keys.DOWN);
            common.findElement(sendForCorrectionToStepButton).sendKeys(Keys.ENTER);

            common.log("Reason for Correction :  " + sheet.getRow(1).getCell(4).getStringCellValue());
            common.type(enterTextForRejection, sheet.getRow(1).getCell(4).getStringCellValue());

            common.findElementBy(submitButton, "Click on Submit  button").click();
        }
    }

    public void update_TextChar_value_from_Initiator(SoftAssert softAssert) throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");
        common.log("Click on My Request tab");
        common.waitUntilElementToBeVisible(myReqTab).click();
        common.waitUntilElementToBeClickable(myReqTab);
        common.jsClick(myReqTab);
        common.jsClick(myReqTab);
        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(8);
        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.findElementBy(firstIconMyRequestTab, "Click on first value action icon").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(automationNumberField);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();
        common.pause(10);

        common.log("Verify that Ignore button should present after click on Approve button");
        common.waitUntilElementToBeVisible(ignoreButton);
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify possible duplicates records should found.");
        common.waitUntilElementToBeVisible(duplicateRecord);
        softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(), "Duplicate record are not available");
        String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
        common.log("Duplicate record is :  " + duplicateRecordValue);

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        common.waitUntilElementToBeVisible(textCharInput);
        String newTextcharValue = "PObjectTesting" + common.generateRandomNumber(4);
        platformObjectEntity.setNewTextChar(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar());

        common.waitUntilElementToBeVisible(listDropdown);
        platformObjectEntity.setNewListDropdownValue(sheet.getRow(1).getCell(5).getStringCellValue());
        common.log("Update List Dropdown");
        common.pause(10);
        common.jsClick(listDropdown);
        common.fieldClear(listDropdown, "Clear the existing value from List Dropdown");
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get New List Dropdown from Excel: " + platformObjectEntity.getNewListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getNewListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();
        common.pause(30);
        common.waitUntilElementToBeClickable(dataTab);

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    public void view_ProcessLog_after_Updating_Data_From_Initiator(SoftAssert softAssert) throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");
        goToPlatformObject();
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(5);
//        common.jsClick(viewPLog);
        common.log("Select view process log option");
        //common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED", "Process Log Status verification Failed");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(30);
            common.log("Verifying List DropDown field name shown correct in forms Before");
            common.waitUntilElementToBeVisible(listDropDownValueBefore);
            softAssert.assertEquals(common.findElement(listDropDownValueBefore).getText().split("--")[0].trim(), sheet.getRow(1).getCell(0).getStringCellValue().split("--")[0].trim(),
                    "Before List DropDown in form " + common.findElement(listDropDownValueBefore).getText());

            common.log("Verifying List DropDown field name shown correct in forms After");
            softAssert.assertEquals(common.findElement(listDropDownValueAfter).getText().split("--")[0].trim(), sheet.getRow(1).getCell(5).getStringCellValue().split("--")[0].trim(),
                    "After List DropDown in form " + common.findElement(listDropDownValueAfter).getText());

            common.log("Verifying TEXT CHAR shown correct in forms Before");
            softAssert.assertEquals(common.findElement(textCharBefore).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),
                    "Before Text Char in form " + common.findElement(textCharBefore).getText());

            common.log("Verifying TEXT CHAR shown correct in forms After");
            softAssert.assertEquals(common.findElement(textCharAfter).getText(), platformObjectEntity.getNewTextChar(),
                    "After Text Char in form " + common.findElement(textCharAfter).getText());

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//
//			}
//			common.pause(15);
//			common.log("Close View email logs page ");
//			common.jsClick(closeButtonViewEmailLogs);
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
            // common.pause(5);
        }
    }

    public void verify_Data_In_Reviewer_After_Correction(SoftAssert softAssert) throws IOException {
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action icon for first value");

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(textCharInput);

        common.log("Verify Text Char Value is updated");
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar(),
                "Assertion Failed for TEXT CHAR");

        common.log("Verify Numeric Value is updated");
        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

        common.log("Verify List Dropdown Value is updated");
        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getNewListDropdownValue(),
                "Assertion Failed for List Dropdown");

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(dataTab);
        dataTab.click();
        common.log("Data tab verified");

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    public void verify_Process_Logs_In_Reviewers_Account_After_Correction(SoftAssert softAssert) throws Exception {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");

        common.pause(20);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.log("Click on InProgress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.jsClick(inProgressMenu);
        //common.waitUntilElementToBeVisible(inProgressMenu).click();
        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.findElement(statusReady).isDisplayed()) {
                common.findElement(processLogTitle).click();
            }

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED", "Process Log Status verification Failed");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChangesReviewer);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            if (header) {
                common.pause(10);
                common.log("Verifying List DropDown shown correct in forms Before");
                softAssert.assertEquals(common.findElement(listDropDownValueBefore).getText().split("--")[0].trim(), sheet.getRow(1).getCell(0).getStringCellValue().split("--")[0].trim(),
                        "Before List DropDown in form " + common.findElement(listDropDownValueBefore).getText());

                common.log("Verifying List DropDown shown correct in forms After");
                softAssert.assertEquals(common.findElement(listDropDownValueAfter).getText().split("--")[0].trim(), sheet.getRow(1).getCell(5).getStringCellValue().split("--")[0].trim(),
                        "After List DropDown in form " + common.findElement(listDropDownValueAfter).getText());

                common.log("Verifying TEXT CHAR shown correct in forms Before");
                softAssert.assertEquals(common.findElement(textCharBefore).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),
                        "Before Text Char in form " + common.findElement(textCharBefore).getText());

                common.log("Verifying TEXT CHAR shown correct in forms After");
                softAssert.assertEquals(common.findElement(textCharAfter).getText(), platformObjectEntity.getNewTextChar(),
                        "After Text Char in form " + common.findElement(textCharAfter).getText());

            }
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);

            common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void verify_Record_after_Correction_from_approval(SoftAssert softAssert) throws IOException {
        //XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.log("Verifying Data on Approval page");

        common.waitUntilElementToBeVisible(textCharInput);
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar(),
                "Assertion Failed for TEXT CHAR");

        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");


        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getNewListDropdownValue(),
                "Assertion Failed for new value of List Dropdown");

        common.pause(5);
        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(30);
        common.waitUntilElementToBeClickable(dataTab);

    }

    public void view_ProcessLog_after_Approval_from_Approvers_Account(SoftAssert softAssert) throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-518");
        goToPlatformObject();
        common.log("Verify Search field");
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        //common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            //common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED", "Process Log Status verification Failed");

            common.log("Click on view change");
            common.waitUntilElementToBeVisible(viewChangeOption);
            common.jsClick(viewChangeOption);

            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            common.log("Verifying List DropDown shown correct in forms Before");
            if (common.isElementDisplayed(listDropDownValueBefore)) {

                softAssert.assertEquals(common.findElement(listDropDownValueBefore).getText().split("--")[0].trim(), sheet.getRow(1).getCell(0).getStringCellValue().split("--")[0].trim(),
                        "Before List DropDown in form " + common.findElement(listDropDownValueBefore).getText());

                common.log("Verifying List DropDown shown correct in forms After");
                softAssert.assertEquals(common.findElement(listDropDownValueAfter).getText().split("--")[0].trim(), sheet.getRow(1).getCell(5).getStringCellValue().split("--")[0].trim(),
                        "After List DropDown in form " + common.findElement(listDropDownValueAfter).getText());
            }

            if (common.isElementDisplayed(textCharBefore)) {
                common.log("Verifying TEXT CHAR shown correct in forms Before");
                softAssert.assertEquals(common.findElement(textCharBefore).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),
                        "Before Text Char in form " + common.findElement(textCharBefore).getText());

                common.log("Verifying TEXT CHAR shown correct in forms After");
                softAssert.assertEquals(common.findElement(textCharAfter).getText(), platformObjectEntity.getNewTextChar(),
                        "After Text Char in form " + common.findElement(textCharAfter).getText());
            }

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//
//			}
//			common.pause(15);
//			common.log("Close View email logs page ");
//			common.jsClick(closeButtonViewEmailLogs);
            common.pause(10);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void goToPlatformObject() {
        common.refreshPage();
        common.pause(20);

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.pause(10);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Platform Object from left side menus");
        common.waitUntilElementToBeVisible(search).click();

        common.type(search, "Platform Object");
        common.waitUntilElementToBeVisible(platformObject);
        common.pause(10);
        common.findElement(platformObject).click();
        common.pause(10);
    }

    //**********Duplicate Rule For Platform Object*****************//

    public void add_Duplicate_record_In_Platform_Object_flow(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");

        goToPlatformObject();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Duplicate Check for Platform Object");
        common.jsClick(flowDuplicateCheckforPlatformObject);
        common.pause(10);

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(1).getCell(0).getStringCellValue());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        platformObjectEntity.setTextNumValue(sheet.getRow(1).getCell(2).getStringCellValue());
        common.log("Enter Text Numeric Value: " + platformObjectEntity.getTextNumValue());
        common.type(textNumValueInput, platformObjectEntity.getTextNumValue());

        platformObjectEntity.setTextDecimalValue(sheet.getRow(1).getCell(3).getStringCellValue() + ".00");
        common.log("Enter Text Decimal Value: " + platformObjectEntity.getTextDecimalValue());
        common.type(textDecimalValueInput, platformObjectEntity.getTextDecimalValue());

        platformObjectEntity.setAutomationNumber(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + platformObjectEntity.getAutomationNumber());
        automationNumberDupliateCheckPO = platformObjectEntity.getAutomationNumber();
        common.type(automationNumberWF9, platformObjectEntity.getAutomationNumber());

        platformObjectEntity.setListDropdownValue(sheet.getRow(1).getCell(1).getStringCellValue());
        common.log("Select List Dropdown");
        common.jsClick(listDropdown);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.pause(10);
        common.findElementBy(headerTextChar, "Text Char header is found");
        common.log("Verify List Dropdown header is found");
        common.pause(10);
        common.findElementBy(headerListDropDown, "List Dropdown header is found");

        common.pause(10);

//		common.log("Verify possible duplicates records should found.");
//		common.waitUntilElementToBeVisible(duplicateRecord);
//		softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),"Dupicate reocrd are not found");
//		String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
//		common.log("Duplicate record is :  " + duplicateRecordValue);

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertTrue(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

    }

    public void verifyDetailsOnSummaryPageForDuplicateCheck(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        //	common.pause(5);
        common.log("Click on Duplicate Check For platform object");
        common.waitUntilElementToBeVisible(flowDuplicateCheckforPlatformObject).click();

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        common.log("Verifying Text Char Value shown correct in Summary form");
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar(),
                "Assertion Failed for TEXT CHAR");

        common.log("Verifying Text Num value shown correct in Summary form");
        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

        common.log("Verifying Text Decimal Value shown correct in Summary form");
        softAssert.assertEquals(textDecimalValueInput.getAttribute("value"), platformObjectEntity.getTextDecimalValue(),
                "Assertion Failed for text Decimal Value");

        common.log("Verifying List Dropdown option shown correct in Summary form");
        common.pause(10);
        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getListDropdownValue(),
                "Assertion Failed for List Dropdown");

        common.waitForElementToBeClickable(driver, closeBtn, 250);
        common.jsClick(closeBtn);
        common.pause(30);
    }

    public void verify_Duplicate_textChar_Value_from_Reviewer(SoftAssert softAssert) throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();
        common.pause(8);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(textCharInput);

        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.pause(10);
        common.findElementBy(headerTextChar, "header text char is found");
        ;
        common.log("Verify List Dropdown header is found");
        common.pause(10);
        common.findElementBy(headerListDropDown, "header list dropdown is found");

//		common.log("Verify possible duplicates records should found.");
//		common.waitUntilElementToBeVisible(duplicateRecord);
//		softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),"Duplicate record are not available");
//		String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
//		common.log("Duplicate reocrd is :  " + duplicateRecordValue);

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertTrue(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        common.waitUntilElementToBeVisible(textCharInput);
        String newTextcharValue = "pObjectTesting" + common.generateRandomNumber(4);
        platformObjectEntity.setNewTextChar1(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar1());

        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.log("Data tab verified");
    }

    public void verify_Duplicate_textChar_Value_from_Reviewer_after_Edit(SoftAssert softAssert) throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();
        common.pause(8);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(textCharInput);

        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        common.waitUntilElementToBeVisible(clearListDropDownValue);
        common.log("Clear existing value of list dropdown");
        common.jsClick(clearListDropDownValue);
        platformObjectEntity.setListDropdownValue(sheet.getRow(1).getCell(1).getStringCellValue());
        common.log("Select List Dropdown");
        common.jsClick(listDropdown);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.log("Click on Approve Button");
        common.jsClick(approveButton);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("VVerify Text Char header is found");
        common.findElementBy(headerTextChar, "Text Char header is found");
        common.log("Verify List Dropdown header is found");
        common.findElementBy(headerListDropDown, "List Dropdown header is found");

//		common.log("Verify possible duplicates records should found.");
//		common.waitUntilElementToBeVisible(duplicateRecord);
//		softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),"Duplicate record are not available");
//		String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
//		common.log("Duplicate reocrd is :  " + duplicateRecordValue);

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertTrue(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        common.waitUntilElementToBeVisible(textCharInput);
        String newTextcharValue = "pObjectTesting" + common.generateRandomNumber(4);
        platformObjectEntity.setNewTextChar1(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar1());

        common.log("Click on Approve Button");
        common.jsClick(approveButton);

//		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    public void verify_Process_Logs_In_Reviewers_Account_Duplicate_Check(SoftAssert softAssert) throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");
        common.pause(20);
        common.refreshPage();
        common.log("Click on InProgress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.waitUntilElementToBeClickable(inProgressMenu);
        common.pause(10);
        common.jsClick(inProgressMenu);

        if(!inprogressHeadingWorkflow.isDisplayed()) {
            common.findElementBy(inProgressMenu, "Click on in-progress tab again").click();
        }

        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on first value action icon");
        common.jsClick(firstActionIconForInbox);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.findElement(statusReady).isDisplayed()) {
                common.findElement(processLogTitle).click();
            }

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            common.pause(25);

            common.log("Verifying TEXT CHAR shown correct in forms Before");
            common.findElementBy(textCharBefore, " Text Char Before is found");
            common.log("Verifying Text char shown correct in forms After");
            common.findElementBy(textCharAfter, " Text CHAR after is found");

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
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
//			common.pause(15);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
            common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void approve_Record_From_Approvers_Account() throws IOException {

        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action icon for first value");

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(textCharInput);

        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(40);

        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");

    }

    public void verifyDetailsOnSummaryPageForDuplicateCheckAfterApproval(SoftAssert softAssert) {
        goToPlatformObject();

        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, automationNumberDupliateCheckPO);
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());
        String strStatus = common.findElement(recordStatus).getText();
        common.log("Status of record is: " + strStatus);
        if (strStatus.equals("Error")) {
            common.findElementBy(clearSearchField, "Clear search field").click();
            common.pause(10);
            common.findElement(statusFilter).sendKeys("System");
            common.pause(5);
            common.waitUntilElementToBeVisible(actionIconForFirstValue);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on action button for first value");
        common.jsClick(summaryOption);
        common.log("Click on Summary option");
        //	common.pause(5);
        common.log("Click on Duplicate Check For platform object");
        common.waitUntilElementToBeVisible(flowDuplicateCheckforPlatformObject).click();

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        common.log("Verifying Text Char Value shown correct in Summary form");
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar1(),
                "Assertion Failed for TEXT CHAR");

        common.log("Verifying Text Num value shown correct in Summary form");
        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

        common.log("Verifying Text Decimal Value shown correct in Summary form");
        softAssert.assertEquals(textDecimalValueInput.getAttribute("value"), platformObjectEntity.getTextDecimalValue(),
                "Assertion Failed for text Decimal Value");

        common.log("Verifying List Dropdown option shown correct in Summary form");
        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getListDropdownValue(),
                "Assertion Failed for List Dropdown");

        common.waitForElementToBeClickable(driver, closeBtn, 250);
        common.jsClick(closeBtn);
        common.pause(30);

    }

    public void verifyDetailsOnSummaryPageForDuplicateCheckAfterApprovalAfterEdit(SoftAssert softAssert) {
        goToPlatformObject();

        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, automationNumberDupliateCheckPO);
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());
        String strStatus = common.findElement(recordStatus).getText();
        common.log("Status of record is: " + strStatus);
        if (strStatus.equals("Error")) {
            common.findElementBy(clearSearchField, "Clear search field").click();
            common.pause(10);
            common.findElement(statusFilter).sendKeys("System");
            common.pause(5);
            common.waitUntilElementToBeVisible(actionIconForFirstValue);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on action button for first value");
        common.jsClick(summaryOption);
        common.log("Click on Summary option");
        //	common.pause(5);
        common.log("Click on Duplicate Check For platform object");
        common.waitUntilElementToBeVisible(flowDuplicateCheckforPlatformObject).click();

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        common.log("Verifying Text Char Value shown correct in Summary form");
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar1(),
                "Assertion Failed for TEXT CHAR");

        common.log("Verifying Text Num value shown correct in Summary form");
        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

        common.log("Verifying Text Decimal Value shown correct in Summary form");
        softAssert.assertEquals(textDecimalValueInput.getAttribute("value"), platformObjectEntity.getTextDecimalValue(),
                "Assertion Failed for text Decimal Value");

        common.log("Verifying List Dropdown option shown correct in Summary form");
        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getListDropdownValue(),
                "Assertion Failed for List Dropdown");

        common.waitForElementToBeClickable(driver, closeBtn, 250);
        common.jsClick(closeBtn);
        common.pause(30);
    }

    //edit scenario

    public void edit_Duplicate_record_In_Platform_Object_flow(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");
//
//		goToPlatformObject();
//		common.refreshPage();
//		common.pause(10);
//		common.waitUntilElementToBeVisible(searchButton);
//		common.type(searchButton, automationNumberDupliateCheckPO);
//		common.pause(10);
//		common.waitUntilElementToBeVisible(applyButton);
//		common.jsClick(applyButton);
//		common.pause(20);
//
//		platformObjectEntity.setRecordNumber(getRecordNumber.getText());
//		common.log("User record id is: " + platformObjectEntity.getRecordNumber());
//
//		common.pause(30);
//		common.waitUntilElementToBeVisible(actionIconForFirstValue);
//		common.log("Click on first value action icon");
//		common.jsClick(actionIconForFirstValue);
//		common.pause(10);
//
//		common.waitUntilElementToBeVisible(edit);
//		common.jsClick(edit);
//		common.log("Click on Edit Button");

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(edit);
        common.jsClick(edit);
        common.log("Click on Edit Button");

        common.log("Click on Duplicate check For platform object");
        common.waitUntilElementToBeVisible(flowDuplicateCheckforPlatformObject);
        common.jsClick(flowDuplicateCheckforPlatformObject);

        common.pause(40);

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(1).getCell(0).getStringCellValue());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.fieldClear(textCharInput, "Clear the existing value of TExt Char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

//		platformObjectEntity.setTextNumValue(sheet.getRow(2).getCell(2).getStringCellValue());
//		common.log("Enter Text Numeric Value: " + platformObjectEntity.getTextNumValue());
//		common.fieldClear(textNumValueInput , "Clear the existing value of text Num Value");
//		common.type(textNumValueInput, platformObjectEntity.getTextNumValue());
//
//		platformObjectEntity.setTextDecimalValue(sheet.getRow(2).getCell(3).getStringCellValue()+".00");
//		common.log("Enter Text Decimal Value: " + platformObjectEntity.getTextDecimalValue());
//		common.fieldClear(textDecimalValueInput , "Clear the existing value of Text decimal value");
//		common.type(textDecimalValueInput, platformObjectEntity.getTextDecimalValue());

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on Save button");
        common.jsClick(uSaveBtn);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.pause(60);

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.findElementBy(headerTextChar, "Text Char header is found");
        common.log("Verify List Dropdown header is found");
        common.findElementBy(headerListDropDown, "List Dropdown header is found");

        common.pause(10);

//		common.log("Verify possible duplicates records should found.");
//		common.waitUntilElementToBeVisible(duplicateRecord);
//		softAssert.assertEquals(common.findElement(duplicateRecord).getText(), sheet.getRow(1).getCell(0).getStringCellValue(),"Dupicate reocrd are not found");
//		String duplicateRecordValue = common.findElementBy(duplicateRecord, "Getting Duplicate Record").getText();
//		common.log("Duplicate record is :  " + duplicateRecordValue);

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertTrue(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

    }

    public void viewProcessLogAfterEditingData(SoftAssert softAssert) throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-512");
        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, platformObjectEntity.getRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitleNew)) {
            common.waitUntilElementToBeVisible(processLogTitleNew);
            String pLog = common.findElement(processLogTitleNew).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitleNew);

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            common.log("Verifying TEXT CHAR shown correct in forms Before");
            softAssert.assertEquals(common.findElement(textCharBefore).getText(), platformObjectEntity.getNewTextChar1(),
                    "Before Text Char in form ini edit" + common.findElement(textCharBefore).getText());

            common.log("Verifying TEXT CHAR shown correct in forms After");
            softAssert.assertEquals(common.findElement(textCharAfter).getText(), platformObjectEntity.getNewTextChar(),
                    "After Text Char in form ini edit " + common.findElement(textCharAfter).getText());

            common.log("Verifying List DropDown shown correct in forms Before");
            softAssert.assertEquals(common.findElement(listDropDownValueBefore).getText().split("--")[0].trim(), sheet.getRow(1).getCell(1).getStringCellValue().split("--")[0].trim(),
                    "Before List DropDown in form ini edit " + common.findElement(listDropDownValueBefore).getText());

            common.log("Verifying List DropDown shown correct in forms After");
            softAssert.assertEquals(common.findElement(listDropDownValueAfter).getText().split("--")[0].trim(), sheet.getRow(2).getCell(1).getStringCellValue().split("--")[0].trim(),
                    "After List DropDown in form ini edit " + common.findElement(listDropDownValueAfter).getText());

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(3);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(15);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
            common.pause(10);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(10);

        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void verifyDetailsOnSummaryPageForDuplicateCheckAfterEdit(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on action button for first value");
        common.jsClick(summaryOption);
        common.log("Click on Summary option");
        //	common.pause(5);
        common.log("Click on Duplicate Check For platform object");
        common.waitUntilElementToBeVisible(flowDuplicateCheckforPlatformObject).click();

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        common.log("Verifying Text Char Value shown correct in Summary form");
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getNewTextChar(),
                "Assertion Failed for TEXT CHAR");

        common.log("Verifying Text Num value shown correct in Summary form");
        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

        common.log("Verifying Text Decimal Value shown correct in Summary form");
        softAssert.assertEquals(textDecimalValueInput.getAttribute("value"), platformObjectEntity.getTextDecimalValue(),
                "Assertion Failed for text Decimal Value");

        common.log("Verifying List Dropdown option shown correct in Summary form");
        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getNewListDropdownValue(),
                "Assertion Failed for List Dropdown");

        common.waitForElementToBeClickable(driver, closeBtn, 250);
        common.jsClick(closeBtn);
        common.pause(30);
    }

    public void ignore_Word_Initiator(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-790");

        goToPlatformObject();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Ignore word platform object");
        common.findElement(flowIgnoreWordforPlatformObject).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(1).getCell(0).getStringCellValue());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        platformObjectEntity.setTextNumValue(sheet.getRow(1).getCell(2).getStringCellValue());
        common.log("Enter Text Numeric Value: " + platformObjectEntity.getTextNumValue());
        common.type(textNumValueInput, platformObjectEntity.getTextNumValue());

        platformObjectEntity.setTextDecimalValue(sheet.getRow(1).getCell(3).getStringCellValue() + ".00");
        common.log("Enter Text Decimal Value: " + platformObjectEntity.getTextDecimalValue());
        common.type(textDecimalValueInput, platformObjectEntity.getTextDecimalValue());

        platformObjectEntity.setAutomationNumber(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + platformObjectEntity.getAutomationNumber());
        automationNumberDupliateCheckPO = platformObjectEntity.getAutomationNumber();
        common.type(automationNumberWF9, platformObjectEntity.getAutomationNumber());

        platformObjectEntity.setListDropdownValue(sheet.getRow(1).getCell(1).getStringCellValue());
        common.log("Select List Dropdown");
        common.jsClick(listDropdown);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.pause(10);
        common.findElementBy(headerTextChar, "Text Char header is found");
        common.log("Verify List Dropdown header is found");
        common.pause(10);
        common.findElementBy(headerListDropDown, "List Dropdown header is found");
        common.findElementBy(duplicateFirstPerc, "100% duplicate percentage found");

        common.pause(10);

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertTrue(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        String newTextcharValue = common.generateRandomNumber(7);
        platformObjectEntity.setNewTextChar(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar());

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);
        common.pause(30);

        common.waitUntilElementToBeVisible(continueButton);
        common.log("Verify that Continue button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.pause(10);
        common.findElementBy(headerTextChar, "Text Char header is found");
        common.log("Verify List Dropdown header is found");
        common.pause(10);
        common.findElementBy(headerListDropDown, "List Dropdown header is found");
        common.findElementBy(duplicateWarningPerc, "50% duplicate percentage found");

        common.log("Click on Continue button");
        common.jsClick(continueButton);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.log("Data tab verified");

    }

    public void ignore_Word_Reviewer(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-TC-790");
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action icon for first value");
        common.pause(8);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(textCharInput);

        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.pause(10);
        common.findElementBy(headerTextChar, "header text char is found");

        common.log("Verify List Dropdown header is found");
        common.pause(10);
        common.findElementBy(headerListDropDown, "header list dropdown is found");
        common.findElementBy(duplicateFirstPerc, "100% duplicate percentage found");

        common.findElementBy(ignoreButton, "Click on ignore button").click();

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertTrue(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        common.waitUntilElementToBeVisible(textCharInput);
        String newTextcharValue = common.generateRandomNumber(6);
        platformObjectEntity.setNewTextChar1(newTextcharValue);
        common.log("Enter TEXT CHAR: " + newTextcharValue);
        common.fieldClear(textCharInput, "Clear the existing value from text char");
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getNewTextChar1());

        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(30);

        common.waitUntilElementToBeVisible(continueButton);
        common.log("Verify that Continue button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Text Char header is found");
        common.pause(10);
        common.findElementBy(headerTextChar, "Text Char header is found");
        common.log("Verify List Dropdown header is found");
        common.pause(10);
        common.findElementBy(headerListDropDown, "List Dropdown header is found");
        common.findElementBy(duplicateWarningPerc, "50% duplicate percentage found");

        common.log("Click on Continue button");
        common.jsClick(continueButton);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.log("Data tab verified");

    }
}
