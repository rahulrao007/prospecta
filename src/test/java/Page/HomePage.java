package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.InProgressHomePage;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.AssertJUnit;
import org.testng.asserts.SoftAssert;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.HomePageEntity;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class HomePage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    InProgressHomePage inProgressHomePage;
    TransformationRules transformationRules;
    HomePageEntity homePageEntity;

    public HomePage(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        inProgressHomePage = new InProgressHomePage();
        homePageEntity = new HomePageEntity();
    }

    /**
     * To verify that in INBOX folder, record Id , other data & functionality should be working fine
     */
    public void verifyThatInINBOXFolderRecordIdOtherDataAndFunctionalityShouldBeWorkingFine() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Verify Inbox menu");
        common.findElementBy(inProgressMenu, "Verify In Progress menu");

        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.jsClick(inboxMenu);
        common.waitUntilElementToBeVisible(firstRecordInbox);
        common.log("1st Record number with details in Inbox menu: ");
        for (int i = 2; i <= 3; i++) {
            WebElement verifyRecords = driver.findElement(By.xpath("//tbody/tr[1]/td[" + i + "]"));
            if (common.isElementDisplayed(verifyRecords)) {
                String recordNumber = common.findElement(verifyRecords).getText();
                common.log(recordNumber);
            } else {
                break;
            }
        }

        String strFirstRecord = common.findElement(firstRecord).getText();
        common.log("Search record in Search bar: " + strFirstRecord);
        common.findElement(searchBoxInboxMenu).sendKeys(strFirstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(firstRecordInbox);
        common.findElementBy(firstRecordInbox, "verified record after search: " + strFirstRecord);

        String strDate = driver.findElement(By.xpath("//tbody/tr[1]/td[6] | //th[normalize-space()='Sent on']//..//..//..//tr[1]//td[6]")).getText();
        String date = strDate.substring(00, 10);
        common.log("Sent on date in record: " + date);

        common.jsClick(firstActionIconForInbox);
        common.log("Click on action icon for first record");
        common.pause(5);
        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.jsClick(viewProcessLogOption);
        common.log("Click on View process log option");
        common.startTime();
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogTitle);
        common.endTime("Process log");
        if (!common.isElementDisplayed(viewEmailLogs)) {
            common.jsClick(processLogTitle);
        }

        String strProcessDate = driver.findElement(By.xpath("(//div[2]/div[1]/lib-text-line[1]/p[1])[1]")).getText();
        common.log("Date of process log: " + strProcessDate);
        common.assertTwoValuesAreEqual(date, strProcessDate);
        common.log("Verified both dates are same");

    }

    /**
     * To Verify that different options will be present under action button
     */
    public void verify_That_Different_Options_Will_Be_Present_Under_Action_Button() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        WebElement firstRecord = driver.findElement(By.xpath("//tbody/tr[1]/td[2]//p"));
        String recordNumber = common.findElement(firstRecord).getText();
        common.log("1st Record number in Inbox menu: " + recordNumber);

        common.findElementBy(firstActionIconForInbox, "Click on action icon for first record").click();

        common.findElementBy(approveBtn, "Approve option available");
        common.findElementBy(viewProcessLogOption, "Process Log option available");
        common.findElementBy(claim, "Claim option available");

    }

    /**
     * Verify column details displayed in task folders
     */
    public void verify_Column_Details_Displayed_In_Task_Folders() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.waitUntilElementToBeVisible(systemErrorsTab);

        common.findElementBy(systemErrorsTab, "Click on System Errors menu").click();
        common.jsClick(systemErrorsTab);

        common.waitUntilElementToBeVisible(systemErrorHeading);

        if (common.isElementDisplayed(actionIconForFirstValueReviewer)) {
            common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
            for (int i = 1; i <= 5; i++) {
                WebElement firstRow = driver.findElement(By.xpath("//tbody/tr[" + i + "]"));
                common.waitUntilElementToBeVisible(firstRow);
                String recordWithReason = common.findElement(firstRow).getText();
                common.log(i + " Record with reason: " + recordWithReason);
            }
        }

        common.waitUntilElementToBeVisible(systemErrorsFirstRecordReason);
        common.log("Click on first record Error Reasons");
        common.jsClick(systemErrorsFirstRecordReason);

        common.waitUntilElementToBeVisible(failedRecordsHeader);
        common.log("Verified header as Failed records");

        for (int failureRows = 1; failureRows <= 3; failureRows++) {
            WebElement failureRow = driver.findElement(By.xpath("//div[@class='f-col sidesheetcontent-listing']//table//tr//td[" + failureRows + "]"));
            common.waitUntilElementToBeVisible(failureRow);
            String recordWithFailureReason = common.findElement(failureRow).getText();
            common.log(failureRows + " Record with reason: " + recordWithFailureReason);
        }

        if (common.isElementDisplayed(viewMoreFailedRecords)) {
            common.waitUntilElementToBeVisible(viewMoreFailedRecords);
            common.findElementBy(viewMoreFailedRecords, "Click on View More in Technical log").click();
        }
    }

    /**
     * Verify failed records column for cross dataset, integration, daxe, process log tasks
     */
    public void verify_Failed_Records_Column_For_Cross_Dataset_Integration_Daxe_Process_Log_Tasks() {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.waitUntilElementToBeVisible(systemErrorsTab);

        common.findElementBy(systemErrorsTab, "Click on System Errors menu").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);

        common.waitUntilElementToBeVisible(firstRecordFromList);
        String integrationRecordWithReason = common.findElement(firstRecordFromList).getText();
        common.log("Integration first record with reason: " + integrationRecordWithReason);

        common.log("Search record for 'DAXE'");
        common.findElement(searchBoxInboxMenu).click();
        common.type(searchBoxInboxMenu, "daxe");
        common.pause(10);

        if (common.isElementDisplayed(firstRecordFromList)) {
            String daxeRecordWithReason = common.findElement(firstRecordFromList).getText();
            common.log("DAXE first record with reason: " + daxeRecordWithReason);
            common.pause(5);
        }
        common.findElementBy(systemErrorsTab, "Click on System Errors menu").click();
        common.findElementBy(searchBoxInboxMenu, "Clear searched value").click();

        common.log("Search record for 'Cross dataset'");
        common.findElement(searchBoxInboxMenu).clear();
        common.type(searchBoxInboxMenu, "Cross dataset");
        common.pause(10);

        if (common.isElementDisplayed(firstRecordFromList)) {
            String crossDatasetRecordWithReason = common.findElement(firstRecordFromList).getText();
            common.log("Cross dataset first record with reason: " + crossDatasetRecordWithReason);
        }
    }

    /**
     * Verify that once the record is successful re-trigger for integration record should not reflecting in In-error folder
     */
    public void verify_That_Once_The_Record_Is_Successful_ReTrigger_For_Integration_Record_Should_Not_Reflecting_In_Error_Folder() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(systemErrorsTab);
        common.findElementBy(systemErrorsTab, "Click on System Errors menu").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(retriggerIcon);

        common.findElementBy(retriggerIcon, "Click on re-Trigger icon for integration record").click();
        common.pause(10);

        if (common.isElementDisplayed(successRetrigger)) {
            String successMessage = common.findElement(successRetrigger).getText();
            common.log("Success message: " + successMessage);
        } else {
            common.log("Unable to re-trigger process");
        }
    }

    /**
     * Verify that all the filters type are working in In-error folder
     */
    public void verify_That_All_The_Filters_Type_Are_Working_In_Error_Folder() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(systemErrorsTab);
        common.findElementBy(systemErrorsTab, "Click on System Errors menu").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);

        common.findElementBy(flowFilter, "Click on Flow filter").click();
        String firstOption = common.findElement(firstOptionFilter).getText();
        common.log("First option in flow filter: " + firstOption);
        common.findElementBy(firstOptionFilter, "Select first option").click();
        common.pause(5);

        Actions action = new Actions(driver);
        action.sendKeys(Keys.ESCAPE).perform();

        if (common.isElementDisplayed(firstRecordFromList)) {
            String firstRecord = common.findElement(firstRecordFromList).getText();
            common.log("First record after apply flow filter: " + firstRecord);
        }
        common.findElementBy(taskFilter, "Click on Task type filter").click();
        String firstOption1 = common.findElement(firstOptionFilter).getText();
        common.log("First option in task type filter: " + firstOption1);

        common.findElementBy(firstOptionFilter, "Select first option").click();
        common.pause(5);

        action.sendKeys(Keys.ESCAPE).perform();

        if (common.isElementDisplayed(firstRecordFromList)) {
            String firstRecord = common.findElement(firstRecordFromList).getText();
            common.log("First record after apply task type filter: " + firstRecord);
        } else {
            common.log("Nothing to see here!");
        }
    }

    /**
     * To verify that in In progress folder, record Id, other data & functionality should be working fine
     */
    public void verifyThatInInProgressFolderRecordIdOtherDataAndFunctionalityShouldBeWorkingFine() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inProgressMenu);
        common.findElementBy(inProgressMenu, "Click on In Progress menu").click();
        common.pause(5);
        common.findElement(myReqTab).click();
        common.pause(5);
        common.jsClick(inProgressMenu);
        common.pause(10);
        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        for (int i = 1; i <= 2; i++) {
            WebElement recordsInProgress = driver.findElement(By.xpath("//tbody/tr[" + i + "]"));
            if (common.isElementDisplayed(recordsInProgress)) {
                String firstRecord = common.findElement(recordsInProgress).getText();
                common.log(i + " record of In progress table: " + firstRecord);
            } else {
                common.log("Nothing to see here!");
            }
        }
        common.findElementBy(firstActionIconForInbox, "Click on action menu for first record").click();
        common.pause(5);
        common.findElementBy(viewProcessLogOption, "View process log option is available");
    }

    /**
     * To verify that in Completed folder, record Id, other data & functionality should be working fine.
     */
    public void verifyThatInCompletedFolderRecordIdOtherDataFunctionalityShouldBeWorkingFine() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.waitUntilElementToBeVisible(inProgressMenu);

        common.findElementBy(completedMenu, "Click on Completed menu").click();
        common.pause(10);
        if (common.isElementDisplayed(firstRecordFromList)) {
            String firstRecord = common.findElement(firstRecordFromList).getText();
            common.log(" record of Completed table: " + firstRecord);
        } else {
            common.log("Nothing to see here!");
        }
        if (common.isElementDisplayed(firstRecordFromList)) {
            String firstRecord = common.findElement(firstRecordFromList).getText();
            common.log("!st record of Completed table: " + firstRecord);

            common.jsClick(firstActionIconForInbox);
            common.log("Click on action menu for first record");

            common.findElementBy(viewProcessLogOption, "View process log option is available");
        } else {
            common.log("Nothing to see here!");
        }
    }

    public String getRecordNumberFromInbox() {
        common.refreshPage();

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.jsClick(homeTab);

        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(inboxMenu);
        common.jsClick(inboxMenu);
        common.waitForLoad(driver);
        common.jsClick(inboxMenu);

        common.waitUntilElementToBeVisible(firstRecordInInbox);
        String recordNumber = firstRecordInInbox.getText().trim();
        common.log("Fetched Record Number: " + recordNumber);
        return recordNumber;
    }

    public void searchRecordInInbox(String recordNumber) {
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search Record Number: " + recordNumber);
        common.type(searchBoxInboxMenu, recordNumber);
        common.pause(30);

    }

    public String clickOnDue() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        common.waitUntilElementToBeVisible(inProgressMenu);
        common.waitUntilElementToBeClickable(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.log("Click on In Progress tab");
        common.jsClick(inProgressMenu);

        common.log("Click on Due");
        common.waitUntilElementToBeVisible(dueButton);
        common.jsClick(dueButton);
        common.pause(5);
        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.waitUntilElementToBeVisible(firstActionIconForInbox);
            for (int i = 1; i <= 2; i++) {
                WebElement firstRow = driver.findElement(By.xpath("//tbody/tr[" + i + "]"));
                common.waitUntilElementToBeVisible(firstRow);
                String recordWithReason = common.findElement(firstRow).getText();
                common.log(i + " Record with reason: " + recordWithReason);
            }
        }
        String strRecord = driver.findElement(By.xpath("//tbody/tr[1]/td[2]//p")).getText();

        return strRecord;
    }

    String requestorName = "automate initiator";

    public void selectRequestedBy() {
        common.log("Select Requested By: " + requestorName);
        common.waitUntilElementToBeVisible(requestedByButton);
        common.log("Click on Request By dropdown");
        common.jsClick(requestedByButton);
        common.pause(10);
        common.waitUntilElementToBeVisible(searchRequestedBy);
        common.type(searchRequestedBy, "automate initiator");
        common.pause(5);
        searchRequestedBy.sendKeys(Keys.BACK_SPACE);
        common.pause(20);

        common.waitUntilElementToBeVisible(autoInitiatorChkbox);
        common.jsClick(autoInitiatorChkbox);
        common.pause(10);

        common.log("Select option: " + requestorName);
        common.pause(5);
        common.jsClick(requestedByButton);
        common.pause(10);
        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.waitUntilElementToBeVisible(firstActionIconForInbox);
            WebElement firstRow = driver.findElement(By.xpath("//tbody/tr[1]"));
            common.waitUntilElementToBeVisible(firstRow);
            String recordWithReason = common.findElement(firstRow).getText();
            common.log("1st Record with reason: " + recordWithReason);
        } else {
            common.log("Nothing to see here");
        }
    }

    public void verifyConfigureView() {
        common.log("Click on Configure view");
        common.waitUntilElementToBeVisible(configureViewButton);
        common.jsClick(configureViewButton);
        common.pause(5);
        common.log("Select Step from columns");
        common.waitUntilElementToBeVisible(configureViewStepChkbox).click();
        common.log("Click save button");
        common.jsClick(uSaveBtn);
        common.pause(15);
        assertTrue(common.isElementDisplayed(stepColumnHeader), "Step column is not displayed");
        if (common.isElementDisplayed(stepColumnHeader)) {
            common.waitUntilElementToBeVisible(configureViewButton);
            common.jsClick(configureViewButton);
            common.pause(5);
            common.log("Deselect Step from columns");
            common.waitUntilElementToBeVisible(configureViewStepChkbox).click();
            common.log("Click save button");
            common.jsClick(uSaveBtn);
            common.pause(15);
        }
    }

    public void clickOnDueInProgress() {
        common.log("****Verifying Due****");

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(35);
        common.log("Click on In-Progress");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();

        common.log("Click on Due");
        common.waitForElementToBeClickable(driver, dueButton, 250);
        common.jsClick(dueButton);
        common.pause(25);
        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.waitForElementToBeClickable(driver, firstActionIconForInbox, 250);
            for (int i = 1; i <= 2; i++) {
                WebElement firstRow = driver.findElement(By.xpath("//tbody/tr[" + i + "]"));
                common.waitUntilElementToBeVisible(firstRow);
                String recordWithReason = common.findElement(firstRow).getText();
                common.log(i + " Record with reason: " + recordWithReason);
            }
        }

        common.log("****Verified Due****");
    }

    public void clickOnDueInProgress1() {

        common.waitUntilElementToBeVisible(homeTab);
        common.jsClick(homeTab);
        common.pause(20);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");

        common.startTime();
        common.pause(15);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search Record Number: " + inProgressHomePage.getGetRecordNumber());
        common.type(searchBoxInboxMenu, inProgressHomePage.getGetRecordNumber());

        common.pause(30);
        common.endTime("inbox records");
        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);
        common.pause(5);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(5);

        common.waitUntilElementToBeVisible(generalItemCatGroupInput);
        common.jsClick(generalItemCatGroupInput);
        common.pause(5);
        common.log("Enter value in General Item Category Group: 0004 -- Make to order/Assem.");
        common.type(generalItemCatGroupInput, "0004");
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(generalItemCatGroupInput).sendKeys(Keys.DOWN);
        common.findElement(generalItemCatGroupInput).sendKeys(Keys.ENTER);
        common.pause(10);

