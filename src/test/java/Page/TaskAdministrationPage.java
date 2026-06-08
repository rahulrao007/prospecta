package Page;

import static org.junit.Assert.assertFalse;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import ServiceHelper.ObjectService;
import Test.TaskAdministrationTestCases;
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
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class TaskAdministrationPage extends Locators {
    Common common;
    Properties obj = new Properties();
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public TaskAdministrationPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    public void create_Record_Initiator_User(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-433");

        common.waitUntilElementToBeVisible(newRecordBtn);
        WebElement newButton = common.findElementBy(newRecordBtn, "Click on New Record Button");
        newButton.click();
        common.waitUntilElementToBeVisible(flowSearchInputField);
        common.findElementBy(flowSearchInputField, "Search Classification with class type")
                .sendKeys("Classification with class type");
        common.pause(5);
        common.log("Selecting Classification with class type flow");
        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.jsClick(DescriptionRuleFlow);

        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        creationOfParentWithChild.setMaterialType(sheet.getRow(1).getCell(0).getStringCellValue());
        common.selectValueFromDropdown(materialType, "Material Type", sheet, 1, 0);
        common.pause(10);

        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            common.findElement(materialType).sendKeys(Keys.CONTROL, "a");
            common.pause(5);
        } else {
            common.findElement(materialType).sendKeys(Keys.META, "a");
            common.pause(5);
        }
        common.findElement(materialType).sendKeys(Keys.DELETE);
        common.pause(5);
        materialType.sendKeys(creationOfParentWithChild.getMaterialType());
        common.pause(10);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.waitUntilElementToBeVisible(classDescriptionInputField);
        common.jsClick(classDescriptionInputField);
        common.pause(10);
        log("Get value for " + "Class in Generate Description" + " from excel: " + sheet.getRow(1).getCell(3));
        creationOfParentWithChild.setclassField(sheet.getRow(1).getCell(3).getStringCellValue());
        common.type(classDescriptionInputField, sheet.getRow(1).getCell(3).getStringCellValue());
        common.pause(20);
        common.findElement(classDescriptionInputField).sendKeys(Keys.DOWN);
        common.findElement(classDescriptionInputField).sendKeys(Keys.ENTER);
        common.pause(5);

        common.waitUntilElementToBeVisible(classAttrBrand);
        common.jsClick(classAttrBrand);
        creationOfParentWithChild.setclassbrand(sheet.getRow(1).getCell(4).getStringCellValue());
        common.type(classAttrBrand, sheet.getRow(1).getCell(4).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttrModel);
        common.jsClick(classAttrModel);
        creationOfParentWithChild.setclassmodel(sheet.getRow(1).getCell(5).getStringCellValue());
        common.type(classAttrModel, sheet.getRow(1).getCell(5).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(industrySec);
        common.jsClick(industrySec);
        creationOfParentWithChild.setIndustrySector(sheet.getRow(1).getCell(2).getStringCellValue());
        common.selectValueFromDropdown(industrySec, "Industry Sector", sheet, 1, 2);
        common.pause(5);

        common.waitUntilElementToBeVisible(manufacturerField);
        String manufacturePartNum = common.generateRandomNumber(2);
        creationOfParentWithChild.setManufacturingPartNumber(manufacturePartNum);
        common.type(manufacturerField, manufacturePartNum);
        common.pause(5);

        common.waitUntilElementToBeVisible(priceField);
        String priceValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setPrice(priceValue);
        common.type(priceField, priceValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(automationNumber);
        String automateNum = common.generateRandomNumber(8);
        creationOfParentWithChild.setAutomationNumber(automateNum);
        common.log("Automation Number is: " + automateNum);
        common.type(automationNumber, automateNum);

        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        common.selectValueFromDropdown(baseUnitOfMeasureInputField, "Base Unit of Measure", sheet, 1, 1);
        creationOfParentWithChild.setBasicUnitOfMeasure(sheet.getRow(1).getCell(1).getStringCellValue());

        common.pause(20);
        common.waitUntilElementToBeVisible(shortDescriptionWithDescriptionEnabled);
        String shortDesc = common.findElementBy(shortDescriptionWithDescriptionEnabled, "Short Description")
                .getAttribute("value");
        creationOfParentWithChild.setShortDesc(shortDesc);
        common.log("Auto Generated Value of Short Desc: " + shortDesc);

        common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);
        String longDesc = common.findElementBy(longDescriptionAutoGenerated, "Long Description Auto Generated value")
                .getAttribute("value");
        creationOfParentWithChild.setLongDesc(longDesc);
        common.log("Auto Generated Value of Long Desc: " + longDesc);
        common.pause(10);

        common.log("Creating Record");
        common.waitUntilElementToBeVisible(submitButton);
        common.jsClick(submitButton);
        common.waitUntilElementToBeVisible(successMessageToast);
        String successMsg = common.findElement(successMessageToast).getText();
        common.log("Message displayed: " + successMsg);
        softAssert.assertEquals("Record creation request saved successfully", successMsg);
        common.pause(10);

        common.refreshPage();
        common.pause(5);
        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultViewOption)) {

            common.findElementBy(viewDropDownIcon, "Click on dropdown icon to select view").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Select the default view").click();
            common.pause(15);

        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching newly created record: " + automateNum).sendKeys(automateNum);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElement(applySearch).click();
        common.pause(10);

        common.log("Record number: " + firstRecord.getText());
        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitForElementToBeClickable(driver, closeIconForProcessLog, 30);
        common.findElementBy(closeIconForProcessLog, "Closing the process log").click();

        common.waitUntilElementToBeVisible(firstRecord);
        String recordNum = common.findElement(firstRecord).getText();

        common.log("The first value of Material Master and the newly created record: " + recordNum);
        softAssert.assertNotNull(recordNum);
        creationOfParentWithChild.setGetRecordNumber(recordNum);
        common.pause(10);

    }

    public void claim_Record_User_Reviewer(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(inboxMenu);
        common.jsClick(inboxMenu);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Searching record in Inbox of Reviewer")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on first value Icon").click();
        common.pause(10);

        common.log("Claiming the record for reviewer");
        common.waitUntilElementToBeVisible(claim);
        common.jsClick(claim);
        common.pause(20);

        common.log("Click on My Request Tab");
        common.jsClick(myReqTab);
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Finding record in My Request")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);

        common.waitUntilElementToBeVisible(firstRecordOfMyRequest);
        common.jsClick(actionIconForFirstValueReviewer);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Checking process logs in My Request").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogTitleNew);
        common.findElementBy(processLogTitleNew, "Open Process logs").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(currentTaskOwnerProcessLog);
        String owner = common.findElementBy(currentTaskOwnerProcessLog, "Fetching current owner of task").getText();
        common.log("Owner is: " + owner);
        softAssert.assertEquals("Automate Reviewer", owner);

        if (common.findElement(statusReserved).isDisplayed()) {
            String status = common.findElementBy(statusReserved, "Task status").getText();
            common.log("Current status: " + status);
            softAssert.assertEquals(status, "RESERVED");
            common.pause(10);
        }

        common.findElementBy(closeIconForProcessLog, "Closing Process log tab").click();
        common.pause(10);

    }

    public void admin_User_Task_Reassignment(SoftAssert softAssert, boolean isChange) {

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        common.waitUntilElementToBeVisible(taskReassignmentMenu);
        common.waitUntilElementToBeClickable(taskReassignmentMenu);
        common.findElementBy(taskReassignmentMenu, "Opening Task Reassignment menu").click();
        common.pause(10);
        common.jsClick(taskReassignmentMenu);
        common.pause(20);

        if (!isChange) {

            common.waitUntilElementToBeVisible(paginationValue);
            String pageMain = common.findElementBy(paginationValue, "Saving Pagination value without any filter")
                    .getText();
            common.log("Pagination value without any filters: " + pageMain);

            common.waitUntilElementToBeVisible(claimedByFilter);
            common.findElementBy(claimedByFilter, "Applying Claimed By filter").click();
            common.pause(5);

            common.log("Searching record on the basis of Claimed By filter");
            common.waitUntilElementToBeVisible(searchButton);
            common.type(searchButton, "automate reviewer");
            common.pause(10);

            common.waitUntilElementToBeVisible(claimedByFilterFirstOption);
            common.jsClick(claimedByFilterFirstOption);
            common.pause(10);
            common.findElement(invisibleFrameToClose).click();

            common.pause(15);
            String pageClaim = common.findElement(paginationValue).getText();
            common.log("Claim by Page: " + pageClaim);
            softAssert.assertNotEquals(pageMain, pageClaim);
            common.pause(10);

            List<WebElement> allClaimedByFirstPage = driver.findElements(By.xpath("//td[@role='cell'][7]"));
            List<String> claimedByValues = new ArrayList<String>();

            for (WebElement element : allClaimedByFirstPage) {
                if (!StringUtils.isEmpty(element.getText())) {
                    claimedByValues.add(element.getText());
                }
            }

            common.log("List size: " + claimedByValues.size());

            if (!claimedByValues.isEmpty()) {
                assertTrue(claimedByValues.stream().anyMatch(s -> s.equals("automate reviewer")));
            }

            common.log("Removing Filter");
//			common.jsClick(claimedByFilter);
            common.pause(5);
            common.waitUntilElementToBeVisible(clearClaimedByFilter);
            common.jsClick(clearClaimedByFilter);
            common.pause(20);
            common.jsClick(claimedByFilter);

            // Task created filter not working properly. Has issue with Clear functionality
            /*
             * common.waitUntilElementToBeVisible(taskCreatedFilter);
             * common.findElementBy(taskCreatedFilter,"Applying Task created date filter").
             * click(); common.pause(10); common.waitUntilElementToBeVisible(startDate);
             * common.waitUntilElementToBeVisible(startDate3);
             * common.findElementBy(startDate3,
             * "Selecting 3rd of the month as Start Date").click(); common.pause(20);
             * common.waitUntilElementToBeVisible(endDate); common.findElementBy(endDate,
             * "Going to End date tab").click(); common.pause(20);
             * common.waitUntilElementToBeVisible(taskCreatedEndDate10);
             * common.findElementBy(taskCreatedEndDate10,
             * "Selecting 10th of the month as End Date").click(); common.pause(20);
             *
             * common.waitUntilElementToBeVisible(invisibleDivTaskCreatedTabClose);
             * common.findElement(invisibleDivTaskCreatedTabClose).click();
             * common.pause(10);
             *
             * String pageAfterTaskCreatedFilter = common.findElementBy(paginationValue,
             * "Pagination after Applying Task Created Filter").getText();
             * common.log("Pagination after Applying Task Created Filter found to be: " +
             * pageAfterTaskCreatedFilter);
             *
             * softAssert.assertNotEquals(pageAfterTaskCreatedFilter, pageMain);
             *
             * common.pause(20);
             *
             * common.waitUntilElementToBeVisible(taskCreatedFilter);
             * common.findElement(taskCreatedFilter).click(); common.pause(10);
             * common.findElement(clearClaimedByFilter).click();
             */
        }

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.findElementBy(searchByRecordNumber, "Searching desired record number")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstRecordOfMyRequest);
        common.pause(10);

        common.waitUntilElementToBeVisible(userPlusButtonFirstRecord);
        common.findElementBy(userPlusButtonFirstRecord, "Going to assign task to another user").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching user to assign task to").sendKeys("automate_splrole_1@prospecta.com");
        common.pause(10);
        common.waitUntilElementToBeVisible(taskReassignSearchFirstElement);
        common.findElement(taskReassignSearchFirstElement).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(confirmationDialogBox);
        common.log("Confirming and Re-assigning task");
        common.waitUntilElementToBeVisible(confirmCancelPopup);
        common.findElement(confirmCancelPopup).click();
        common.pause(2);

        common.waitUntilElementToBeVisible(successMessageToast);
        String msg = common.findElement(successMessageToast).getText();
        common.log("Message after Reassignment: " + msg);
        softAssert.assertEquals("Request has been successfully reassigned", msg);
        common.pause(20);

    }

    public void approve_Reassigned_Task_From_Reviewer_Step_With_Changes(SoftAssert softAssert, boolean isChange) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-433");

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        common.waitUntilElementToBeVisible(inboxMenu);
        common.pause(10);
        common.findElementBy(myReqTab, "Click on My Request menu").click();
        common.jsClick(myReqTab);
        common.pause(15);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Finding record in My Request")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.log("Click on action menu for first row");
        common.jsClick(firstIconMyRequestTab);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Checking process logs in My Request");
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitleNew);
        common.jsClick(processLogTitleNew);
        common.log("Open Process logs");
        common.pause(5);

        common.waitUntilElementToBeVisible(currentTaskOwnerProcessLog);
        String owner = common.findElementBy(currentTaskOwnerProcessLog, "Fetching current owner of task").getText();
        common.log("Owner is: " + owner);
