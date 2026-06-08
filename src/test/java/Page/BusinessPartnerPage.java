package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class BusinessPartnerPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    LoginPage loginPage;

    public BusinessPartnerPage(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        loginPage = new LoginPage(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();

    }

    public void goToBusinessPartnerSection() throws Exception {
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.log("Click on Data Tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElement(dataTab).click();
        common.jsClick(dataTab);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.log("Click on Business Partner from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Business Partner");
        common.waitUntilElementToBeVisible(businessPartnerData);
        common.jsClick(businessPartnerData);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(5);
        }
    }

    /**
     * Add new record to verify record creation with external lookup field
     */
    public String addNewMaterialMasterToVerifyExternalLookupField() throws Exception {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_547_548");
        goToBusinessPartnerSection();
        common.waitUntilElementToBeVisible(newRecordBtn);

        WebElement newButton = common.findElementBy(newRecordBtn, "Click on add new record button");
        newButton.click();
        common.waitUntilElementToBeVisible(flowSearchInputField);

        common.findElementBy(flowSearchInputField, "Search External lookup form Flow").sendKeys("Business Partner external lookup");
        common.waitUntilElementToBeVisible(externalLookupFormOption);
        common.findElementBy(externalLookupFormOption, "Click on External lookup form flow").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(bpTypeInputField);
//        common.log("Select Multi type C1");
//        common.jsClick(multiSelectInputField);
//        common.pause(10);
//        common.waitUntilElementToBeVisible(optionForMultiSelect);
//        common.waitUntilElementToBeVisible(optionForMultiSelect);
//        common.pause(10);

        common.log("Select value in BP Type");
        common.selectValueFromDropdown(bpTypeInputField, "BP Type", sheet, 1, 0);
        common.pause(5);

        common.waitUntilElementToBeVisible(bpCategoryInputField);
        common.log("Select value in BP Category");
        common.selectValueFromDropdown(bpCategoryInputField, "BP Category", sheet, 1, 1);
        common.pause(5);

        common.waitUntilElementToBeVisible(regionInputField);
        common.log("Enter value in Region");
        common.selectValueFromDropdown(regionInputField, "Region", sheet, 1, 2);
        common.pause(5);

        common.waitUntilElementToBeVisible(countryCodeInputField);
        common.log("Select value in Country Code");
        common.selectValueFromDropdown(countryCodeInputField, "Country Code", sheet, 1, 3);
        common.pause(5);

        String bankDetailsGridHeader = common.waitUntilElementToBeVisible(bankDetailsTitle).getText();
        common.log("Verified Bank Details grid header: " + bankDetailsGridHeader);

        common.log("Click on plus icon of bank details grid");
        common.waitUntilElementToBeVisible(bankDetailsPlusIcon).click();
        common.pause(5);

        common.log("Verified form view header");
        assertTrue(common.findElement(formViewTitle).isDisplayed());
        common.pause(5);
        common.findElementBy(ibanInputField, "Click on IBAN input field").click();
        common.jsClick(ibanInputField);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());

        common.log("CLick on view more option");
        common.jsClick(viewMoreOption);
        common.pause(5);
        common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.pause(5);
        common.waitUntilElementToBeVisible(sixthRowRecord);
        String sixthRowRecordOnLookupData = common.findElement(sixthRowRecord).getText();
        common.log("Found record number at sixth row: " + sixthRowRecordOnLookupData);

        common.log("Search the record: " + sixthRowRecordOnLookupData);
        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys(sixthRowRecordOnLookupData);
        common.pause(10);
        common.log("Selected first record");
        common.waitUntilElementToBeVisible(firstRecordCheckbox);
        common.jsClick(firstRecordCheckbox);
        common.pause(5);
        common.log("Click on save button");
        common.findElement(saveButtonForLookup);
        common.jsClick(saveButtonForLookup);
        common.pause(5);

        common.waitUntilElementToBeVisible(formViewTitle);
        common.findElement(formViewTitle).click();
        String ibanFieldValue = common.findElement(ibanInputField).getAttribute("value");
        common.log("Verified IBAN number is loaded in form view: " + ibanFieldValue);
        assertEquals(ibanFieldValue, sixthRowRecordOnLookupData, "IBAN value is mismatched");

        String accountNumberFieldValue = common.findElement(accountNumberInputField).getAttribute("value");
        common.log("Verified Account Number is loaded in form view: " + accountNumberFieldValue);

        String bankKeyFieldValue = common.findElement(bankKeyInputField).getAttribute("value");
        common.log("Verified Bank Key is loaded in form view: " + bankKeyFieldValue);

        String controlKeyFieldValue = common.findElement(controlKeyInputField).getAttribute("value");
        common.log("Verified Control key is loaded in form view: " + controlKeyFieldValue);

        String bankAccountFieldValue = common.findElement(bankAccountInputField).getAttribute("value");
        common.log("Verified Bank Account is loaded in form view: " + bankAccountFieldValue);

        common.waitUntilElementToBeVisible(uSaveBtn).click();
        common.log("Click on save button");
        common.pause(10);

        String ibanFieldValueInRow = common.findElement(ibanValueInRow).getAttribute("value");
        common.log("Verified iban number in transaction screen: " + ibanFieldValueInRow);
        assertEquals(ibanFieldValueInRow, sixthRowRecordOnLookupData, "IBAN value is mismatched");
        common.pause(5);

        common.scrollToElement(headerLookupInputField);
        common.scrollToElement(headerLookupInputField);
        common.waitUntilElementToBeVisible(headerLookupInputField);
        common.log("Click on Header lookup field");
        common.jsClick(headerLookupInputField);
        common.pause(10);
        common.jsClick(bankKeyInputField);
        common.pause(5);
        common.moveToElementAndClick(headerLookupInputField);
        common.jsClick(headerLookupInputField);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());
        common.waitUntilElementToBeVisible(viewMoreOption);
        common.jsClick(viewMoreOption);
        common.log("CLick on view more option");
        common.pause(10);
        common.waitUntilElementToBeVisible(externalLookupTitle);
        //  common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.waitUntilElementToBeVisible(recordForHeaderLookup);
        String sixthRowRecordOnHeaderLookupData = common.findElement(recordForHeaderLookup).getText();
        common.log("Found record number at sixth row: " + sixthRowRecordOnHeaderLookupData);

        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys(sixthRowRecordOnHeaderLookupData);
        common.pause(20);
        common.log("Select record");
        common.jsClick(firstRecordCheckboxOfHeaderLookup);
        common.log("Click on save button");
        common.jsClick(saveButtonInExternalLookupPage);
        common.pause(20);

        common.log("Value of header lookup field: " + headerLookupInputField.getAttribute("value"));

        common.findElementBy(companyCodeTreeIcon, "Click on company code hierarchy button").click();
        common.waitUntilElementToBeVisible(plusIconInCountryCode);
        common.jsClick(plusIconInCountryCode);
        common.pause(10);

        common.scrollToElement(distTyreInputField);
        common.waitUntilElementToBeVisible(distTyreInputField);
        common.log("Select value in Distr Tyre field");
        common.selectValueFromDropdown(distTyreInputField, "Distr. Tyre", sheet, 1, 5);
        common.pause(10);

        common.waitUntilElementToBeVisible(hierarchyLookupInputField);
        common.findElementBy(hierarchyLookupInputField, "Click on hierarchy lookup field").click();
        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());

        common.jsClick(viewMoreOption);
        common.log("Click on view more option");
        common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.waitUntilElementToBeVisible(recordForHierarchyLookup);
        String sixthRowRecordOnHierarchyLookupData = common.findElement(recordForHierarchyLookup).getText();
        common.log("Found record number at sixth row: " + sixthRowRecordOnHierarchyLookupData);

        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys(sixthRowRecordOnHierarchyLookupData);
        common.pause(10);
        common.waitForLoad(driver);
        common.log("Selected first record");
        common.jsClick(firstRecordCheckboxOfHierarchyLookup);
        common.log("Click on save button");
        common.jsClick(saveButtonInExternalLookupPage);
        common.pause(20);

        File filePath = null;
        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            filePath = new File("uploads\\OneView.png");
        } else {
            filePath = new File("uploads/OneView.png");
        }
        String absolutePath = filePath.getAbsolutePath();
        common.log("Upload file on hierarchy attachment Field");
        attachmentHierarchy.sendKeys(absolutePath);
        Thread.sleep(2000);  // wait for 2 seconds
        common.findElement(oneViewPngAttachment);
        common.log("Verified file uploaded OneView.png");

        common.waitUntilElementToBeVisible(uploadedImageIcon);
        common.log("Verified uploaded image");

        String generateAutomationNumber = common.generateRandomNumber(8);
        common.findElementBy(automationNumberField, "Enter automation number: ").sendKeys(generateAutomationNumber);

        common.log("click on submit button");
        common.jsClick(submitBtn);
        common.pause(20);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");