//        common.waitUntilElementToBeVisible(enabledMaterialConfigured);
//        common.findElementBy(enabledMaterialConfigured, "Verify enabled material is configurable checkbox");

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Click on Approve");
        common.pause(25);

        if (common.isElementDisplayed(duplicateRecordHeader)) {

            common.log("Duplicate records");
            common.findElementBy(continueDuplicateRecord, "CLick on Continue").click();
        } else {

            common.log("No duplicate records");
        }

//		common.waitUntilElementToBeVisible(successMessageToast);
//		String successStr = common.findElement(successMessageToast).getText();
//		common.log("Message display:  " + successStr);
        common.waitUntilElementToBeVisible(inboxMenu);
        inboxMenu.click();

        common.log("****Verifying Due****");

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(35);
        common.log("Click on In-Progress");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();

        common.log("Click on Due");
        common.waitForElementToBeClickable(driver, dueButton, 250);
        common.jsClick(dueButton);
        common.pause(25);
        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.waitForElementToBeClickable(driver, firstActionIconForInbox, 250);
            for (int i = 1; i <= 2; i++) {
                WebElement firstRow = driver.findElement(By.xpath("//tbody/tr[" + i + "]"));
                common.waitUntilElementToBeVisible(firstRow);
                String recordWithReason = common.findElement(firstRow).getText();
                common.log(i + " Record with reason: " + recordWithReason);
            }
        }

        common.log("****Verified Due****");
    }

    public void clickOnSentOn(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(35);
        common.log("Click on In-Progress");
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();

        common.log("****Verifying dates in Page****");
        common.log("Click on Configure view");
        common.waitForElementToBeClickable(driver, configureViewButton, 250);
        common.jsClick(configureViewButton);
        common.pause(5);

        if (configureViewSentOnChkbox.isEnabled()) {
            common.log("Sent On checkbox enabled");
        } else {
            common.log("Enable Sent On from columns");
            common.waitForElementToBeClickable(driver, configureViewSentOnChkbox, 250);
            common.jsClick(configureViewSentOnChkbox);
        }

        common.log("Click save button");
        common.jsClick(uSaveBtn);
        common.pause(15);

        common.log("Click on Sent On");
        common.waitForElementToBeClickable(driver, sentOnInProgress, 250);
        common.jsClick(sentOnInProgress);

        common.pause(8);
        LocalDate currentDate = LocalDate.now();
        LocalDate previousDate = currentDate.minusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd");
        String formattedPreviousDate = previousDate.format(formatter).replace("0", "");

        WebElement selectStartDate = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedPreviousDate + "']"));

        common.waitForElementToBeClickable(driver, selectStartDate, 250);
        common.jsClick(selectStartDate);
        common.log("Start Date is: " + formattedPreviousDate);

        common.pause(5);
        common.waitForElementToBeClickable(driver, endDate, 250);
        common.jsClick(endDate);

        String timeStamp = new SimpleDateFormat("dd").format(Calendar.getInstance().getTime()).replace("0", "");
        common.pause(5);
        WebElement selectEndDate = driver.findElement(By
                .xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + timeStamp + "']"));
        common.waitForElementToBeClickable(driver, selectEndDate, 250);
        common.log("End Date is: " + timeStamp);
        common.jsClick(selectEndDate);
        common.pause(10);

        common.jsClick(sentOnInProgress);
        common.pause(15);

        LocalDate previousDateIs = currentDate.minusDays(1);
        DateTimeFormatter formatterIs = DateTimeFormatter.ofPattern("dd");
        String formattedPreviousDateIs = previousDateIs.format(formatterIs).replace("0", "");