//		softAssert.assertEquals("reviewer1_productmanager_less500@yopmail.com", owner);
        softAssert.assertEquals("automate_splrole_1@prospecta.com", owner);

        if (common.findElement(statusReserved).isDisplayed()) {
            String status = common.findElementBy(statusReserved, "Task status").getText();
            common.log("Current status: " + status);
            softAssert.assertEquals(status, "RESERVED");
            common.pause(10);
        }

        common.findElementBy(closeIconForProcessLog, "Closing Process log tab").click();
        common.pause(10);

        common.findElement(actionIconForFirstValueReviewer).click();
        common.pause(5);
        common.waitUntilElementToBeVisible(unclaim);
        common.findElementBy(unclaim, "Unclaiming the record from current user").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(successMessageToast);
        String unclaimMessage = common.findElement(successMessageToast).getText();
        common.log("Message after unclaiming the message: " + unclaimMessage);
        assertEquals(unclaimMessage, "The request has been unclaimed and moved to inbox folder");
        common.pause(10);

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Going to Inbox to approve Record").click();
        common.jsClick(inboxMenu);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Searching Record to Approve")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);

        common.waitUntilElementToBeVisible(firstRecordInbox);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Verifying Unclaimed Record Process Logs");
        common.pause(20);

        if (common.findElement(statusReady).isDisplayed()) {
            String readyStatus = common.findElement(statusReady).getText();
            common.log("After unclaiming record, status is: " + readyStatus);
            softAssert.assertEquals(readyStatus, "READY");
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.jsClick(closeIconForProcessLog);
        common.pause(10);

    }

    public void approving_Record_From_Approver_With_Changes(SoftAssert softAssert, boolean isChange) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-433");

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.jsClick(inboxMenu);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Searching Record to Approve")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
        common.jsClick(actionIconForInboxFirstValue);
        common.pause(5);

        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);
        common.log("Click on Approve option to Open the record to be approved");
        common.pause(10);

        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(classAttrBrand);
        common.fieldClear(classAttrBrand, "Clear Brand Attribute");
        common.type(classAttrBrand, sheet.getRow(3).getCell(4).getStringCellValue());
        creationOfParentWithChild.setclassbrand(common.findElement(classAttrBrand).getAttribute("value"));
        common.log("New value for Brand Attribute at Approver step: "
                + common.findElement(classAttrBrand).getAttribute("value"));
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttrModel);
        common.fieldClear(classAttrModel, "Clear Model Attribute");
        common.type(classAttrModel, sheet.getRow(3).getCell(5).getStringCellValue());
        creationOfParentWithChild.setclassmodel(common.findElement(classAttrModel).getAttribute("value"));
        common.log("New Value of Model Attribute at Approver step: "
                + common.findElement(classAttrModel).getAttribute("value"));
        common.pause(10);

        common.waitUntilElementToBeVisible(shortDesc);
        common.pause(10);
        String shortD = common.findElement(shortDesc).getAttribute("value");
        creationOfParentWithChild.setShortDesc(shortD);
        common.log("New Short Description Generated at Approver step: " + creationOfParentWithChild.getShortDesc());
        common.pause(5);

        common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);
        common.pause(5);
        String longD = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDesc(longD);
        common.log("New Long Description Generated at Approver step: " + creationOfParentWithChild.getLongDesc());
        common.pause(5);

        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.jsClick(approveButtonApprover);
        common.pause(2);

        common.waitUntilElementToBeVisible(successMessageToast);
        String msg = common.findElement(successMessageToast).getText();
        assertEquals("Inbox request saved successfully", msg);
        common.pause(10);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchData);
        common.findElementBy(searchData, "Going to Material Master Section").sendKeys("Material Master");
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

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElement(searchPlaceHolder).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(applySearch);
        common.findElement(applySearch).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitForElementToBeClickable(driver, closeIconForProcessLog, 30);
        common.findElementBy(closeIconForProcessLog, "Closing the process log").click();

        common.waitUntilElementToBeVisible(firstRecord);

        common.waitUntilElementToBeVisible(statusOfRecord);
        String currentStatus = common.findElementBy(statusOfRecord, "Checking Record status").getText();
        common.log("Current Status of Record: " + currentStatus);

        softAssert.assertEquals("System", currentStatus);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElement(viewPLog).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitleNew);
        common.findElement(processLogTitleNew).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(viewChangesReviewer);
        common.findElement(viewChangesReviewer).click();
        common.pause(30);

        common.log("Click on Classification Data Header");
        if (common.isElementDisplayed(classificationDataHeader)) {
            common.jsClick(classificationDataHeader);
            common.pause(20);

            if (!common.isElementDisplayed(extractClassificationdataButton) || !common.isElementDisplayed(extractClassificationdataButtonAfterEdit)) {
                common.jsClick(classificationDataHeader);
                common.pause(20);
            }

            if (isChange) {
                common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
                common.findElementBy(extractClassificationdataButtonAfterEdit, "View Characteristic changes").click();
            } else {
                common.waitUntilElementToBeVisible(extractClassificationdataButton);
                common.findElementBy(extractClassificationdataButton, "View Characteristic changes").click();
            }

            common.waitUntilElementToBeVisible(brandbefore);
            String beforeBrand = common.findElement(brandbefore).getText();
            common.waitUntilElementToBeVisible(brandafter);
            String afterBrand = common.findElement(brandafter).getText();

            common.waitUntilElementToBeVisible(modelbefore);
            String beforeModel = common.findElement(modelbefore).getText();
            common.waitUntilElementToBeVisible(modelafter);
            String afterModel = common.findElement(modelafter).getText();

            softAssert.assertNotEquals(beforeBrand, afterBrand);
            softAssert.assertNotEquals(beforeModel, afterModel);
            common.pause(5);

            common.log("Closing View details tab");
            common.jsClick(viewDetailsCloseIcon);
            common.pause(5);

            common.log("View Description Changes");
            common.jsClick(viewDescriptionChanges);
            common.pause(10);

            common.waitUntilElementToBeVisible(descriptionBeforeChange);
            String descBefore = common.findElement(descriptionBeforeChange).getText();
            common.waitUntilElementToBeVisible(descriptionAfterChange);
            String descAfter = common.findElement(descriptionAfterChange).getText();

            common.log("Description Before: " + descBefore);
            common.log("Description After Change: " + descAfter);

            softAssert.assertNotEquals(descBefore, descAfter);
            common.pause(10);

            common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
            common.findElementBy(viewDetailsCloseIcon, "Closing View details tab").click();
            common.pause(5);
        }
        common.waitUntilElementToBeVisible(closeIcoForViewChange);
        common.findElementBy(closeIcoForViewChange, "Closing View Changes tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.findElementBy(closeIconForProcessLog, "Closing View Process Log tab").click();
        common.pause(10);

        common.log("Click on Profile icon");
        common.jsClick(profileIcon);
        common.pause(10);
        common.log("Click on Sign out");
        common.jsClick(signOut);

    }

    public void triggering_Change_Process_For_System_Record(SoftAssert softAssert) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-433");

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Going to Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultViewOption)) {

            common.findElementBy(viewDropDownIcon, "Click on dropdown icon to select view").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Select the default view").click();
            common.pause(15);

        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElement(searchPlaceHolder).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(applySearch);
        common.findElement(applySearch).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitForElementToBeClickable(driver, closeIconForProcessLog, 30);
        common.findElementBy(closeIconForProcessLog, "Closing the process log").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(editOption);
        common.findElementBy(editOption, "Click on edit to edit existing System record").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.findElement(DescriptionRuleFlow).click();
        common.pause(20);

        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        common.waitUntilElementToBeVisible(classAttrBrand);
        common.pause(10);
        common.fieldClear(classAttrBrand, "Edit the Brand attribute");
        common.type(classAttrBrand, sheet.getRow(4).getCell(4).getStringCellValue());
        common.pause(20);
        creationOfParentWithChild.setclassbrand(common.findElement(classAttrBrand).getAttribute("value"));
        common.log("New value of Brand Attribute: " + common.findElement(classAttrBrand).getAttribute("value"));
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttrModel);
        common.pause(10);
        common.fieldClear(classAttrModel, "Edit the Model Attribute");
        common.type(classAttrModel, sheet.getRow(4).getCell(5).getStringCellValue());
        common.pause(20);
        creationOfParentWithChild.setclassmodel(common.findElement(classAttrModel).getAttribute("value"));
        common.log("New value of Model Attribute: " + common.findElement(classAttrModel).getAttribute("value"));
        common.pause(20);

        common.waitUntilElementToBeVisible(shortDesc);
        common.pause(10);
        String shortD = common.findElement(shortDesc).getAttribute("value");
        creationOfParentWithChild.setShortDesc(shortD);
        common.log("New Short Description Generated at Approver step: " + creationOfParentWithChild.getShortDesc());
        common.pause(5);

        common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);
        common.pause(5);
        String longD = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDesc(longD);
        common.log("New Long Description Generated at Approver step: " + creationOfParentWithChild.getLongDesc());
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.pause(2);

        common.waitUntilElementToBeVisible(successMessageToast);
        String msg = common.findElement(successMessageToast).getText();

        common.log("Message displayed: " + msg);
        softAssert.assertEquals(msg, "Record change request saved successfully");

        common.refreshPage();

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchData);
        common.findElementBy(searchData, "Going to Material Master Section").sendKeys("Material Master");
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

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElement(searchPlaceHolder).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(applySearch);
        common.findElement(applySearch).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitForElementToBeClickable(driver, closeIconForProcessLog, 30);
        common.findElementBy(closeIconForProcessLog, "Closing the process log").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElement(viewPLog).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitleNew);
        common.findElement(processLogTitleNew).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(completedViewProcessLogViewChanges);
        common.pause(10);
        common.findElement(completedViewProcessLogViewChanges).click();
        common.pause(20);

        common.log("Click on Classification Data Header");
        common.waitUntilElementToBeVisible(classificationDataHeader);
        common.jsClick(classificationDataHeader);
        common.pause(20);

        if (!common.isElementDisplayed(extractClassificationdataButton) || !common.isElementDisplayed(extractClassificationdataButtonAfterEdit)) {
            common.jsClick(classificationDataHeader);
            common.pause(20);
        }

        common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
        common.findElementBy(extractClassificationdataButtonAfterEdit, "View Characteristic changes").click();
        common.pause(20);

        common.waitUntilElementToBeVisible(brandbefore);
        String beforeBrand = common.findElement(brandbefore).getText();
        common.waitUntilElementToBeVisible(brandafter);
        String afterBrand = common.findElement(brandafter).getText();

        common.waitUntilElementToBeVisible(modelbefore);
        String beforeModel = common.findElement(modelbefore).getText();
        common.waitUntilElementToBeVisible(modelafter);
        String afterModel = common.findElement(modelafter).getText();

        softAssert.assertNotEquals(beforeBrand, afterBrand);
        softAssert.assertNotEquals(beforeModel, afterModel);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
        common.findElementBy(viewDetailsCloseIcon, "Closing View details tab").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewDescriptionChanges);
        common.findElementBy(viewDescriptionChanges, "View Description Changes").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(descriptionBeforeChange);
        String descBefore = common.findElement(descriptionBeforeChange).getText();
        common.waitUntilElementToBeVisible(descriptionAfterChange);
        String descAfter = common.findElement(descriptionAfterChange).getText();

        common.log("Description Before: " + descBefore);
        common.log("Description After Change: " + descAfter);

        softAssert.assertNotEquals(descBefore, descAfter);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
        common.findElementBy(viewDetailsCloseIcon, "Closing View details tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(closeIcoForViewChange);
        common.findElementBy(closeIcoForViewChange, "Closing View Changes tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.findElementBy(closeIconForProcessLog, "Closing View Process Log tab").click();
        common.pause(10);

    }

    public void verify_That_User_Able_To_Apply_The_Filters_Of_Task_Assigned_To_The_Users() {
        common.log("Go to Task Reassignment");
        common.jsClick(taskReassignmentMenu);
        common.jsClick(taskReassignmentMenu);

        common.log("Click on task filter");
        common.waitUntilElementToBeVisible(taskFilterReassignment);
        common.jsClick(taskFilterReassignment);

        common.log("Expand Hierarchy_V4 flow");
        common.waitUntilElementToBeVisible(expandHierarchyV4Filter);
        common.jsClick(expandHierarchyV4Filter);

        common.log("Select Reviewer checkbox for Hierarchy_v4");
        common.waitUntilElementToBeVisible(checkboxReviewerTaskFilter);
        common.jsClick(checkboxReviewerTaskFilter);

        common.jsClick(taskFilterReassignment);

        common.waitUntilElementToBeVisible(firstFlowFromReassignmentTable);
        String strFlow = firstFlowFromReassignmentTable.getText();
        String flowName = "Hierarchy_v4";
        boolean containsFlow = strFlow.contains(flowName);
        common.log("<b>First flow from table after filter: " + strFlow + "</b>");

        String strTask = firstTaskFromReassignmentTable.getText();
        String taskName = "Reviewer";
        boolean containsTask = strTask.contains(taskName);
        common.log("<b>First Task from table after filter: " + strTask + "</b>");

    }

    public void verify_That_User_Able_To_Unclaim_Multiple_Records() {
        common.log("Go to Task Reassignment");
        common.jsClick(taskReassignmentMenu);
        common.jsClick(taskReassignmentMenu);

        common.waitUntilElementToBeVisible(nextIconReassignMentTask);
        for (int i = 1; i <= 5; i++) {
            common.log("Click on Next page icon: " + i);
            common.jsClick(nextIconReassignMentTask);
        }

        common.waitUntilElementToBeVisible(firstRecordReAssignmentTask);
        for (int i = 2; i <= 5; i++) {
            common.log("Select record: " + i);
            WebElement ele = driver.findElement(By.xpath("(//mat-checkbox//label//span//input)[" + i + "]"));

            common.jsClick(ele);
        }
        common.log("Click on Unclaim button");
        common.jsClick(UnclaimButtonReassignTask);

        common.waitUntilElementToBeVisible(popupMessageForUnclaim);
        common.log("Message in popup: " + popupMessageForUnclaim.getText());

        common.log("Click on confirm in popup");
        common.jsClick(confirmCancelPopup);

        common.waitUntilElementToBeVisible(successMessageToast);
        common.log("<b>Success message: " + successMessageToast.getText() + "</b>");
    }

    public void verify_That_User_Able_To_Assign_One_Or_More_Task_From_One_User_To_Another_User() {
        common.log("Go to Task Reassignment");
        common.jsClick(taskReassignmentMenu);
        common.jsClick(taskReassignmentMenu);

        common.waitUntilElementToBeVisible(nextIconReassignMentTask);
        for (int i = 1; i <= 5; i++) {
            common.log("Click on Next page icon: " + i);
            common.jsClick(nextIconReassignMentTask);
        }

        common.waitUntilElementToBeVisible(firstRecordReAssignmentTask);
        for (int i = 2; i <= 5; i++) {
            common.log("Select record: " + i);
            WebElement ele = driver.findElement(By.xpath("(//mat-checkbox//label//span//input)[" + i + "]"));

            common.jsClick(ele);
        }
        common.log("Click on Re-assign button");
        common.jsClick(reAssignButton);

        common.log("Search user: automate_initiator@prospecta.com");
        common.waitUntilElementToBeVisible(searchFieldReassignFilter);
        common.type(searchFieldReassignFilter, "automate_initiator@prospecta.com");

        common.log("Select user");
        common.waitUntilElementToBeVisible(automate_initiatorOptionFilter);
        common.jsClick(automate_initiatorOptionFilter);

        common.waitUntilElementToBeVisible(popupMessageForUnclaim);
        common.log("Message in popup: " + popupMessageForUnclaim.getText());

        common.log("Click on confirm in popup");
        common.waitUntilElementToBeVisible(confirmCancelPopup);
        common.jsClick(confirmCancelPopup);

        common.waitUntilElementToBeVisible(successMessageToast);
        common.log("<b>Success message: " + successMessageToast.getText() + "</b>");
    }

    public void approve_Reassigned_Record_From_Reviewer(SoftAssert softAssert,Boolean isChange) throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA-433");
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Going to Inbox to approve Record").click();
        common.jsClick(inboxMenu);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Searching Record to Approve")
                .sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);

        common.waitUntilElementToBeVisible(firstRecordInbox);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.pause(10);

        common.log("Click on Approve option to Open the record to be approved");
        common.jsClick(approveBtn);
        common.pause(30);

        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(classAttrBrand);
        common.fieldClear(classAttrBrand, "Clear Brand Attribute");
        common.type(classAttrBrand, sheet.getRow(2).getCell(4).getStringCellValue());
        creationOfParentWithChild.setclassbrand(common.findElement(classAttrBrand).getAttribute("value"));
        common.log("New value for Attribute Brand: " + common.findElement(classAttrBrand).getAttribute("value"));
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttrModel);
        common.fieldClear(classAttrModel, "Clear Model Attribute");
        common.type(classAttrModel, sheet.getRow(2).getCell(5).getStringCellValue());
        creationOfParentWithChild.setclassmodel(common.findElement(classAttrModel).getAttribute("value"));
        common.log("New value for Attribute Model at Reviewer step: "
                + common.findElement(classAttrModel).getAttribute("value"));
        common.pause(10);

        common.waitUntilElementToBeVisible(shortDesc);
        common.pause(10);
        String shortD = common.findElement(shortDesc).getAttribute("value");
        creationOfParentWithChild.setShortDesc(shortD);
        common.log("New Short Description Generated at Reviewer step: " + shortD);
        common.pause(5);

        common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);
        common.pause(10);
        String longD = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDesc(longD);
        common.log("New Long Description at Reviewer step: " + longD);
        common.pause(5);

        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.jsClick(approveButtonApprover);
        common.pause(2);

        common.waitUntilElementToBeVisible(successMessageToast);
        String msg = common.findElement(successMessageToast).getText();
        assertEquals("Inbox request saved successfully", msg);
        common.pause(10);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchData);
        common.findElementBy(searchData, "Going to Material Master Section").sendKeys("Material Master");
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

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElement(searchPlaceHolder).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitForElementToBeClickable(driver, closeIconForProcessLog, 30);
        common.findElementBy(closeIconForProcessLog, "Closing the process log").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitleNew);
        common.jsClick(processLogTitleNew);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewChangesReviewer);
        common.jsClick(viewChangesReviewer);
        common.pause(10);