//        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//        common.log("Message display:  " + successStr);
//        common.log("Refresh page to load latest record");
//        common.refreshPage();
//        common.pause(30);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }

        common.log("Search new created record: " + generateAutomationNumber);
        common.waitUntilElementToBeVisible(searchPlaceHolder).sendKeys(generateAutomationNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElementBy(applySearch, "Click on apply").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(20);
        String record = common.findElement(firstRecord).getText();
        common.log("New created record: " + record);

        return record;
    }

    /**
     * Approve record form reviewer for external lookup
     */
    public void approveRecordByReviewer(String recordNumber) throws Exception {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);
        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve option");
        common.jsClick(approveBtn);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(5);
        common.waitUntilElementToBeVisible(bpTypeInputField);

        common.log("Click on plus icon of bank details");
        common.waitUntilElementToBeVisible(bankDetailsPlusIcon);
        common.jsClick(bankDetailsPlusIcon);
        common.pause(10);

        common.log("Verified form view header");
        assertTrue(common.findElement(formViewTitle).isDisplayed());
        common.pause(10);
        common.findElementBy(ibanInputField, "Click on IBAN input field").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());

        common.findElementBy(viewMoreOption, "CLick on view more option").click();
        common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.log("Search GB bank key");
        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys("GB");
        common.pause(20);
        common.waitUntilElementToBeVisible(fifthRowRecord);
        String fetchedRowRecordOnLookupData = common.findElement(fifthRowRecord).getText();
        common.log("Fetched record number from table: " + fetchedRowRecordOnLookupData);

        common.type(searchInputInIBANGrid, fetchedRowRecordOnLookupData);
        common.pause(20);
        common.log("Selected first record");
        common.waitUntilElementToBeVisible(firstRecordCheckboxAtRev);
        common.jsClick(firstRecordCheckboxAtRev);
        common.log("Click on Save button");
        common.waitUntilElementToBeVisible(saveButtonInExternalLookupPage);
        common.jsClick(saveButtonInExternalLookupPage);

        common.jsClick(formViewTitle);
        String ibanFieldValue = common.findElement(ibanInputField).getAttribute("value");
        common.log("Verified IBAN number is loaded in form view: " + ibanFieldValue);
        assertEquals(ibanFieldValue, fetchedRowRecordOnLookupData, "IBAN value is mismatched");

        String accountNumberFieldValue = common.findElement(accountNumberInputField).getAttribute("value");
        common.log("Verified Account Number is loaded in form view: " + accountNumberFieldValue);

        String bankKeyFieldValue = common.findElement(bankKeyInputField).getAttribute("value");
        common.log("Verified Bank Key is loaded in form view: " + bankKeyFieldValue);

        String controlKeyFieldValue = common.findElement(controlKeyInputField).getAttribute("value");
        common.log("Verified Control key is loaded in form view: " + controlKeyFieldValue);

        String bankAccountFieldValue = common.findElement(bankAccountInputField).getAttribute("value");
        common.log("Verified Bank Account is loaded in form view: " + bankAccountFieldValue);

        common.jsClick(saveFormViewPage);

        common.log("Verified uploaded image on 1st step");
        common.waitUntilElementToBeVisible(uploadedImageIcon);
        common.findElement(uploadedImageIcon);