//		homePageEntity.setSentOnEndDateValue(common.getText(selectedSentOnDate).split("to")[1].trim());
//		homePageEntity.setSentOnEndDateValue(formattedPreviousDateIs.trim());
//		common.log("Start Date: " + homePageEntity.getSentOnEndDateValue());
//		common.pause(5);

        common.log("****Verified dates in Page****");

        List<WebElement> colList = driver.findElements(By.xpath("//div[@class='task-inbox']//tbody//tr//td[4]"));
        for (int i = 0; i < colList.size(); i++) {
            common.pause(2);
            //if(colList.get(i).getText().trim().contains(formattedPreviousDateIs.trim())){}
            softAssert.assertEquals(colList.get(i).getText().contains(formattedPreviousDateIs), formattedPreviousDateIs.trim());
        }

    }

    public void clickOnSentOn1(SoftAssert softAssert, String recordNumber) {
        common.refreshPage();

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(35);
        common.log("Click on In-Progress");
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();
        common.jsClick(inProgressMenu);

        common.log("****Verifying dates in Page****");
        common.log("Click on Configure view");
        common.waitForElementToBeClickable(driver, configureViewButton, 250);
        common.jsClick(configureViewButton);
        common.pause(5);

        if (configureViewSentOnChkbox.isEnabled()) {
            common.log("Sent On checkbox enabled");
        } else {
            common.log("Enable Sent On from columns");
            common.waitForElementToBeClickable(driver, configureViewSentOnChkbox, 250);
            common.jsClick(configureViewSentOnChkbox);
        }

        common.log("Click save button");
        common.jsClick(uSaveBtn);
        common.pause(15);

        common.log("Click on Sent On");
        common.waitForElementToBeClickable(driver, sentOnInProgress, 250);
        common.jsClick(sentOnInProgress);

        common.pause(8);
        LocalDate currentDate = LocalDate.now();
        LocalDate previousDate = currentDate.minusDays(2);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd");
        String formattedPreviousDate = previousDate.format(formatter).replace("0", "");

        WebElement selectStartDate = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedPreviousDate + "']"));

        common.waitForElementToBeClickable(driver, selectStartDate, 250);
        common.jsClick(selectStartDate);
        common.log("Start Date is: " + formattedPreviousDate);

        common.pause(5);
        common.waitForElementToBeClickable(driver, endDate, 250);
        common.jsClick(endDate);

        String timeStamp = new SimpleDateFormat("dd").format(Calendar.getInstance().getTime()).replace("0", "");
        common.pause(5);
        WebElement selectEndDate = driver.findElement(By
                .xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + timeStamp + "']"));
        common.waitForElementToBeClickable(driver, selectEndDate, 250);
        common.log("End Date is: " + timeStamp);
        common.jsClick(selectEndDate);
        common.pause(10);

        common.jsClick(sentOnInProgress);
        common.pause(15);

        LocalDate previousDateIs = currentDate.minusDays(1);
        DateTimeFormatter formatterIs = DateTimeFormatter.ofPattern("dd");
        String formattedPreviousDateIs = previousDateIs.format(formatterIs).replace("0", "");