//		common.waitUntilElementToBeVisible(nothingToSeeMsg);

        common.log("Click on Classification Data Header");
        common.waitUntilElementToBeVisible(classificationDataHeader);
        common.jsClick(classificationDataHeader);
        common.pause(10);

        if (!common.isElementDisplayed(extractClassificationdataButton) || !common.isElementDisplayed(extractClassificationdataButtonAfterEdit)) {
            common.jsClick(classificationDataHeader);
            common.pause(10);
        }

        if (isChange) {
            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.findElementBy(extractClassificationdataButtonAfterEdit, "View Characteristic changes").click();
        } else {
            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.findElementBy(extractClassificationdataButton, "View Characteristic changes").click();
        }

        common.waitUntilElementToBeVisible(brandbefore);
        String beforeBrand = common.findElement(brandbefore).getText();
        common.waitUntilElementToBeVisible(brandafter);
        String afterBrand = common.findElement(brandafter).getText();

        common.waitUntilElementToBeVisible(modelbefore);
        String beforeModel = common.findElement(modelbefore).getText();
        common.waitUntilElementToBeVisible(modelafter);
        String afterModel = common.findElement(modelafter).getText();

        softAssert.assertNotEquals(beforeBrand, afterBrand);
        softAssert.assertNotEquals(beforeModel, afterModel);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
        common.findElementBy(viewDetailsCloseIcon, "Closing View details tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(viewDescriptionChanges);
        common.findElementBy(viewDescriptionChanges, "View Description Changes").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(descriptionBeforeChange);
        String descBefore = common.findElement(descriptionBeforeChange).getText();
        common.waitUntilElementToBeVisible(descriptionAfterChange);
        String descAfter = common.findElement(descriptionAfterChange).getText();

        common.log("Description Before: " + descBefore);
        common.log("Description After Change: " + descAfter);

        softAssert.assertNotEquals(descBefore, descAfter);

        common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
        common.findElementBy(viewDetailsCloseIcon, "Closing View details tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(closeIcoForViewChange);
        common.findElementBy(closeIcoForViewChange, "Closing View Changes tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.findElementBy(closeIconForProcessLog, "Closing View Process Log tab").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(profileIcon);

        common.findElement(profileIcon).click();

        common.pause(10);
        common.waitUntilElementToBeVisible(signOut);
        common.findElement(signOut).click();

    }
}