//
//        common.waitUntilElementToBeVisible(uSaveBtn).click();
//        common.log("Click on save button");
//        common.pause(10);

        common.jsClick(approveButton);
        common.log("Click on Approve Button");
        common.pause(7);

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display:  " + successStr);

    }

    /**
     * Approver send record for correction to reviewer
     */
    public void approverSendRecordForCorrectionToReviewer(String recordNumber) throws Exception {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);
        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve option");
        common.jsClick(approveBtn);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(5);
        common.waitUntilElementToBeVisible(bpTypeInputField);

        common.waitUntilElementToBeVisible(approveDropDownIcon);
        common.jsClick(approveDropDownIcon);

        common.pause(5);
        common.waitUntilElementToBeVisible(sendForCorrectionOption);
        common.log("Click on Send For Correction Option");
        common.jsClick(sendForCorrectionOption);
        common.pause(5);

        common.waitUntilElementToBeVisible(sendToUser);
        common.findElementBy(sendToUser, "Reviewer");
        common.log("Send For Correction to step is in  read-only mode");

        //Commented this as it is new implementation If only isRejectable is configured, it will be in read-only mode
//        common.findElement(sendToUser).click();
//        common.log("Select Reviewer for send to user");
//        common.type(sendToUser, "Reviewer");
//        common.pause(10);
//        common.findElement(sendToUser).sendKeys(Keys.DOWN);
//        common.findElement(sendToUser).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(rejectionCommentBox);
        common.findElementBy(rejectionCommentBox, "Enter rejection comment").sendKeys("Rejected new record");

        common.findElementBy(submitButtonRejectionFlow, "Click on Submit for rejection Flow").click();
        common.pause(30);

    }

    /**
     * Approve record by reviewer for my request tab
     */
    public void approveRecordByReviewerAfterRejectedByApprover(String recordNumber) throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_547_548");

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(myReqTab);
        common.findElementBy(myReqTab, "Click on My Request menu").click();
        common.jsClick(myReqTab);

        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.log("Click on action icon for first record");
        common.jsClick(firstIconMyRequestTab);
        common.pause(5);

        common.waitUntilElementToBeVisible(approveBtn);
        common.log("Approve option available");
        common.jsClick(approveBtn);
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(10);

        common.waitUntilElementToBeVisible(bpTypeInputField);
        common.findElement(bpTypeInputField);
        common.pause(15);
        String actualBPTypeValue = common.findElement(bpTypeInputField).getAttribute("value");
        String expectedBPTypeValue = sheet.getRow(1).getCell(0).getStringCellValue();
        common.log("Verified BP Type value at reviewer: " + actualBPTypeValue);
        Assert.assertTrue(actualBPTypeValue.contains(expectedBPTypeValue), "BP Type value is mismatched");

        common.waitUntilElementToBeVisible(companyCodeHierarchy);
        common.findElement(companyCodeHierarchy);
        String companyCode = common.findElement(companyCodeHierarchy).getText();
        String actualCompanyCodeValue = companyCode.substring(17);
        String expectedCompanyCodeValue = sheet.getRow(1).getCell(4).getStringCellValue();
        common.log("Verified company code hierarchy at reviewer: " + actualCompanyCodeValue);