//		homePageEntity.setSentOnEndDateValue(common.getText(selectedSentOnDate).split("to")[1].trim());
//		homePageEntity.setSentOnEndDateValue(formattedPreviousDateIs.trim());
//		common.log("Start Date: " + homePageEntity.getSentOnEndDateValue());
//		common.pause(5);

        common.log("****Verified dates in Page****");

        List<WebElement> colList = driver.findElements(By.xpath("//div[@class='task-inbox']//tbody//tr//td[4]"));
        for (int i = 0; i < colList.size(); i++) {
            common.pause(2);
            //if(colList.get(i).getText().trim().contains(formattedPreviousDateIs.trim())){}
            softAssert.assertEquals(colList.get(i).getText().contains(formattedPreviousDateIs), formattedPreviousDateIs.trim());
        }

        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.jsClick(inboxMenu);
        common.pause(10);
        common.jsClick(inboxMenu);
    }

    public void verifyConfigureViewInProgress() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(35);
        common.log("Click on In-Progress");
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();

        common.log("****Verifying Configure View in Page****");
        common.pause(15);
        common.log("Click on Configure view");
        common.waitForElementToBeClickable(driver, configureViewButton, 250);
        common.jsClick(configureViewButton);
        common.pause(25);

        WebElement ele1 = driver.findElement(By.xpath("//div[@id='STP_DESC']//mat-checkbox"));
        WebElement ele2 = driver.findElement(By.xpath("//div[@id='REQ_BY']//mat-checkbox"));

        if (ele1.getAttribute("class").contains("mat-checkbox-checked")) {
            common.log("Step from columns checkbox enabled");
        } else {
            common.log("Enable Step from columns");
            common.waitUntilElementToBeVisible(configureViewStepChkbox).click();
        }

        if (ele2.getAttribute("class").contains("mat-checkbox-checked")) {
            common.log("Sent by checkbox enabled");
        } else {
            common.log("Enable Sent by from columns");
            common.waitUntilElementToBeVisible(configureViewSentByChkbox).click();
        }

        common.log("Click on Visible Only");
        common.jsClick(visibleOnly);

        if (checkBoxChecked.getAttribute("class").contains("unchecked")) {
            common.log("All coloum is enabled.");
        } else {
            common.log("All coloum is not enabled.");
        }

        common.pause(15);
        common.log("Click save button");
        common.jsClick(uSaveBtn);
        common.pause(25);

        assertTrue(common.isElementDisplayed(stepColumnHeader), "Step column is not displayed in Header in List Page");
        assertTrue(common.isElementDisplayed(sentByHeader), "Sent By is not displayed in Header in List Page");

        if (common.isElementDisplayed(stepColumnHeader)) {
            common.waitUntilElementToBeVisible(configureViewButton);
            common.jsClick(configureViewButton);
            common.waitUntilElementToBeVisible(configureViewSentOnChkbox).click();

            common.pause(5);
            common.log("Deselect Step from columns");
            common.waitUntilElementToBeVisible(configureViewStepChkbox).click();
            common.log("Click save button");
            common.jsClick(uSaveBtn);
            common.pause(15);
        }
        common.log("****Verified Configure View in Page****");
    }

    public String getRecordNumberFromInProgress() {
        common.pause(35);
        common.log("Click on In-Progress");
        common.waitForElementToBeClickable(driver, inProgressMenu, 250);
        common.jsClick(inProgressMenu);
        common.jsClick(inProgressMenu);

        common.waitUntilElementToBeVisible(firstRecordInInbox);
        String recordNumber = common.waitUntilElementToBeVisible(firstRecordInInbox).getText().trim();
        common.log("Fetched Record Number: " + recordNumber);
        return recordNumber;
    }

    public void searchRecordInInboxInProgress() {
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search Record Number: " + inProgressHomePage.getGetRecordNumber());
        common.type(searchBoxInboxMenu, inProgressHomePage.getGetRecordNumber());
        common.jsClick(sentOnInProgress);
        common.pause(5);
    }

    public void createRecordTransformation() throws InterruptedException, IOException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
        }
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }
        common.waitForElementToBeClickable(driver, newRecordBtn, 250);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.pause(10);
        common.waitForElementToBeClickable(driver, buttonTransformationRule, 250);
        common.scrollToElement(buttonTransformationRule);
        common.findElementBy(buttonTransformationRule, "Click on Transformation Rules Button").click();

        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Material Type");
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        common.pause(15);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.ENTER);
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterVolumeUnitTranformationRules, 250);
        ArrayList<String> getVolumeUnitInForms = Common.getColumnDataComponentTestData("Material_master",
                "Volume Unit");
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnitInForms.get(0));
        common.pause(15);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        common.log(
                "Selected Volume Unit: " + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, automationNumber, 250);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        inProgressHomePage.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, enterUnitOfWeightTranformationRules, 250);
        ArrayList<String> getUnitWeight = Common.getColumnDataComponentTestData("Material_master", "Unit of weight");
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(getUnitWeight.get(0));
        common.pause(15);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.ENTER);
        common.log("Select Unit of  Weight: "
                + common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, submitBtn, 250);
        common.log("Click on submit button");
        common.jsClick(submitBtn);

        common.pause(35);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }
//		common.waitForElementToBeClickable(driver, diw, 250);
//		common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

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
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Search new record using automation number: " + getValueOfAutomationNumber);
        common.type(searchButton, inProgressHomePage.getAutomationNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.log("****Record created by Inititator****");
        common.pause(10);
        common.waitUntilElementToBeVisible(firstRecord);

        String getUserRecord = getRecordNumber.getText();
        inProgressHomePage.setGetRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);
        common.pause(10);

    }

    public void viewProcessLogInProgress(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);
        common.refreshPage();

        common.pause(35);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox tab").click();
        common.pause(10);
        common.log("Click on In-Progress");
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();

        common.log("****Verifying View Process Log in Page****");
        common.pause(15);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search Record Number: " + inProgressHomePage.getGetRecordNumber());
        common.type(searchBoxInboxMenu, inProgressHomePage.getGetRecordNumber());

        common.pause(30);
        common.log("Click on first value action icon");
////		common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
//		actionIconForInboxFirstValue.click();
        common.jsClick(actionIconForInboxFirstValue);
//		common.jsClick(actionIconForInboxFirstValue);
//		common.jsClick(actionIconForInboxFirstValue);

//		Actions actions = new Actions(driver);
//		actions.moveToElement(actionIconForFirstValue).click().perform();
//		//common.jsClick(actionIconForFirstValue);
        common.pause(5);
        common.waitUntilElementToBeVisible(viewPLog);
        common.log("Select view process log option");
        common.jsClick(viewPLog);
        common.pause(10);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.isElementDisplayed(completedViewProcessLog)) {
                common.findElement(processLogTitle).click();
            }

            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            if (common.isElementDisplayed(viewPotentialOwner)) {
                common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
                common.pause(10);
                List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
                common.log("List of potential owner displaying : >>");
                for (WebElement e : ele) {
                    common.log(e.getText());
                }
            }
            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(15);

            if (common.isElementDisplayed(headerData)) {
                common.waitUntilElementToBeVisible(headerData);
                Boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data :  >>" + header);
                common.pause(2);
            }
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(2);

            common.log("Click on view email logs");
            common.jsClick(viewEmailLogs);
            common.jsClick(viewEmailLogs);
            if (common.isElementDisplayed(viewDetailsHeader)) {
                common.waitUntilElementToBeVisible(viewDetailsHeader);

                List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
                common.log("Columns in email logs page : >>");
                for (WebElement e : eleColumns) {
                    common.log(e.getText());
                }
            }
            common.pause(2);
            common.log("Close View email logs page ");
            common.jsClick(crossIconViewEmailLogs);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(2);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            common.pause(2);
        }
        common.pause(15);
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }
        common.pause(25);
        common.log("****Verified View Process Log in Page****");
    }

    public void totalRecordCount() throws InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(35);
        common.log("Click on In-Progress");
        common.waitForElementToBeClickable(driver, inProgressMenu, 250).click();

        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(45);

        common.log("****Verifying Total Record in Page****");

        common.pause(10);
        common.scrollToElement(pageCount);

        common.pause(15);
        String getTotalCount = pageCount.getText().trim();
        String[] words = getTotalCount.split("\\s+");
        String lastWord = words[words.length - 1];
        common.log("Total Page count out of : " + lastWord);

        int totalPageCount = Integer.parseInt(lastWord);

        common.waitForElementToBeClickable(driver, paginationLastPage, 60);
        common.jsClick(paginationLastPage);

        common.pause(25);
        String getTotalCountLastPage = pageCount.getText().trim();
        String wordsLast = getTotalCountLastPage.substring(0, getTotalCountLastPage.indexOf(" "));
        common.log("Total Page count at last: " + wordsLast);

        int totalPageCountLastPage = Integer.parseInt(wordsLast);

        common.pause(25);
        List<WebElement> list = driver.findElements(By.xpath("//table[@role='table']//tbody//tr//td[2]//p"));
        common.pause(25);
        int count = list.size();
        common.log("Total record in Last Page in List :" + count);

        if (totalPageCountLastPage - 1 + count == totalPageCount) {
            common.log("Total number of record in List page and total number in Paginition did match");
            assertTrue("This will succeed as total record did match.", true);
        } else {
            common.log("Total number of record did not match");
            assertFalse("This will fail as record did not match!", true);
        }
        common.log("****Verified Total Record in Page****");
    }

    public void verifySentOnFilter(SoftAssert softAssert) {
        common.pause(10);
        List<WebElement> sentOnDates = driver.findElements(By.xpath("//td[contains(@class,'RCVD_ON')]"));
        for (int i = 0; i < sentOnDates.size(); i++) {
            softAssert.assertTrue(
                    sentOnDates.get(i).getText().trim().equals(homePageEntity.getSentOnStartDateValue())
                            || sentOnDates.get(i).getText().trim().equals(homePageEntity.getSentOnEndDateValue()),
                    "Sent on date incorrect for record " + i);
        }
    }

    public void clickOnStar() {
        common.waitUntilElementToBeVisible(firstStarIcon);
        if (firstStarIcon.getAttribute("class").contains("light")) {
            common.log("Click to Star the record");
            common.jsClick(firstStarIcon);
        } else {
            common.log("Click to un-star the record");
            common.waitUntilElementToBeVisible(firstStarIcon);
            common.jsClick(firstStarIcon);
        }
        common.pause(5);
    }

    public String verify_Search_Due_SentOn_Functionality_Of_MyRequest_Folder() {
        SoftAssert softAssert = null;

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home tab");
        common.jsClick(homeTab);

        common.pause(20);
        common.log("My Requests tab");
        common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
        common.pause(5);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.jsClick(searchBoxInboxMenu);
        common.pause(30);

        String strInboxText = common.findElement(searchBoxInboxMenu).getAttribute("placeholder");
        common.log("<b>Verified default text on search bar: " + strInboxText + "</b>");
        common.pause(5);

        String firstRecord = common.findElement(firstRecordOfMyRequest).getText();
        common.log("First record of My requests tab: " + firstRecord);

        String strPage1 = common.findElement(paginationValue).getText();
        common.log("<b>Pagination value before search: " + strPage1 + "</b>");

        common.findElement(searchBoxInboxMenu).sendKeys("MT");
        common.log("Search the record starting with MT");
        common.pause(10);
        common.waitUntilElementToBeVisible(firstRecordOfMyRequest);

        String firstRecordMM = common.findElement(firstRecordOfMyRequest).getText();
        common.log("Searched record with MM of My requests tab: " + firstRecordMM);

        common.pause(20);

        String strPage2 = common.findElement(paginationValue).getText();
        common.log("<b>Pagination value after search: " + strPage2 + "</b>");
        common.pause(10);

        common.log("Clear the search field");
        common.jsClick(searchBoxInboxMenu);
        common.pause(5);
        common.findElement(searchBoxInboxMenu).sendKeys(Keys.CONTROL, "a");
        common.pause(5);
        common.findElement(searchBoxInboxMenu).sendKeys(Keys.META, "a");
        common.pause(5);
        common.findElement(searchBoxInboxMenu).sendKeys(Keys.DELETE);
        for (int i = 0; i <= 10; i++) {
            common.findElement(searchBoxInboxMenu).sendKeys(Keys.BACK_SPACE);
        }
        common.pause(30);

        common.log("****Verifying Due****");

        common.log("Click on Due");
        common.waitForElementToBeClickable(driver, dueButton, 250);
        common.jsClick(dueButton);
        common.pause(30);
        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.waitForElementToBeClickable(driver, firstActionIconForInbox, 250);
            for (int i = 1; i < 2; i++) {
                WebElement firstRow = driver.findElement(By.xpath("//tbody/tr[" + i + "]"));
                common.waitUntilElementToBeVisible(firstRow);
                String recordWithReason = common.findElement(firstRow).getText();
                common.log(i + " Record with reason: " + recordWithReason);
            }
        } else {
            common.log("No data appear in Due tab");
        }
        common.log("****Verified Due****");
        common.pause(10);

        common.waitUntilElementToBeVisible(inProgressMenu);
        common.waitUntilElementToBeClickable(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.pause(5);
        common.jsClick(myReqTab);
        common.pause(10);
        common.waitUntilElementToBeVisible(firstRecordOfMyRequest);
        common.pause(10);

        common.log("****Verifying dates in Page****");
        common.log("Click on Configure view");
        common.waitForElementToBeClickable(driver, configureViewButton, 250);
        common.jsClick(configureViewButton);
        common.pause(5);

        if (configureViewSentOnChkbox.isEnabled()) {
            common.log("Sent On checkbox enabled");
        } else {
            common.log("Enable Sent On from columns");
            common.waitForElementToBeClickable(driver, configureViewSentOnChkbox, 250);
            common.jsClick(configureViewSentOnChkbox);
        }

        common.log("Click save button");
        common.jsClick(uSaveBtn);
        common.pause(20);

        common.log("Click on Sent On");
        common.waitForElementToBeClickable(driver, sentOnInProgress, 250);
        common.jsClick(sentOnInProgress);

        common.pause(8);
        LocalDate currentDate = LocalDate.now();
        LocalDate previousDate = currentDate.minusDays(3);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd");
        String formattedPreviousDate = previousDate.format(formatter).replace("0", "");

        WebElement selectStartDate = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedPreviousDate + "']"));

        common.waitForElementToBeClickable(driver, selectStartDate, 250);
        common.jsClick(selectStartDate);
        common.log("Start Date is: " + formattedPreviousDate);

        common.pause(5);
        common.waitForElementToBeClickable(driver, endDate, 250);
        common.jsClick(endDate);

        String timeStamp = new SimpleDateFormat("dd").format(Calendar.getInstance().getTime()).replace("0", "");
        common.pause(5);
        WebElement selectEndDate = driver.findElement(By
                .xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + timeStamp + "']"));
        common.waitForElementToBeClickable(driver, selectEndDate, 250);
        common.log("End Date is: " + timeStamp);
        common.jsClick(selectEndDate);
        common.pause(10);

        common.jsClick(sentOnInProgress);
        common.pause(25);

        LocalDate previousDateIs = currentDate.minusDays(1);
        DateTimeFormatter formatterIs = DateTimeFormatter.ofPattern("dd");
        String formattedPreviousDateIs = previousDateIs.format(formatterIs).replace("0", "");