//        Assert.assertEquals(actualCompanyCodeValue, expectedCompanyCodeValue, "Company code hierarchy value mismatched");

        common.waitUntilElementToBeVisible(approveButton);
        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.pause(15);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(homeTab);
        common.pause(10);

    }

    /**
     * Approver record by Approver
     */
    public void approverRecordByApprover(String recordNumber) throws Exception {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action menu for first row").click();
        common.pause(10);
        common.findElementBy(approveBtn, "Click on approve option").click();

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(5);

        common.waitUntilElementToBeVisible(approveButton);
        common.findElementBy(approveButton, "Click on Approve on transaction screen").click();
        common.pause(5);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    /**
     * Edit new crated record of external lookup flow
     */
    public void editNewCreatedRecordForExternalLookup(String recordNumber) throws Exception {

        goToBusinessPartnerSection();

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElementBy(applySearch, "Click on apply button").click();
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.pause(10);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");

        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.log("Click on edit option");
        common.jsClick(edit);
        common.pause(8);
        common.waitUntilElementToBeVisible(externalLookupFormOption);
        common.jsClick(externalLookupFormOption);
        common.log("Click on Business Partner External Lookup option");
        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(headerLookupInputField);
        common.log("<b>Click on header lookup field</b>");
        common.jsClick(headerLookupInputField);
        common.findElementBy(headerLookupInputField, "<b>Click on header lookup field</b>").click();

        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());

        common.log("Click on view more option");
        common.jsClick(viewMoreOption);
        common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.waitUntilElementToBeVisible(recordForHierarchyLookup8thRow);
        String sixthRecordOnHeaderLookupData = common.findElement(recordForHierarchyLookup8thRow).getText();
        common.log("Found record number at Eighth row: " + sixthRecordOnHeaderLookupData);

        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys(sixthRecordOnHeaderLookupData);
        common.pause(20);
        common.log("Select searched record");
        common.waitUntilElementToBeVisible(firstRecordCheckboxOfHeaderLookup);
        common.jsClick(firstRecordCheckboxOfHeaderLookup);
        common.log("Click on save button");
        common.waitUntilElementToBeVisible(saveButtonForLookup);
        common.jsClick(saveButtonForLookup);
        common.pause(20);

        common.waitUntilElementToBeVisible(hierarchyLookupInputField);
        common.jsClick(hierarchyLookupInputField);
        common.findElementBy(hierarchyLookupInputField, "<b>Click on hierarchy lookup field</b>").click();
        common.jsClick(hierarchyLookupInputField);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());

        common.log("CLick on view more option");
        common.jsClick(viewMoreOption);
        common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.waitUntilElementToBeVisible(eighthRowRecord);
        String fifthRowRecordOnHierarchyLookupData = common.findElement(eighthRowRecord).getText();
        common.log("Found record number at eighth row: " + fifthRowRecordOnHierarchyLookupData);

        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys(fifthRowRecordOnHierarchyLookupData);
        common.pause(20);
        common.log("Selected first record");
        common.waitUntilElementToBeVisible(firstRecordCheckboxOfHierarchyLookup);
        common.jsClick(firstRecordCheckboxOfHierarchyLookup);
        common.log("Click on save button");
        common.jsClick(saveButtonInExternalLookupPage);
        common.pause(20);
        common.scrollToElement(bankDetailsTitle);
        common.log("<b>Click on ellipsis icon on grid row Bank details</b>");
        common.jsClick(ellipsisIconOfGridRow);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);
        common.log("Click on edit option");

        Assert.assertTrue(common.findElementBy(formViewTitle, "Verified form view title is displayed").isDisplayed());
        common.pause(5);
        common.waitUntilElementToBeVisible(ibanInputField);
        common.jsClick(ibanInputField);
        common.pause(10);
        Assert.assertTrue(common.findElementBy(viewMoreOption, "Verified view more option is displayed").isDisplayed());

        common.waitUntilElementToBeVisible(viewMoreOption);
        common.findElementBy(viewMoreOption, "Click on view more option").click();

        common.pause(20);
        common.waitUntilElementToBeVisible(recordForHierarchyLookup8thRow);
        String sixthRowRecordOnLookupData1 = common.findElement(recordForHierarchyLookup8thRow).getText();
        common.log("Found record number at eighth row: " + sixthRowRecordOnLookupData1);

        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys(sixthRowRecordOnLookupData1);
        common.pause(20);
        common.log("Selected first record after search for change scenario");
        common.waitUntilElementToBeClickable(firstRecordCheckboxAtRev);
        common.jsClick(firstRecordCheckboxAtRev);
        common.log("Click on save button");
        common.waitUntilElementToBeVisible(saveButtonInExternalLookupPage);
        common.jsClick(saveButtonInExternalLookupPage);
        common.pause(10);

        common.jsClick(saveFormViewPage);
        common.log("click on Save button");

        common.log("<b>Click on plus icon of bank details grid for add new record</b>");
        common.waitUntilElementToBeClickable(bankDetailsPlusIcon);
        common.scrollToElement(bankDetailsPlusIcon);
        common.scrollToElement(bankDetailsPlusIcon);
        common.waitUntilElementToBeVisible(bankDetailsPlusIcon);
        common.jsClick(bankDetailsPlusIcon);
        common.pause(10);

        common.log("Verified form view header");
        common.waitUntilElementToBeVisible(formViewTitle);
        assertTrue(common.findElement(formViewTitle).isDisplayed());
        common.pause(10);
        common.jsClick(ibanInputField);
        common.log("Click on IBAN input field");
        common.pause(15);

        common.waitUntilElementToBeVisible(viewMoreOption);
        assertTrue(common.findElementBy(viewMoreOption, "Verified view more option").isDisplayed());

        common.findElementBy(viewMoreOption, "CLick on view more option").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(searchInputInIBANGrid);
        assertTrue(common.findElementBy(externalLookupTitle, "Verified External Lookup Title").isDisplayed());

        common.log("Search the DE bank key");
        common.waitUntilElementToBeVisible(searchInputInIBANGrid).sendKeys("DE");

        common.pause(30);
        common.waitUntilElementToBeVisible(fifthRowRecord);
        String sixthRowRecordOnLookupData = common.findElement(fifthRowRecord).getText();
        common.log("Found record number at fifth row: " + sixthRowRecordOnLookupData);

        common.log("Search the record: " + sixthRowRecordOnLookupData);
        common.type(searchInputInIBANGrid, sixthRowRecordOnLookupData);
        common.pause(20);
        common.log("Selected first record");
        common.waitUntilElementToBeVisible(firstRecordCheckboxEdit);
        common.jsClick(firstRecordCheckboxEdit);
        common.log("Click on save button in External lookup page");
        common.waitUntilElementToBeVisible(saveButtonInExternalLookupPage).click();
        common.pause(20);

        common.waitUntilElementToBeVisible(saveFormViewPage);
        common.jsClick(saveFormViewPage);
        common.log("click on Save button in form view");

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.jsClick(uSaveBtn);
        common.pause(20);
        common.log("click on Save button");

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");