//		homePageEntity.setSentOnEndDateValue(common.getText(selectedSentOnDate).split("to")[1].trim());
//		homePageEntity.setSentOnEndDateValue(formattedPreviousDateIs.trim());
//		common.log("Start Date: " + homePageEntity.getSentOnEndDateValue());
//		common.pause(5);

        common.log("****Verified dates in Page****");

        common.jsClick(inboxMenu);
        common.waitUntilElementToBeClickable(myReqTab);
        common.jsClick(myReqTab);
        common.waitUntilElementToBeVisible(firstRecordOfMyRequest);

        return firstRecordMM;
    }

    public void viewProcessLogMyRequestsTab(String recordNumber) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(15);
        common.jsClick(inProgressMenu);
        common.pause(10);
        common.log("Click on My Requests tab");
        common.waitForElementToBeClickable(driver, myReqTab, 250).click();

        common.log("***Verifying View Process Log in Page***");
        common.pause(15);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search Record Number: " + recordNumber);
        common.type(searchBoxInboxMenu, recordNumber);

        common.pause(30);
        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.log("Click on first value action icon");
//		Actions actions = new Actions(driver);
//		actions.moveToElement(actionIconForFirstValue).click().perform();
        common.jsClick(firstIconMyRequestTab);
        common.pause(5);
        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.isElementDisplayed(completedViewProcessLog)) {
                common.findElement(processLogTitle).click();
            }

            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            Assert softAssert = null;
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            if (common.isElementDisplayed(viewPotentialOwner)) {
                common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
                common.pause(10);
                List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
                common.log("List of potential owner displaying : >>");
                for (WebElement e : ele) {
                    common.log(e.getText());
                }
            }
            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(15);

            if (common.isElementDisplayed(headerData)) {
                common.waitUntilElementToBeVisible(headerData);
                Boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data :  >>" + header);
                common.pause(2);
            }
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(2);

            if (common.isElementDisplayed(viewEmailLogs)) {
                common.log("Click on view email logs");
                common.jsClick(viewEmailLogs);
                common.jsClick(viewEmailLogs);
                common.pause(20);
                if (common.isElementDisplayed(viewDetailsHeader)) {
                    common.waitUntilElementToBeVisible(viewDetailsHeader);

                    List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
                    common.log("Columns in email logs page : >>");
                    for (WebElement e : eleColumns) {
                        common.log(e.getText());
                    }
                }
                common.pause(2);
                common.log("Close View email logs page ");
                common.jsClick(crossIconViewEmailLogs);
            }
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(2);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            common.pause(2);
        }
        common.pause(15);
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }
        common.pause(25);
        common.log("***Verified View Process Log in Page***");
    }

    public void delegateMyRequestsTab(String recordNumber) {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(15);
        common.log("Click on My Requests tab");
        common.waitForElementToBeClickable(driver, myReqTab, 250).click();

        common.log("***Verifying Delegate page in My requests tab***");
        common.pause(15);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search Record Number: " + recordNumber);
        common.type(searchBoxInboxMenu, recordNumber);

        common.pause(30);
        common.waitForElementToBeClickable(driver, actionIconForFirstValue, 30);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(delegateOption);
        common.jsClick(delegateOption);
        common.log("Select Delegate option");
        common.pause(10);

        common.waitUntilElementToBeVisible(selectUserDropdown);
        common.log("Select user from dropdown");
        common.jsClick(selectUserDropdown);
        common.waitUntilElementToBeVisible(firstOptionSelectUserDropdown);
        common.jsClick(firstOptionSelectUserDropdown);
        common.pause(5);

        common.log("Enter comment in Comment box");
        common.jsClick(commentBox);
        common.findElement(commentBox).sendKeys("test test test test");
        common.pause(5);

        common.findElement(confirmButtonDelegatePopup);
        common.log("<b>Verified confirm button in Delegate popup</b>");

        common.jsClick(cancelButtonDelegatePopup);
        common.log("Click on cancel in popup");

        common.log("***Verified Delegate functionality in My requests tab***");
    }

    public void cancel_Request_From_My_Requests_Tab(String recordNumber) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(myReqTab);
        common.log("Click on My Requests menu");
        common.findElement(myReqTab).click();
        common.jsClick(myReqTab);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Enter Record number in search Box");
        common.type(searchByRecordNumber, recordNumber);
        common.pause(15);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);

        common.log("Click on action menu for first row");
        common.jsClick(firstIconMyRequestTab);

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
        common.findElement(confirmCancelPopup);
        common.log("<b>Verified Confirm Button on Cancel popup</b>");

        common.jsClick(cancelButtonDelegatePopup);
        common.log("Click on Cancel button");

        common.log("***Verified Cancel request on My request page***");

    }
}