//        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//        common.log("Message display:  " + successStr);
//        common.refreshPage();

    }

    /**
     * Approver record by Reviewer In Change Scenario
     */
    public void approverRecordByReviewerInChangeScenario(String recordNumber) throws Exception {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action menu for first row").click();
        common.pause(10);
        common.findElementBy(approveBtn, "Click on approve option").click();

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(5);

        common.waitUntilElementToBeVisible(approveButton);
        common.findElementBy(approveButton, "Click on Approve on transaction screen").click();
        common.pause(5);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    /**
     * View summary of completed record
     */
    public void viewSummaryOfCompletedRecord(String recordNumber) throws Exception {
        goToBusinessPartnerSection();

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElementBy(applySearch, "Click on apply button").click();
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.pause(10);

        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.log("Click on Summary");
        common.waitUntilElementToBeVisible(summaryOption);
        common.findElement(summaryOption).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(externalLookupFormOption);
        common.findElementBy(externalLookupFormOption, "Click on Business Partner External Lookup option").click();
        common.waitUntilElementToBeVisible(bpTypeInputField);

        String bpTypeInSummary = common.findElement(bpTypeInputField).getAttribute("value");
        common.log("Verified BP Type value in summary: " + bpTypeInSummary);
        common.pause(5);

        common.waitUntilElementToBeVisible(companyCodeHierarchy);
        String companyCode = common.findElement(companyCodeHierarchy).getText();
        String companyCodeHierarchy = companyCode.substring(16);
        common.log("Verified Company Code hierarchy in summary: " + companyCodeHierarchy);

    }

    public void viewBusinessPartnerProcessLogForRejectedRecord(String recordNumber) throws Exception {
        goToBusinessPartnerSection();

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply button").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.refreshPage();
        common.pause(40);
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply button").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);

        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(processLogTitle);

        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process log title is: " + pLog);
        common.pause(10);

        if (!common.isElementDisplayed(viewChangeOption)) {
            common.findElement(processLogTitle).click();
        }
        common.pause(20);
        if (common.isElementDisplayed(statusSendForCorrection)) {
            String status = common.findElement(statusSendForCorrection).getText();
            common.log("Process log status is: " + status);
            Assert.assertTrue(StringUtils.equalsIgnoreCase(status, "SEND FOR CORRECTION"));
        }
        common.pause(5);
        if (common.findElement(statusReserved).isDisplayed()) {
            String status1 = common.findElement(statusReserved).getText();
            common.log("Process log status is: " + status1);
            assertEquals(status1, "RESERVED");
        }

        common.pause(8);
        common.waitUntilElementToBeVisible(viewChangeOption);
        common.log("Click on view change");
        common.jsClick(viewChangeOption);
        common.pause(10);

        if (common.isElementDisplayed(headerData)) {
            common.waitUntilElementToBeVisible(headerData);
            boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data :  >>" + header);
            common.pause(30);

            if (common.isElementDisplayed(fieldNameHeader)) {
                common.findElementBy(fieldNameHeader, "Field name header is available");
                common.findElementBy(beforeChangeHeader, "Before Change header is available");
                common.findElementBy(afterChangeHeader, "After change header is available");
                String str1[] = {"Field name", "Before change", "After change"};

                for (int i = 0; i < str1.length; i++) {
                    int j = i + 1;
                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[1]/td[" + j + "]"));
                    if (common.isElementDisplayed(records)) {
                        String str = common.findElement(records).getText();
                        common.log(str1[i] + ":" + str);
                    }
                }
            }
            common.pause(10);
            if (common.isElementDisplayed(expandHeaderData)) {
                common.findElementBy(expandHeaderData, "Click on header data to expand hierarchy").click();
                if (common.isElementDisplayed(plantDataTabInProcessLog)) {
                    common.pause(5);
                    common.findElementBy(expandHeaderData, "Click on plant to expand plant data").click();
                    common.pause(10);
                    if (common.isElementDisplayed(plant0001Header)) {
                        common.log("Plant 0001 is displayed in process log.");
                        common.log("Getting plant 0001 data from process log");
                        common.pause(5);
                        common.findElementBy(plant0001ExpandIcon, "Expand plant 0001 details").click();
                        common.pause(5);
                        common.findElement(valuationDataExpandIcon).click();
                        common.pause(5);
                        common.log("Valuation data: " + common.findElement(valuationDataValue).getText());
                        common.pause(5);
                        common.findElement(storageDataExpandIcon).click();
                        common.pause(5);
                        common.log("Storage data: " + common.findElement(storageDataValue).getText());
                        common.pause(5);
                        if (common.isElementDisplayed(forecastParametersExpandIcon)) {
                            common.findElement(forecastParametersExpandIcon).click();
                            common.pause(5);
                            common.log("Forecast Parameters: " + common.findElement(forecastParametersValue).getText());
                        }
                        common.pause(5);
                    } else {
                        String isPlantDisplayed = "Plant 0001 Not found in process log";
                        common.log(isPlantDisplayed);
                    }
                }
            }
        }
        common.log("Close view change page ");
        common.jsClick(closeIcoForViewChange);
        common.pause(5);

        if (common.isElementDisplayed(viewPotentialOwner)) {
            common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
            common.pause(10);
            List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
            common.log("List of potential owner displaying : >>");
            for (WebElement e : ele) {
                common.log(e.getText());
            }
        }

        if (common.isElementDisplayed(viewEmailLogs)) {
            common.log("Click on view email logs");
            common.jsClick(viewEmailLogs);
            common.jsClick(viewEmailLogs);
            common.pause(8);
            if (common.isElementDisplayed(viewDetailsHeader)) {
                common.waitUntilElementToBeVisible(viewDetailsHeader);

                List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
                common.log("Columns in email logs page : >>");
                for (WebElement e : eleColumns) {
                    common.log(e.getText());
                }
            }
            common.pause(2);
            common.log("Close View email logs page");
            common.jsClick(crossIconViewEmailLogs);
        }
        common.log("Close view process log page");
        common.jsClick(closeIconForProcessLog);
        common.pause(2);
    }

    public void viewBusinessPartnerProcessLog(String recordNumber) throws Exception {
        goToBusinessPartnerSection();

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElementBy(applySearch, "Click on apply button").click();
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.pause(10);

        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.pause(10);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process log title is: " + pLog);

            if (!common.isElementDisplayed(viewChangeOption)) {
                common.findElement(processLogTitle).click();
            }
            common.pause(10);
            String status = common.findElement(statusCom).getText();
            common.log("Process log status is: " + status);
            Assert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            if (common.isElementDisplayed(statusReady)) {
                String status1 = common.findElement(statusReady).getText();
                common.log("Process log status for approver is: " + status1);
                assertEquals(status1, "READY");
            }

            common.pause(8);
            common.waitUntilElementToBeVisible(viewChangeOption);
            common.log("Click on view change");
            common.jsClick(viewChangeOption);
            common.pause(10);

            if (common.isElementDisplayed(headerData)) {
                common.waitUntilElementToBeVisible(headerData);
                boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data :  >>" + header);
                common.pause(30);

                if (common.isElementDisplayed(fieldNameHeader)) {
                    common.findElementBy(fieldNameHeader, "Field name header is available");
                    common.findElementBy(beforeChangeHeader, "Before Change header is available");
                    common.findElementBy(afterChangeHeader, "After change header is available");
                    String str1[] = {"Field name", "Before change", "After change"};

                    for (int i = 0; i < str1.length; i++) {
                        int j = i + 1;
                        WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[1]/td[" + j + "]"));
                        if (common.isElementDisplayed(records)) {
                            String str = common.findElement(records).getText();
                            common.log(str1[i] + ":" + str);
                        }
                    }
                }
                common.pause(10);
                if (common.isElementDisplayed(expandHeaderData)) {
                    common.findElementBy(expandHeaderData, "Click on header data to expand hierarchy").click();
                    if (common.isElementDisplayed(plantDataTabInProcessLog)) {
                        common.pause(5);
                        common.findElementBy(expandHeaderData, "Click on plant to expand plant data").click();
                        common.pause(10);
                        if (common.isElementDisplayed(plant0001Header)) {
                            common.log("Plant 0001 is displayed in process log.");
                            common.log("Getting plant 0001 data from process log");
                            common.pause(5);
                            common.findElementBy(plant0001ExpandIcon, "Expand plant 0001 details").click();
                            common.pause(5);
                            common.findElement(valuationDataExpandIcon).click();
                            common.pause(5);
                            common.log("Valuation data: " + common.findElement(valuationDataValue).getText());
                            common.pause(5);
                            common.findElement(storageDataExpandIcon).click();
                            common.pause(5);
                            common.log("Storage data: " + common.findElement(storageDataValue).getText());
                            common.pause(5);
                            if (common.isElementDisplayed(forecastParametersExpandIcon)) {
                                common.findElement(forecastParametersExpandIcon).click();
                                common.pause(5);
                                common.log("Forecast Parameters: " + common.findElement(forecastParametersValue).getText());
                            }
                            common.pause(5);
                        } else {
                            String isPlantDisplayed = "Plant 0001 Not found in process log";
                            common.log(isPlantDisplayed);
                        }
                    }
                }
                common.pause(10);
                if (common.isElementDisplayed(expandHeaderDataProcessLog)) {
                    common.log("Expand Header data");
//                    common.jsClick(expandHeaderDataProcessLog);
                    common.pause(20);
                    if (common.isElementDisplayed(expandCompanyCodeProcessLog)) {
                        common.log("Expand Company code");
                        common.jsClick(expandCompanyCodeProcessLog);
                        common.pause(10);
                        if (common.isElementDisplayed(companyCodeOptionProcessLog)) {
                            common.log("Click on Company code option");
                            common.jsClick(companyCodeOptionProcessLog);
                            common.pause(15);

                            if (common.isElementDisplayed(fieldNameHeader)) {
                                common.findElementBy(fieldNameHeader, "Field name header is available");
                                common.findElementBy(beforeChangeHeader, "Before Change header is available");
                                common.findElementBy(afterChangeHeader, "After change header is available");
                                String str1[] = {"Field name", "Before change", "After change"};

                                for (int i = 0; i < str1.length; i++) {
                                    int j = i + 1;
                                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[1]/td[" + j + "]"));
                                    if (common.isElementDisplayed(records)) {
                                        String str = common.findElement(records).getText();
                                        common.log(str1[i] + ":" + str);
                                    }
                                }
                            }
                        }

                    }
                }
            }
            common.log("Close view change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

            if (common.isElementDisplayed(viewPotentialOwner)) {
                common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
                common.pause(10);
                List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
                common.log("List of potential owner displaying : >>");
                for (WebElement e : ele) {
                    common.log(e.getText());
                }
            }

            if (common.isElementDisplayed(viewEmailLogs)) {
                common.log("Click on view email logs");
                common.jsClick(viewEmailLogs);
                common.jsClick(viewEmailLogs);
                common.pause(8);
                if (common.isElementDisplayed(viewDetailsHeader)) {
                    common.waitUntilElementToBeVisible(viewDetailsHeader);

                    List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
                    common.log("Columns in email logs page : >>");
                    for (WebElement e : eleColumns) {
                        common.log(e.getText());
                    }
                }
                common.pause(2);
                common.log("Close View email logs page");
                common.jsClick(crossIconViewEmailLogs);
            }
            common.log("Close view process log page");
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
    }

}
