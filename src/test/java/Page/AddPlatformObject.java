package Page;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.PlatformObjectEntity;
import Utils.Entity.UserCredential;
import Utils.Enums.UserLoginRole;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.poi.EmptyFileException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class AddPlatformObject extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;

    public AddPlatformObject(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        loginPage = new LoginPage(driver);
    }


    public void addNewPlatformObject() throws IOException, InterruptedException {

        XSSFSheet sheet = common.getDataFromExcelSheet("Workflow_9_TestCases");

        goToPlatformObject();

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Platform Object W9");
        common.findElement(platformObjectW9).click();

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(2).getCell(0).getStringCellValue());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        platformObjectEntity.setTextNumValue(sheet.getRow(2).getCell(1).getStringCellValue());
        common.log("Enter Text Numeric Value: " + platformObjectEntity.getTextNumValue());
        common.type(textNumValueInput, platformObjectEntity.getTextNumValue());

        platformObjectEntity.setTextDecimalValue(sheet.getRow(2).getCell(2).getStringCellValue());
        common.log("Enter Text Decimal Value: " + platformObjectEntity.getTextDecimalValue());
        common.type(textDecimalValueInput, platformObjectEntity.getTextDecimalValue());

        platformObjectEntity.setAutomationNumber(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + platformObjectEntity.getAutomationNumber());
        common.type(automationNumberWF9, platformObjectEntity.getAutomationNumber());

        platformObjectEntity.setListDropdownValue(sheet.getRow(2).getCell(3).getStringCellValue());
        common.log("Select List Dropdown");
        common.findElement(listDropdown).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        platformObjectEntity.setListDropdownMultiValue(sheet.getRow(2).getCell(4).getStringCellValue());
        common.log("Select List Dropdown Multi select");
        common.findElement(listDropdownMultiSelect).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown Multi select from Excel: " + platformObjectEntity.getListDropdownMultiValue());
        common.type(listDropdownMultiSelect, platformObjectEntity.getListDropdownMultiValue().split("--")[0].trim());
        common.waitUntilElementToBeVisible(multiDrpdwnOption1).click();

        common.log("Select Radio Button: " + sheet.getRow(2).getCell(5).getStringCellValue());
        common.findElement(yesRadioButton).click();

        common.log("Select Checkbox");
        common.findElement(checkboxInput).click();

        platformObjectEntity.setTextURL(sheet.getRow(2).getCell(7).getStringCellValue());
        common.log("Enter URL: " + platformObjectEntity.getTextURL());
        common.pause(3);
        common.scrollToElement(textURLInput);
        common.type(textURLInput, platformObjectEntity.getTextURL());

        platformObjectEntity.setTextDatePastDate(sheet.getRow(2).getCell(8).getStringCellValue());
        common.log("Enter Date Past Date: " + platformObjectEntity.getTextDatePastDate());
        common.type(datePastDateInput, platformObjectEntity.getTextDatePastDate());

        platformObjectEntity.setTextDateFutureDate(sheet.getRow(2).getCell(9).getStringCellValue());
        common.log("Enter Date Future Date: " + platformObjectEntity.getTextDateFutureDate());
        common.type(dateFutureDateInput, platformObjectEntity.getTextDateFutureDate());

        platformObjectEntity.setTextDateAndTimeFutureTime(sheet.getRow(2).getCell(11).getStringCellValue());
        common.log("Enter Date and Time Future Time: " + platformObjectEntity.getTextDateAndTimeFutureTime());
        common.type(dateAndTimeFutureTimeInput, platformObjectEntity.getTextDateAndTimeFutureTime());

        platformObjectEntity.setRichTextValue(sheet.getRow(2).getCell(13).getStringCellValue());
        common.log("Enter Rich Text Value: " + platformObjectEntity.getRichTextValue());
        common.type(richTextEditorInput, platformObjectEntity.getRichTextValue());

        platformObjectEntity.setEmailValue(sheet.getRow(2).getCell(14).getStringCellValue());
        common.log("Enter Email: " + platformObjectEntity.getEmailValue());
        common.type(emailInput, platformObjectEntity.getEmailValue());

        common.findElementBy(addTableRecord, "Click to add Grid record").click();
        common.waitUntilElementToBeVisible(gridDecimalValueInput);

        platformObjectEntity.setGridDecimalValue(sheet.getRow(2).getCell(15).getStringCellValue());
        common.log("Enter Grid Decimal Value: " + platformObjectEntity.getGridDecimalValue());
        common.type(gridDecimalValueInput, platformObjectEntity.getGridDecimalValue());

        common.log("Select Grid Radio Button: " + sheet.getRow(2).getCell(16).getStringCellValue());
        common.findElement(gridYesRadioButton).click();

        platformObjectEntity.setGridURL(sheet.getRow(2).getCell(17).getStringCellValue());
        common.log("Enter Grid URL: " + platformObjectEntity.getGridURL());
        common.type(gridURLInput, platformObjectEntity.getGridURL());

        platformObjectEntity.setGridListDropdown(sheet.getRow(2).getCell(18).getStringCellValue());
        common.log("Select Grid List Dropdown");
        common.findElement(gridListDropdown).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get Grid List Dropdown from Excel: " + platformObjectEntity.getGridListDropdown());
        common.type(gridListDropdown, platformObjectEntity.getGridListDropdown().split("--")[0].trim());
        common.pause(5);
        common.findElement(gridListDropdown).sendKeys(Keys.DOWN);
        common.findElement(gridListDropdown).sendKeys(Keys.ENTER);

        platformObjectEntity.setGridListDropdownMulti(sheet.getRow(2).getCell(19).getStringCellValue());
        common.log("Select Grid List Dropdown Multi select");
        common.findElement(gridListDropdownMultiselect).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log(
                "Get Grid List Dropdown Multi select from Excel: " + platformObjectEntity.getGridListDropdownMulti());
        common.type(gridListDropdownMultiselect, platformObjectEntity.getGridListDropdownMulti().split("--")[0].trim());
        common.pause(5);
        common.findElement(gridListDropdownMultiselect).sendKeys(Keys.DOWN);
        common.findElement(gridListDropdownMultiselect).sendKeys(Keys.ENTER);

        common.log("Select Grid Checkbox");
        common.findElement(gridCheckboxInput).click();

        platformObjectEntity.setGridDatePastDate(sheet.getRow(2).getCell(21).getStringCellValue());
        common.log("Enter Grid Date Past Date: " + platformObjectEntity.getGridDatePastDate());
        common.type(gridDatePastDateInput, platformObjectEntity.getGridDatePastDate());

        platformObjectEntity.setGridDateFutureDate(sheet.getRow(2).getCell(22).getStringCellValue());
        common.log("Enter Grid Date Future Date: " + platformObjectEntity.getGridDateFutureDate());
        common.type(gridDateFutureDateInput, platformObjectEntity.getGridDateFutureDate());

        platformObjectEntity.setGridEmail(sheet.getRow(2).getCell(23).getStringCellValue());
        common.log("Enter Grid Email: " + platformObjectEntity.getGridEmail());
        common.type(gridEmailInput, platformObjectEntity.getGridEmail());

        platformObjectEntity.setGridChar(sheet.getRow(2).getCell(24).getStringCellValue());
        common.log("Enter Grid CHAR: " + platformObjectEntity.getGridChar());
        common.type(gridCharInput, platformObjectEntity.getGridChar());

        platformObjectEntity.setGridNumValue(sheet.getRow(2).getCell(25).getStringCellValue());
        common.log("Enter Grid Numeric Value: " + platformObjectEntity.getGridNumValue());
        common.type(gridNumValueInput, platformObjectEntity.getGridNumValue());

        common.log("Click on save button");
        gridValueSave.click();

        platformObjectEntity.setGridChar(sheet.getRow(3).getCell(24).getStringCellValue());
        common.waitUntilElementToBeVisible(gridCharTabelInput);
        common.log("Enter Grid Char Value: " + platformObjectEntity.getGridChar());
        common.type(gridCharTabelInput, platformObjectEntity.getGridChar());

        platformObjectEntity.setGridListDropdown(sheet.getRow(3).getCell(18).getStringCellValue());
        common.waitUntilElementToBeVisible(gridListDropDowneInput);
        common.log("Enter Grid List Dropedown Value: " + platformObjectEntity.getGridListDropdown());
        common.type(gridListDropDowneInput, platformObjectEntity.getGridListDropdown().split("--")[0].trim());
        common.waitUntilElementToBeVisible(listDrpdwnOption2).click();

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    public void viewProcessLog(SoftAssert softAssert) throws Exception {
        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, platformObjectEntity.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(processLogTitle);
        common.pause(5);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();
            common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);

            common.log("Click on view email logs");

            common.findElement(viewEmailLogs).click();
            common.pause(10);
            common.waitUntilElementToBeVisible(viewDetailsHeader);

            List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
            common.log("Columns in email logs page : >>");
            for (WebElement e : eleColumns) {
                common.log("Value is: " + e.getText());
            }
            common.log("Close View email logs page ");
            common.jsClick(crossIconViewEmailLogs);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.jsClick(closeIconForProcessLog);
        }
    }

    public void viewProcessLogInReauthentication(SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(firstRecord);
        common.refreshPage();
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Search created record by automation number: " + platformObjectEntity.getAutomationNumber());
        common.type(searchButton, platformObjectEntity.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.log("Click on apply");
        common.jsClick(applyButton);
        common.pause(70);

        platformObjectEntity.setRecordNumber(getRecordNumber.getText());
        common.log("User record id is: " + platformObjectEntity.getRecordNumber());
        common.pause(20);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(processLogTitle);
        common.pause(5);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();
            common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.jsClick(closeIconForProcessLog);
        }
    }

    public void verifyDetailsOnSummaryPage(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(firstRecord);
        common.refreshPage();
        common.pause(50);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Search created record by record number: " + platformObjectEntity.getRecordNumber());
        common.type(searchButton, platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.log("Click on apply");
        common.jsClick(applyButton);
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        common.log("Click on Platform Object W9 option");
        common.waitUntilElementToBeVisible(platformObjectW9).click();
        common.pause(5);

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        common.pause(10);
        common.log("TEXT CHAR value: " + textCharInput.getAttribute("value") + "," + platformObjectEntity.getTextChar());
        softAssert.assertEquals(textCharInput.getAttribute("value"), platformObjectEntity.getTextChar(),
                "Assertion Failed for TEXT CHAR");

        common.log("Text Numeric Value: " + textNumValueInput.getAttribute("value") + "," + platformObjectEntity.getTextNumValue());
        softAssert.assertEquals(textNumValueInput.getAttribute("value"), platformObjectEntity.getTextNumValue(),
                "Assertion Failed for text Numeric Value");

        common.log("Text Decimal Value: " + textDecimalValueInput.getAttribute("value") + "," + platformObjectEntity.getTextDecimalValue());
        softAssert.assertEquals(textDecimalValueInput.getAttribute("value"), platformObjectEntity.getTextDecimalValue(),
                "Assertion Failed for Text Decimal Value");

        common.log("List Dropdown Value: " + listDropdown.getAttribute("value") + "," + platformObjectEntity.getListDropdownValue());
        softAssert.assertEquals(listDropdown.getAttribute("value"), platformObjectEntity.getListDropdownValue(),
                "Assertion Failed for List Dropdown");

        //		softAssert.assertEquals(multiListDropdownSelected.getText(), platformObjectEntity.getListDropdownMultiValue(),
        //				"Assertion Failed for List Dropdown Multi select");

        softAssert.assertTrue(yesRadioButton.getAttribute("class").contains("checked"), "Assertion Failed for Radio");

        softAssert.assertTrue(checkboxInput.getAttribute("class").contains("checked"), "Assertion Failed for Checkbox");

        common.log("Text URL Value: " + textURLInput.getAttribute("value") + "," + platformObjectEntity.getTextURL());
        softAssert.assertEquals(textURLInput.getAttribute("value"), platformObjectEntity.getTextURL(),
                "Assertion Failed for URL");

        common.log("Date Past Date Value: " + datePastDateInput.getAttribute("value") + "," + platformObjectEntity.getTextDatePastDate());
        softAssert.assertEquals(datePastDateInput.getAttribute("value"), platformObjectEntity.getTextDatePastDate(),
                "Assertion Failed for Date Past Date");

        common.log("Date Future Date Value: " + dateFutureDateInput.getAttribute("value") + "," + platformObjectEntity.getTextDateFutureDate());
        softAssert.assertEquals(dateFutureDateInput.getAttribute("value"), platformObjectEntity.getTextDateFutureDate(),
                "Assertion Failed for Date Future Date");

        common.pause(20);

        common.waitUntilElementToBeVisible(dateAndTimeFutureTimeInput);

        //		softAssert.assertEquals(dateAndTimeFutureTimeInput.getAttribute("value").replaceAll("\\s", ""),
        //				platformObjectEntity.getTextDateAndTimeFutureTime(), "Assertion Failed for Date and Time Future Time");

        softAssert.assertEquals(richTextEditorInput.getText(), platformObjectEntity.getRichTextValue(),
                "Assertion Failed for Rich Text Editor");

        common.log("Email Value: " + emailInput.getAttribute("value") + "," + platformObjectEntity.getEmailValue());
        softAssert.assertEquals(emailInput.getAttribute("value"), platformObjectEntity.getEmailValue(),
                "Assertion Failed for Email");

        //		softAssert.assertEquals(gridCharTabelInput.getAttribute("value"), platformObjectEntity.getGridChar(),
        //				"Assertion Failed for Grid CHAR");

        common.pause(20);
        common.log("Get grid decimal value");
        common.waitUntilElementToBeVisible(gridDecimalValueText);
        common.log("Grid Decimal Value: " + gridDecimalValueText.getAttribute("value") + "," + platformObjectEntity.getGridDecimalValue());
        softAssert.assertEquals(gridDecimalValueText.getAttribute("value"), platformObjectEntity.getGridDecimalValue(),
                "Assertion Failed for Grid Decimal Value");

        softAssert.assertTrue(gridSelectedYesRadioButton.getAttribute("class").contains("checked"),
                "Assertion Failed for Radio");

        common.log("Grid URL Value: " + gridUrlText.getAttribute("value") + "," + platformObjectEntity.getGridURL());
        softAssert.assertEquals(gridUrlText.getAttribute("value"), platformObjectEntity.getGridURL(),
                "Assertion Failed for Grid URL");

        //		softAssert.assertEquals(gridListDropDowneInput.getAttribute("value"),
        //				platformObjectEntity.getGridListDropdown(), "Assertion Failed for Grid List Dropdown");

        //		softAssert.assertEquals(gridListDropdownMultiSelectText.getText().trim(),
        //				platformObjectEntity.getGridListDropdownMulti(),
        //				"Assertion Failed for Grid List Dropdown Multi select");

        softAssert.assertTrue(gridSelectedCheckbox.getAttribute("class").contains("checked"),
                "Assertion Failed for Checkbox");

        softAssert.assertEquals(gridDatePastDateText.getAttribute("value"), platformObjectEntity.getGridDatePastDate(),
                "Assertion Failed for Grid Date Past Date");

        softAssert.assertEquals(gridDateFutureDateText.getAttribute("value"),
                platformObjectEntity.getGridDateFutureDate(), "Assertion Failed for Grid Date Future Date");

        common.log("Grid Email Value: " + gridEmailText.getAttribute("value") + "," + platformObjectEntity.getGridEmail());
        softAssert.assertEquals(gridEmailText.getAttribute("value"), platformObjectEntity.getGridEmail(),
                "Assertion Failed for Grid Email");

        common.log("Grid Numeric Value: " + gridNumericValueText.getAttribute("value") + "," + platformObjectEntity.getGridNumValue());
        softAssert.assertEquals(gridNumericValueText.getAttribute("value"), platformObjectEntity.getGridNumValue(),
                "Assertion Failed for Grid Numeric Value");

        common.findElementBy(closeBtn, "Click on close icon").click();
    }

    public void saveAsDraft() {
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.log("Click on drop down");
        common.waitUntilElementToBeVisible(approveDropDownIcon);
        common.jsClick(approveDropDownIcon);

        common.log("Click on save as draft");
        common.waitUntilElementToBeVisible(draft).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(myReqTab);
    }

    public void enableReauthentication() {
        common.log("Click on Flows");
        common.waitUntilElementToBeVisible(flowTab).click();
        common.jsClick(flowTab);
        common.pause(10);

        if (!common.isElementDisplayed(searchFlowField))
        {
            common.jsClick(flowTab);
            common.pause(10);
            common.log("Click on Flows again");
        }

        common.waitUntilElementToBeVisible(searchFlowField);
        common.type(searchFlowField, "Object Platform WF9");
        common.pause(10);

        common.log("Click on Object Platform WF9 Flow");
        common.waitUntilElementToBeVisible(platformObjectFlow);
        Actions action = new Actions(driver);
        action.moveToElement(platformObjectFlow).click().perform();
        common.pause(10);
        common.waitUntilElementToBeVisible(initiatorTabOnFlows);
        common.pause(10);
        if (!Boolean.parseBoolean(
                common.waitUntilElementToBeVisible(reauthenticationStatus).getAttribute("aria-checked"))) {
            common.findElementBy(reauthenticationToggle, "Enable Re-authentication").click();

            String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
            common.log("Message display:  " + successStr);
        }
        common.pause(5);
        common.findElementBy(closeFlowSidesheet, "Click on close icon").click();
        common.pause(5);
    }

    public void approveUsingApprover() throws IOException {
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(actionIconInbox);
        common.findElementBy(actionIconInbox, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.pause(20);
        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);

        common.waitUntilElementToBeVisible(inboxMenu);
    }

    public void approveUsingReviewerInbox() throws IOException {
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(actionIconInbox);
        common.findElementBy(actionIconInbox, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);

        common.waitUntilElementToBeVisible(inboxMenu);
    }

    public void approveFromMyRequestsWorkflow9() throws IOException, InterruptedException {
        common.log("Click on My Requests");
        common.waitUntilElementToBeVisible(myReqTab).click();

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn).click();

        common.waitUntilElementToBeVisible(textCharInput);

        XSSFSheet sheet = common.getDataFromExcelSheet("Workflow_9_TestCases");

        platformObjectEntity.setTextDateAndTimeFutureTime(sheet.getRow(3).getCell(11).getStringCellValue());
        common.log("Enter Date and Time Future Time: " + platformObjectEntity.getTextDateAndTimeFutureTime());
        common.type(dateAndTimeFutureTimeInput, platformObjectEntity.getTextDateAndTimeFutureTime());

        common.findElementBy(approveButton, "Click on Approve Button").click();

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    public void goToPlatformObject() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);

        common.type(search, "Platform Object");
        common.waitUntilElementToBeVisible(platformObject);
        common.findElement(platformObject).click();
        common.pause(10);
    }

    public void disableReauthentication() {
        common.log("Click on Flows");
        common.waitUntilElementToBeVisible(flowTab).click();
        common.pause(5);
        common.waitUntilElementToBeVisible(searchFlowField);
        common.type(searchFlowField, "Object Platform WF9");
        common.pause(10);
        common.log("Click on Object Platform WF9 Flow");
        common.waitUntilElementToBeVisible(platformObjectFlow);
        Actions action = new Actions(driver);
        action.moveToElement(platformObjectFlow).click().perform();
        common.pause(10);
        common.waitUntilElementToBeVisible(initiatorTabOnFlows);
        if (Boolean.parseBoolean(
                common.waitUntilElementToBeVisible(reauthenticationStatus).getAttribute("aria-checked"))) {
            common.log("Disable Re-authentication");
            common.jsClick(reauthenticationToggle);

//            String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//            common.log("Message display:  " + successStr);
        }
        common.pause(10);
        common.findElementBy(closeFlowSidesheet, "Click on close icon").click();
        common.pause(5);
    }

    public void addNewPlatformObjectWithReauthentication() throws IOException, InterruptedException {

        XSSFSheet sheet = common.getDataFromExcelSheet("Workflow_9_TestCases");

        goToPlatformObject();

        common.waitUntilElementToBeVisible(viewDropDownIcon);
        // select default view if it is not already selected
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);

        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Platform Object W9");
        common.findElement(platformObjectW9).click();

        common.waitUntilElementToBeVisible(textCharInput);

        platformObjectEntity.setTextChar(sheet.getRow(2).getCell(0).getStringCellValue());
        common.log("Enter TEXT CHAR: " + platformObjectEntity.getTextChar());
        common.findElement(textCharInput).sendKeys(platformObjectEntity.getTextChar());

        platformObjectEntity.setTextNumValue(sheet.getRow(2).getCell(1).getStringCellValue());
        common.log("Enter Text Numeric Value: " + platformObjectEntity.getTextNumValue());
        common.type(textNumValueInput, platformObjectEntity.getTextNumValue());

        platformObjectEntity.setTextDecimalValue(sheet.getRow(2).getCell(2).getStringCellValue());
        common.log("Enter Text Decimal Value: " + platformObjectEntity.getTextDecimalValue());
        common.type(textDecimalValueInput, platformObjectEntity.getTextDecimalValue());

        platformObjectEntity.setAutomationNumber(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + platformObjectEntity.getAutomationNumber());
        common.type(automationNumberWF9, platformObjectEntity.getAutomationNumber());

        platformObjectEntity.setListDropdownValue(sheet.getRow(2).getCell(3).getStringCellValue());
        common.log("Select List Dropdown");
        common.jsClick(listDropdown);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown from Excel: " + platformObjectEntity.getListDropdownValue());
        common.type(listDropdown, platformObjectEntity.getListDropdownValue().split("--")[0].trim());
        common.pause(5);
        common.findElement(listDropdown).sendKeys(Keys.DOWN);
        common.findElement(listDropdown).sendKeys(Keys.ENTER);

        platformObjectEntity.setListDropdownMultiValue(sheet.getRow(2).getCell(4).getStringCellValue());
        common.log("Select List Dropdown Multi select");
        common.findElement(listDropdownMultiSelect).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get List Dropdown Multi select from Excel: " + platformObjectEntity.getListDropdownMultiValue());
        common.type(listDropdownMultiSelect, platformObjectEntity.getListDropdownMultiValue().split("--")[0].trim());
        common.pause(10);
        common.waitUntilElementToBeVisible(multiDrpdwnOption1).click();

        common.log("Select Radio Button: " + sheet.getRow(2).getCell(5).getStringCellValue());
        common.findElement(yesRadioButton).click();

        common.log("Select Checkbox");
        common.findElement(checkboxInput).click();

        platformObjectEntity.setTextURL(sheet.getRow(2).getCell(7).getStringCellValue());
        common.log("Enter URL: " + platformObjectEntity.getTextURL());
        common.pause(3);
        common.scrollToElement(textURLInput);
        common.type(textURLInput, platformObjectEntity.getTextURL());

        platformObjectEntity.setTextDatePastDate(sheet.getRow(2).getCell(8).getStringCellValue());
        common.log("Enter Date Past Date: " + platformObjectEntity.getTextDatePastDate());
        common.type(datePastDateInput, platformObjectEntity.getTextDatePastDate());
        common.findElement(datePastDateInput).sendKeys(Keys.ENTER);
        common.pause(5);

        platformObjectEntity.setTextDateFutureDate(sheet.getRow(2).getCell(9).getStringCellValue());
        common.log("Enter Date Future Date: " + platformObjectEntity.getTextDateFutureDate());
        common.type(dateFutureDateInput, platformObjectEntity.getTextDateFutureDate());
        common.findElement(dateFutureDateInput).sendKeys(Keys.ENTER);
        common.pause(10);

        //String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        platformObjectEntity.setTextDateAndTimeFutureTime(sheet.getRow(2).getCell(11).getStringCellValue());
        common.log("Enter Date and Time Future Time: " + platformObjectEntity.getTextDateAndTimeFutureTime());
        common.type(dateAndTimeFutureTimeInput, platformObjectEntity.getTextDateAndTimeFutureTime());
        common.pause(10);
        common.log("Open Calender View for Date and Time Future Time");
        common.jsClick(calenderView);
        common.pause(5);
        common.jsClick(calenderView);
        common.pause(10);
        common.waitUntilElementToBeVisible(selectDateTwentyEight);
        common.log("Select 28 date");
        common.jsClick(selectDateTwentyEight);
        common.pause(10);
        common.log("Enter hours and minutes");
        common.type(inputHrs, "12");
        common.type(inputMins, "25");
        common.pause(5);
        common.findElement(inputMins).sendKeys(Keys.TAB);
        common.pause(10);


        platformObjectEntity.setRichTextValue(sheet.getRow(2).getCell(13).getStringCellValue());
        common.log("Enter Rich Text Value: " + platformObjectEntity.getRichTextValue());
        common.type(richTextEditorInput, platformObjectEntity.getRichTextValue());

        platformObjectEntity.setEmailValue(sheet.getRow(2).getCell(14).getStringCellValue());
        common.log("Enter Email: " + platformObjectEntity.getEmailValue());
        common.type(emailInput, platformObjectEntity.getEmailValue());
        common.pause(10);

        common.log("Click to add Grid record");
        common.scrollToElement(addTableRecord);
        common.jsClick(addTableRecord);
        common.pause(10);
        common.waitUntilElementToBeVisible(gridDecimalValueInput);

        platformObjectEntity.setGridDecimalValue(sheet.getRow(2).getCell(15).getStringCellValue());
        common.log("Enter Grid Decimal Value: " + platformObjectEntity.getGridDecimalValue());
        common.type(gridDecimalValueInput, platformObjectEntity.getGridDecimalValue());
        common.pause(10);

        common.log("Select Grid Radio Button: " + sheet.getRow(2).getCell(16).getStringCellValue());
        common.jsClick(gridYesRadioButton);
        //	common.jsClick(gridYesRadioButton);

        platformObjectEntity.setGridURL(sheet.getRow(2).getCell(17).getStringCellValue());
        common.log("Enter Grid URL: " + platformObjectEntity.getGridURL());
        common.type(gridURLInput, platformObjectEntity.getGridURL());

        platformObjectEntity.setGridListDropdown(sheet.getRow(2).getCell(18).getStringCellValue());
        if (common.isElementDisplayed(gridListDropdown)) {
            common.log("Select Grid List Dropdown");
            common.jsClick(gridListDropdown);
            common.log("Get Grid List Dropdown from Excel: " + platformObjectEntity.getGridListDropdown());
            common.type(gridListDropdown, platformObjectEntity.getGridListDropdown().split("--")[0].trim());
            common.pause(5);
            common.waitUntilElementToBeVisible(dropValue1);
            common.findElement(gridListDropdown).sendKeys(Keys.DOWN);
            common.findElement(gridListDropdown).sendKeys(Keys.ENTER);
        }
        common.pause(10);

        platformObjectEntity.setGridListDropdownMulti(sheet.getRow(2).getCell(19).getStringCellValue());
        common.log("Select Grid List Dropdown Multi select");
        common.jsClick(gridListDropdownMultiselect);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log(
                "Get Grid List Dropdown Multi select from Excel: " + platformObjectEntity.getGridListDropdownMulti());
        common.type(gridListDropdownMultiselect, platformObjectEntity.getGridListDropdownMulti().split("--")[0].trim());
        common.pause(5);
        common.findElement(gridListDropdownMultiselect).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(gridListDropdownMultiselect).sendKeys(Keys.ENTER);
        common.pause(5);

        common.log("Select Grid Checkbox");
        common.jsClick(gridCheckboxInput);
        common.pause(10);

        platformObjectEntity.setGridDatePastDate(sheet.getRow(2).getCell(21).getStringCellValue());
        common.log("Enter Grid Date Past Date: " + platformObjectEntity.getGridDatePastDate());
        common.type(gridDatePastDateInput, platformObjectEntity.getGridDatePastDate());
        common.findElement(gridDatePastDateInput).sendKeys(Keys.ENTER);
        common.pause(5);

        platformObjectEntity.setGridDateFutureDate(sheet.getRow(2).getCell(22).getStringCellValue());
        common.log("Enter Grid Date Future Date: " + platformObjectEntity.getGridDateFutureDate());
        common.type(gridDateFutureDateInput, platformObjectEntity.getGridDateFutureDate());
        common.findElement(gridDateFutureDateInput).sendKeys(Keys.ENTER);
        common.pause(5);

        platformObjectEntity.setGridEmail(sheet.getRow(2).getCell(23).getStringCellValue());
        common.log("Enter Grid Email: " + platformObjectEntity.getGridEmail());
        common.type(gridEmailInput, platformObjectEntity.getGridEmail());

        platformObjectEntity.setGridChar(sheet.getRow(2).getCell(24).getStringCellValue());
        common.log("Enter Grid CHAR: " + platformObjectEntity.getGridChar());
        common.type(gridCharInput, platformObjectEntity.getGridChar());

        //code commented because it's auto populating
//        platformObjectEntity.setGridNumValue(sheet.getRow(2).getCell(25).getStringCellValue());
//        common.log("Enter Grid Numeric Value: " + platformObjectEntity.getGridNumValue());
//        common.type(gridNumValueInput, platformObjectEntity.getGridNumValue());

        common.pause(10);
        common.log("Click on save button");
        common.jsClick(gridValueSave);
        common.pause(10);

        platformObjectEntity.setGridChar1(sheet.getRow(3).getCell(24).getStringCellValue());
        common.waitUntilElementToBeVisible(gridCharTabelInput);
        common.log("Enter Grid Char Value: " + platformObjectEntity.getGridChar1());
        common.jsClick(gridCharTabelInput);
        common.findElement(gridCharTabelInput).clear();
        common.pause(5);
        common.type(gridCharTabelInput, platformObjectEntity.getGridChar1());
        common.pause(10);

        platformObjectEntity.setGridListDropdown1(sheet.getRow(3).getCell(18).getStringCellValue());
        common.waitUntilElementToBeVisible(gridListDropDowneInput);
        common.log("Enter Grid List Dropdown Value: " + platformObjectEntity.getGridListDropdown1());
        common.jsClick(gridListDropDowneInput);
        common.findElement(gridListDropDowneInput).clear();
        common.pause(5);
        common.type(gridListDropDowneInput, platformObjectEntity.getGridListDropdown1());
        common.pause(10);
        common.waitUntilElementToBeVisible(listDrpdwnOption2).click();

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);
        common.pause(10);

        UserCredential userCredential = authenticationService.getCredentials(UserLoginRole.INITIATOR, environmentName);

        common.waitUntilElementToBeVisible(usernameReauthentication);
        common.log("Enter username for Re-authentication: " + userCredential.getUsername());
        common.type(usernameReauthentication, userCredential.getUsername());
        common.log("Enter password for Re-authentication: " + userCredential.getPassword());
        common.type(passwordReauthentication, userCredential.getPassword());
        common.log("Click on Confirm button");
        common.jsClick(confirmButton);
        //common.waitForURLChangeFrom(driver.getCurrentUrl());
        common.pause(20);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void approveFromMyRequestsWithReauthentication() throws IOException, InterruptedException {
        common.log("Click on My Requests");
        common.pause(50);
        common.waitForElementToBeClickable(driver, myReqTab, 250).click();

        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.findElementBy(firstIconMyRequestTab, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn).click();

        common.waitUntilElementToBeVisible(textCharInput);

        XSSFSheet sheet = common.getDataFromExcelSheet("Workflow_9_TestCases");


        platformObjectEntity.setTextDateAndTimeFutureTime(sheet.getRow(3).getCell(11).getStringCellValue());
        common.log("Enter Date and Time Future Time: " + platformObjectEntity.getTextDateAndTimeFutureTime());
        common.type(dateAndTimeFutureTimeInput, platformObjectEntity.getTextDateAndTimeFutureTime());
        common.pause(10);
        common.log("Open Calender View to enter time");
        common.jsClick(calenderView);
        common.pause(10);
        common.jsClick(calenderView);
        common.pause(10);
        common.type(inputHrs, "12");
        common.type(inputMins, "25");
        common.findElement(inputMins).sendKeys(Keys.TAB);
        common.pause(10);

        common.findElementBy(approveButton, "Click on Approve Button").click();
        common.pause(40);

        UserCredential userCredential = authenticationService.getCredentials(UserLoginRole.REVIEWER, environmentName);

        common.waitUntilElementToBeVisible(usernameReauthentication);
        common.log("Enter username for Re-authentication: " + userCredential.getUsername());
        common.type(usernameReauthentication, userCredential.getUsername());
        common.log("Enter password for Re-authentication: " + userCredential.getPassword());
        common.type(passwordReauthentication, userCredential.getPassword());
        common.findElementBy(confirmButton, "Click on Confirm button").click();
        common.pause(10);

        //common.waitForURLChangeFrom(driver.getCurrentUrl());
        common.waitUntilElementToBeInvisible(headerData);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 30);
        common.log("Data tab verified");
    }

    public void approveUsingApproverWithReauthentication() throws IOException {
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
        common.pause(10);

        //		common.log("Click on drop down");
        //		common.waitUntilElementToBeVisible(approveDropDownIcon).click();

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();
        common.pause(30);

        UserCredential userCredential = authenticationService.getCredentials(UserLoginRole.APPROVER, environmentName);

        common.waitUntilElementToBeVisible(usernameReauthentication);
        common.log("Enter username for Re-authentication: " + userCredential.getUsername());
        common.type(usernameReauthentication, userCredential.getUsername());
        common.log("Enter password for Re-authentication: " + userCredential.getPassword());
        common.type(passwordReauthentication, userCredential.getPassword());
        common.findElementBy(confirmButton, "Click on Confirm button").click();
        common.waitForURLChangeFrom(driver.getCurrentUrl());
        common.pause(20);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitForElementToBeClickable(driver, inboxMenu, 20);
        //		common.pause(10);
    }

    public void addNewPlatformObjectGrid() throws IOException, InterruptedException, AWTException {
        goToPlatformObject();

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_530");
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Platform Object grid flow");
        common.findElement(platformObjectGridFlow).click();
        common.pause(10);

        common.log("<b>Verifying default loaded grid</b>");
        common.waitUntilElementToBeVisible(gridListDropdownDefaultValue);
        common.log("Default loaded value of Grid List Dropdown field: " + gridListDropdownDefaultValue.getAttribute("value"));

        common.log("<b>Verifying uploading same attachments 2 times</b>");
        common.log("Click on browse");
        StringSelection s = new StringSelection(new File("uploads\\test.png").getAbsolutePath());

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
        common.log("Click on browse button");
        common.waitUntilElementToBeVisible(browseAttachmentGrid).click();
        common.pause(20);
        Robot r = new Robot();
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(20);

        common.waitUntilElementToBeVisible(uploadedAttachmentRow);
        common.log("Verified uploaded attachment");

        common.log("Click on + icon for second attachment");
        common.pause(20);
        Actions actions = new Actions(driver);
        actions.moveToElement(plusIconForAddSecondAttachment).click().perform();
        common.pause(20);

        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);

        common.log("For not coming validation bug already added");

        common.log("Default grid URL: " + gridURLInputDefault.getText());
        common.jsClick(gridURLInputDefault);
        common.pause(10);
        common.findElement(gridURLInputDefault).sendKeys(Keys.CONTROL, "a");
        common.findElement(gridURLInputDefault).sendKeys(Keys.DELETE);
        common.log("Enter URL: www.prospecta.com");
        common.type(gridURLInputDefault, "www.prospecta.com");
        common.pause(5);
        common.log("Go to the url");
        common.jsClick(gridUrlExtractIcon);
        common.pause(20);
        String strCurrentWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }

        common.pause(10);
        common.findElement(logoProspecta);
        common.log("Verified prospecta logo");
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_W);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyRelease(KeyEvent.VK_W);
        common.pause(10);

        driver.switchTo().window(strCurrentWindow);
        common.pause(5);

        common.log("Default grid decimal value: " + gridDecimalInput.getAttribute("value"));
        gridDecimalInput.sendKeys(Keys.CONTROL, "a");
        gridDecimalInput.sendKeys(Keys.DELETE);
        common.type(gridDecimalInput, "20.1");

        common.log("Select Grid radio button YES");
        common.jsClick(gridRadioButtonYes);

        common.log("Default grid list dropdown multiselect value: " + gridListDropMultiValue.getText());
        common.log("Default grid Rich Text editor value: " + richTextEditorValue.getText());

        common.log("Default grid email value: " + gridEmailInputDefault.getAttribute("value"));
        common.jsClick(gridEmailInputDefault);
        gridEmailInputDefault.sendKeys(Keys.CONTROL, "a");
        gridEmailInputDefault.sendKeys(Keys.DELETE);
        common.log("Enter email: test@yopmail.com");
        gridEmailInputDefault.sendKeys("test@yopmail.com");

        common.log("Default grid CHAR value: " + gridCHarInput.getAttribute("value"));

        common.log("Select Grid Date Past Date");
        common.jsClick(gridDatePastDateField);
        common.pause(10);
        common.jsClick(prevMonthIcon);
        common.pause(5);
        common.jsClick(select10thDate);
        common.pause(10);

        common.log("Select Date Future Date");
        common.jsClick(dateFutureDateField);
        common.pause(10);
        common.jsClick(nextMonthIcon);
        common.pause(5);
        common.jsClick(select10thDate);
        common.pause(10);

        common.log("Select Date Time Past Date");
        common.jsClick(dateTimePastDateField);
        common.pause(10);
        common.jsClick(prevMonthIcon);
        common.pause(5);
        common.jsClick(select10thDate);
        common.pause(10);

        common.log("Select Date Time Future Date");
        common.jsClick(dateTimeFutureDateField);
        common.pause(10);
        common.jsClick(nextMonthIcon);
        common.pause(5);
        common.jsClick(select10thDate);
        common.pause(10);

        common.log("Click to add Grid record + icon");
        common.waitUntilElementToBeVisible(addTableRecord);
        common.jsClick(addTableRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(gridDecimalValueInput);

        platformObjectEntity
                .setAttachmentRequestType(new File(sheet.getRow(1).getCell(0).getStringCellValue()).getAbsolutePath());
        common.log("Upload attachment request type:");
        attachmentReqType.sendKeys(platformObjectEntity.getAttachmentRequestType());

        platformObjectEntity.setGridDecimalValue(sheet.getRow(1).getCell(1).getStringCellValue());
        common.log("Enter Grid Decimal Value: " + platformObjectEntity.getGridDecimalValue());
        common.type(gridDecimalValueInput, platformObjectEntity.getGridDecimalValue());

        common.log("Select Yes Grid Radio Button: " + sheet.getRow(1).getCell(2).getStringCellValue());
        common.findElement(gridYesRadioButton).click();
        common.jsClick(gridYesRadioButton);

        common.log("Select Grid Checkbox");
        common.findElement(gridCheckboxInput).click();

        platformObjectEntity.setGridListDropdown(sheet.getRow(1).getCell(4).getStringCellValue());
        common.log("Select Grid List Dropdown");
        common.findElement(gridListDropdown).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get Grid List Dropdown from Excel: " + platformObjectEntity.getGridListDropdown());
        common.type(gridListDropdown, platformObjectEntity.getGridListDropdown().split("--")[0].trim());
        common.pause(5);
        common.findElement(gridListDropdown).sendKeys(Keys.DOWN);
        common.findElement(gridListDropdown).sendKeys(Keys.ENTER);

        platformObjectEntity.setGridListDropdownMulti(sheet.getRow(1).getCell(5).getStringCellValue());
        common.log("Select Grid List Dropdown Multi select");
        common.findElement(gridListDropdownMultiselect).click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.log(
                "Get Grid List Dropdown Multi select from Excel: " + platformObjectEntity.getGridListDropdownMulti());
        common.type(gridListDropdownMultiselect, platformObjectEntity.getGridListDropdownMulti().split("--")[0].trim());
        common.pause(5);
        common.findElement(gridListDropdownMultiselect).sendKeys(Keys.DOWN);
        common.findElement(gridListDropdownMultiselect).sendKeys(Keys.ENTER);

        platformObjectEntity.setGridRichTextValue(sheet.getRow(1).getCell(6).getStringCellValue());
        common.log("Enter Grid Rich Text Value: " + platformObjectEntity.getGridRichTextValue());
        common.type(gridRichTextEditor, platformObjectEntity.getGridRichTextValue());

        platformObjectEntity
                .setAttachmentDataRelated(new File(sheet.getRow(1).getCell(7).getStringCellValue()).getAbsolutePath());
        common.log("Upload attachment data related:");
        attachmentDataRelated.sendKeys(platformObjectEntity.getAttachmentDataRelated());

        platformObjectEntity.setGridEmail(sheet.getRow(1).getCell(8).getStringCellValue());
        common.log("Enter Grid Email: " + platformObjectEntity.getGridEmail());
        common.type(gridEmailInput, platformObjectEntity.getGridEmail());

        platformObjectEntity.setGridChar(sheet.getRow(1).getCell(9).getStringCellValue());
        common.log("Enter Grid CHAR: " + platformObjectEntity.getGridChar());
        common.type(gridCharInput, platformObjectEntity.getGridChar());

        common.pause(10);
        platformObjectEntity.setGridDatePastDate(sheet.getRow(1).getCell(10).getStringCellValue());
        common.log("Enter Grid Date Past Date: " + platformObjectEntity.getGridDatePastDate());
        common.type(gridDatePastDateInput, platformObjectEntity.getGridDatePastDate());
        gridDatePastDateInput.sendKeys(Keys.ENTER);

        common.pause(10);
        platformObjectEntity.setGridDateFutureDate(sheet.getRow(1).getCell(11).getStringCellValue());
        common.log("Enter Grid Date Future Date: " + platformObjectEntity.getGridDateFutureDate());
        common.type(gridDateFutureDateInput, platformObjectEntity.getGridDateFutureDate());
        gridDateFutureDateInput.sendKeys(Keys.ENTER);

        // grid time

        common.pause(10);
        common.findElement(disabledDateTimeFutureDate);
        common.log("<b>Verified Date Time Future Date is disabled</b>");
//        platformObjectEntity.setGridDateAndTimeFutureTime(sheet.getRow(1).getCell(14).getStringCellValue());
//        common.log("Enter Date and Time Future Time: " + platformObjectEntity.getGridDateAndTimeFutureTime());
//        common.type(gridDateTimeFutureDateInput, platformObjectEntity.getGridDateAndTimeFutureTime());
//        gridDateTimeFutureDateInput.sendKeys(Keys.ENTER);

        platformObjectEntity.setGridURL(sheet.getRow(1).getCell(15).getStringCellValue());
        common.log("Enter Grid URL: " + platformObjectEntity.getGridURL());
        common.type(gridURLInput, platformObjectEntity.getGridURL());

        common.log("Click on save button");
        gridValueSave.click();
        common.pause(10);
    }

    public void submitAndSaveTheRecord(SoftAssert softAssert) {
        common.log("Select grid radio button Yes");
        common.jsClick(yesGridRadioButton);

        common.log("Add grid time and apply");
        common.jsClick(gridTimeField);
        common.pause(10);
        common.jsClick(hoursField);
        hoursField.sendKeys("8");
        common.pause(5);
        common.jsClick(applyAddTime);
        common.pause(10);

        common.log("Select List Dropdown value");
        common.jsClick(listDropdownField);
        common.jsClick(listDropdownField);
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        listDropdownField.sendKeys(Keys.DOWN);
        common.pause(5);
        listDropdownField.sendKeys(Keys.ENTER);
        common.pause(5);

        common.log("Click on Submit button");
        common.jsClick(submitBtn);
        common.pause(50);
//        try {
//            softAssert.assertTrue(Integer.parseInt(common.getText(gridRows).split(" ")[4]) == count - 1,
//                    "Row count verification failed");
//        } catch (Exception e) {
//            common.log("No records are displayed");
//        }
    }


    public void duplicateRow(int i) {
        common.log("<b>Verifying duplicate row</b>");
        common.pause(10);
        common.log("Pagination before creating duplicate:" + gridPagination.getText());
        common.log("Add duplicate values");
        for (int j = 1; j < i; j++) {
            common.log("Click on action icon for created record");
            common.waitUntilElementToBeVisible(actionIconGrid);
            common.jsClick(actionIconGrid);
            common.log("Click on Duplicate");
            common.pause(5);
            common.waitUntilElementToBeVisible(duplicateButton).click();
            common.pause(15);
        }
        common.log("Pagination after creating duplicate:" + gridPagination.getText());
    }


    public void verifyDefaultRowCount(SoftAssert softAssert, int defaultCount) {
        common.pause(5);
        softAssert.assertTrue(driver.findElements(By.xpath("//pros-transaction-grid//tbody/tr")).size() <= defaultCount,
                "Default Row count verification failed");
    }

    public void searchInGrid() {
        common.log("Search in Grid:");

    }

    public void deleteRow() {
        common.log("<b>verifying delete functionality</b>");
        common.log("Pagination display before delete:" + gridPagination.getText());
        common.log("Click on 3 dots for record created");
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconGrid);
        common.jsClick(actionIconGrid);
        common.jsClick(actionIconGrid);
        common.log("Click on Remove");
        common.waitUntilElementToBeVisible(removeButton);
        common.jsClick(removeButton);
        common.pause(10);
        common.log("Pagination display after remove:" + gridPagination.getText());

    }

    public void verifyRowCountAfterDelete(SoftAssert softAssert, int count) {
        common.pause(5);
        try {
            softAssert.assertTrue(Integer.parseInt(common.getText(gridRows).split(" ")[4]) == count - 1,
                    "Row count verification failed");
        } catch (Exception e) {
            common.log("No records are displayed");
        }
    }

    public void applyfilter(SoftAssert softAssert) {
        common.log("<b>Verifying filter functionality</b>");
        common.log("Click on Filter Icon");
        common.waitUntilElementToBeVisible(gridFilterButton).click();
        common.waitUntilElementToBeVisible(filterSideSheet);
        common.log("Select Grid Decimal Value and enter value to apply filter");
        common.waitUntilElementToBeVisible(gridDecValFilterOption).click();
        common.waitUntilElementToBeVisible(gridDecValFilterInput).sendKeys("50.1");
        common.waitUntilElementToBeVisible(gridDecValFilterInput).sendKeys(Keys.ENTER);
        common.waitUntilElementToBeVisible(applyFilterButton).click();
        common.pause(10);
        softAssert.assertTrue(gridRows.isDisplayed(), "Filter not working correctly");
        common.log("Clear Applied Filter");
        common.waitUntilElementToBeVisible(clearAppliedFilterGrid).click();
    }

    public void applyfilterExpansionView(SoftAssert softAssert) {
        common.log("<b>Verifying filter in expansion view</b>");
        common.log("Click on Expand button");
        common.waitUntilElementToBeVisible(expandButton).click();
        common.log("Click on Filter Icon");
        common.waitUntilElementToBeVisible(gridFilterBtnExpansionView).click();
        common.waitUntilElementToBeVisible(filterSideSheet);
        common.log("Select Grid Decimal Value and enter value to apply filter");
        common.waitUntilElementToBeVisible(gridDecValFilterOption).click();
        common.waitUntilElementToBeVisible(gridDecValFilterInput).sendKeys("50.1");
        common.waitUntilElementToBeVisible(gridDecValFilterInput).sendKeys(Keys.ENTER);
        common.waitUntilElementToBeVisible(applyFilterButton).click();
        common.pause(15);

        common.log("Verified applied filter: " + aplliedFilter.getText());

        softAssert.assertTrue(gridExpansionRows.isDisplayed(), "Filter not working correctly in expansion view");
        common.log("Clear Applied Filter");
        common.waitUntilElementToBeVisible(clearAppliedFilterGridExpansionView).click();
        common.log("Close Expansion View");
        common.waitUntilElementToBeVisible(closeExpansionViewButton).click();
    }

    public void uploadFile() throws AWTException {
        common.log("<b>Verifying Uploading file</b>");

        common.log("Upload the file Grid Field for Automation_data.xlsx");
        StringSelection s = new StringSelection(new File("downloads\\Grid Field for Automation_data.xlsx").getAbsolutePath());

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
        common.log("Click on action button");
        common.waitUntilElementToBeVisible(actionsButton).click();
        common.log("Click on import");
        common.waitUntilElementToBeVisible(importDataButton).click();
        common.pause(30);
        Robot r = new Robot();
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);
    }

    public void uploadFileMac() throws AWTException {
        common.log("Uploading file");

        StringSelection s = new StringSelection(new File("downloads//Grid Field for Automation_data.xlsx").getAbsolutePath());

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
        common.waitUntilElementToBeVisible(actionsButton).click();
        common.waitUntilElementToBeVisible(importDataButton).click();
        common.pause(10);
        Robot r = new Robot();
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);

        r.keyPress(KeyEvent.VK_META);
        r.keyPress(KeyEvent.VK_TAB);
        r.keyRelease(KeyEvent.VK_META);
        r.keyRelease(KeyEvent.VK_TAB);
        common.pause(5);

        r.keyPress(KeyEvent.VK_META);
        r.keyPress(KeyEvent.VK_SHIFT);
        r.keyPress(KeyEvent.VK_G);
        common.pause(5);
        r.keyRelease(KeyEvent.VK_META);
        r.keyRelease(KeyEvent.VK_SHIFT);
        r.keyRelease(KeyEvent.VK_G);
        common.pause(5);

        r.keyPress(KeyEvent.VK_META);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_META);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);
    }

    public void uploadFileMac1() throws AWTException {
        common.log("Uploading file");

        StringSelection s = new StringSelection(new File("downloads//Grid Field for Automation_data.xlsx").getAbsolutePath());

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
        common.waitUntilElementToBeVisible(actionsButton).click();
        common.waitUntilElementToBeVisible(importDataButton).click();
        common.pause(10);
        Robot r = new Robot();
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);

        r.keyPress(KeyEvent.VK_META);
        r.keyPress(KeyEvent.VK_SHIFT);
        r.keyPress(KeyEvent.VK_G);
        common.pause(5);
        r.keyRelease(KeyEvent.VK_META);
        r.keyRelease(KeyEvent.VK_SHIFT);
        r.keyRelease(KeyEvent.VK_G);
        common.pause(5);

        r.keyPress(KeyEvent.VK_META);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_META);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        common.pause(10);
    }


    public void exportFile() throws AWTException {
        common.log("<b>Verifying export</b>");
        common.deleteDirectory(new File("downloads"));
        common.waitUntilElementToBeVisible(actionsButton).click();
        common.log("Click on Export Data");
        common.waitUntilElementToBeVisible(exportDataButton).click();
        common.pause(10);
    }

    public void deleteAllGridRecords() {
        while (!common.isElementDisplayed(noGridRecordsMsg)) {
            common.log("Select All record");
            common.waitUntilElementToBeVisible(selectAllCheckboxGrid).click();
            common.log("Click on Delete button");
            common.waitUntilElementToBeVisible(deleteSavedFilters).click();
            common.pause(20);
            common.findElement(noRecordsToDisplay);
            common.log("No records to display message occurred");
        }
    }

    public void inlineEdit() {
        platformObjectEntity.setGridDecimalValue("66.3");
        common.waitUntilElementToBeVisible(firstGridDecVal);
        common.log("Enter new Grid Decimal Value for inline edit: " + platformObjectEntity.getGridDecimalValue());
        common.jsClick(firstGridDecVal);
        firstGridDecVal.sendKeys(Keys.CONTROL, "a");
        firstGridDecVal.sendKeys(Keys.DELETE);
        common.type(firstGridDecVal, platformObjectEntity.getGridDecimalValue());

    }

    public void verifyUniqueRowInGrid() {
        common.log("<b>Verify unique row validation</b>");
        common.log("Click to add Grid record");
        common.waitUntilElementToBeVisible(addTableRecord).click();

        common.waitUntilElementToBeVisible(gridDecimalValueInput);

        platformObjectEntity.setGridDecimalValue("50.1");
        common.log("Enter Grid Decimal Value: " + platformObjectEntity.getGridDecimalValue());
        common.type(gridDecimalValueInput, platformObjectEntity.getGridDecimalValue());

        common.log("Click on save button");
        gridValueSave.click();
        common.waitUntilElementToBeVisible(errorMessage);
        common.log("Error Message: " + errorMessage.getText());
        Assert.assertTrue(common.isElementDisplayed(errorMessage), "Error message for unique date is not displayed");

        common.log("Close Form view");
        common.waitUntilElementToBeVisible(closeFormViewButton).click();
    }

    public void verifySearchInExpansionView(SoftAssert softAssert, int count) {
        common.log("<b>verifying search in Expansion view</b>");
        common.log("Click on Expand button");
        common.waitUntilElementToBeVisible(expandButton).click();
        common.pause(20);
        common.log("Search the value");
        common.waitUntilElementToBeVisible(searchBoxExpansionView).sendKeys("50.1");
        common.pause(10);
        common.pause(5);
        common.log("Record showing after search: " + gridPagination.getText());
        common.log("Close Expansion View");
        common.waitUntilElementToBeVisible(closeExpansionViewButton).click();
    }

    public void verifySort(SoftAssert softAssert) {
        common.log("<b>verifying sorting</b>");
        common.log("Sort By Grid Decimal Value ");
        common.waitUntilElementToBeVisible(gridDecValHeader).click();
        common.pause(20);
        if (gridDecValHeader.getAttribute("aria-sort").equals("descending")) {
            softAssert.assertEquals(firstGridDecVal.getAttribute("value"), "70.1",
                    "Descending sort failed");
        } else {
            softAssert.assertEquals(firstGridDecVal.getAttribute("value"), "60.1",
                    "Ascending sort failed");
        }
    }

    public void verifyDuplicateDataValidation() {
        common.pause(20);
        common.log("<b>Verifying duplicate data validation</b>");
        if (common.isElementDisplayed(errorMessage)) {
            common.waitUntilElementToBeVisible(errorMessage);
            common.log("Error Message: " + errorMessage.getText());
            Assert.assertTrue(common.isElementDisplayed(errorMessage), "Error message for duplicate data is not displayed");
        } else {
            common.waitUntilElementToBeVisible(submitBtn);
            common.log("Click on Submit button");
            common.jsClick(submitBtn);
            common.waitUntilElementToBeVisible(errorMessage);
            common.log("Error Message: " + errorMessage.getText());
            Assert.assertTrue(common.isElementDisplayed(errorMessage), "Error message for duplicate data is not displayed");
            List<WebElement> webElements = driver.findElements(By.xpath("//p[@class='small ng-star-inserted']"));

            for (WebElement e : webElements) {
                common.log("Error: " + e.getText());
            }
            common.log("Close Error");
            common.waitUntilElementToBeVisible(closeErrors).click();
        }
    }

    public void updateExportedRecord() throws IOException {
        common.log("Update exported record");
        common.setCellData("Grid Field for Automation_data.xlsx", "data", "60.1", 2, 2);
    }

    public void addToExportedRecord() throws IOException {
        common.log("Add exported record");
        common.log("Add data grid radio Yes");
        common.setCellData("Grid Field for Automation_data.xlsx", "data", "Yes", 4, 3);
        common.log("Add data grid decimal value 70.1");
        common.setCellData("Grid Field for Automation_data.xlsx", "data", "70.1", 4, 2);
        common.log("Add data grid checkbox True");
        common.setCellData("Grid Field for Automation_data.xlsx", "data", "true", 4, 4);
    }

    public void verifyRowCount(SoftAssert softAssert, int count) {
        common.pause(5);
        try {
            softAssert.assertTrue(Integer.parseInt(common.getText(gridPagination).split(" ")[2]) == count,
                    "Row count verification failed");
        } catch (Exception e) {
            common.log("No records are displayed");
        }
    }

    public void selectGridFlow() throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        common.log("Select Platform Object grid flow");
        common.findElement(platformObjectGridFlow).click();
    }

    public void createGridRecordForEdit() throws IOException, InterruptedException, AWTException {
        addNewPlatformObjectGrid();

        platformObjectEntity.setAutomationNumber(common.generateRandomNumber(8));
        common.log("Enter Automation Number: " + platformObjectEntity.getAutomationNumber());
        common.type(automationNumberWF9, platformObjectEntity.getAutomationNumber());

        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Click on Submit button");
        common.jsClick(submitBtn);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    public void verifyGridRecordDetailsOnSummaryPage(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        common.log("Click on Platform object grid flow");
        common.waitUntilElementToBeVisible(platformObjectGridFlow).click();
        common.pause(5);

        common.log("Verifying Data on Summary page");

        common.waitUntilElementToBeVisible(textCharInput);
        common.pause(10);
        softAssert.assertEquals(gridTextKeyInput.getAttribute("value"), platformObjectEntity.getGridTextKeyValue(),
                "Assertion Failed for Grid Text Key");

        softAssert.assertEquals(gridUrlFieldInput.getAttribute("value"), platformObjectEntity.getGridURL(),
                "Assertion Failed for Grid URL");

        softAssert.assertEquals(gridDateText.getAttribute("value"), platformObjectEntity.getGridDateValue(),
                "Assertion Failed for Grid Date");

        softAssert.assertTrue(gridSelectedCheckboxAutomation.getAttribute("class").contains("checked"),
                "Assertion Failed for Checkbox Automation");

        softAssert.assertEquals(gridEmailAutomationText.getAttribute("value"),
                platformObjectEntity.getGridEmailAutomation(), "Assertion Failed for Grid Email");

        common.findElementBy(closeSummaryPage, "Click on close icon").click();
    }

    public void approveGridRecordFromMyRequests() throws IOException, InterruptedException {
        common.log("Click on My Requests");
        common.waitUntilElementToBeVisible(myReqTab).click();
        common.pause(10);
        common.refreshPage();
        common.log("Enter Record Number: " + platformObjectEntity.getRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, platformObjectEntity.getRecordNumber());
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconInbox);
        common.findElementBy(actionIconInbox, "Click on action icon for first value").click();
        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn).click();
        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    public void editGridRecord() {
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconInbox);
        common.log("Click on first value action icon");
        common.log("Click on edit");
        common.waitUntilElementToBeVisible(editOption).click();
        common.pause(10);
        common.log("Click on Platform object grid flow");
        common.waitUntilElementToBeVisible(platformObjectGridFlow).click();
        common.pause(10);
        inlineEdit();
        //
        //		common.waitUntilElementToBeVisible(saveButton);
        //		common.log("Click on Save button");
        //		common.jsClick(saveButton);
        //
        //		String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        //		common.log("Message display:  " + successStr);
    }

    public void goToCompleted() {
        common.pause(50);
        common.findElementBy(completedMenu, "Click on Completed menu").click();
        common.pause(20);
    }

    public void viewProcessLogCompletedRecord(SoftAssert softAssert) throws Exception {
        goToCompleted();
        viewProcessLog(softAssert);
    }

    public void saveGridRecord() {
        common.waitUntilElementToBeVisible(saveButton);
        common.log("Click on Save button");
        common.jsClick(saveButton);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }

    public void loginToMicrosoftOfficeWeb() {
        driver.get("https://login.microsoftonline.com");
        common.waitUntilElementToBeVisible(officeEmail).sendKeys("automation@prospecta.com");
        common.waitUntilElementToBeVisible(officeNxtBtn).click();
        common.pause(20);
        common.waitUntilElementToBeVisible(PasswordField).sendKeys("Qal85349");
        common.waitUntilElementToBeVisible(officeNxtBtn).click();
        common.pause(100);

        driver.get("https://prospectasvcazroutlook-my.sharepoint.com/:x:/r/personal/automation_prospecta_com/_layouts/15/doc2.aspx?sourcedoc=%7BBD7351B3-555B-4C9C-AD2F-A1331E07E5F4%7D&file=Book.xlsx&action=editnew&mobileredirect=true&wdNewAndOpenCt=1699265526324&ct=1699265526746&wdOrigin=OFFICECOM-WEB.START.NEW&wdPreviousSessionSrc=HarmonyWeb&wdPreviousSession=9f2de4e4-c7ac-4ba4-a3f3-4ac36b227eab&cid=74ca47b5-2bb1-47a3-a74c-617592d80b3a");
        common.pause(100);
    }

    public void goToXfuseQAR() {
        driver.switchTo().frame(webAppFrame);
        if (!common.isElementDisplayed(xFuseQarBtn)) {
            common.log("Click on drop down for more add ins");
            common.waitUntilElementToBeVisible(excelmoreOptionBtn).click();
        }
        common.log("Click on XFuse Qar button");
        common.waitUntilElementToBeVisible(xFuseQarBtn).click();
        common.log("Click on Work space button");
        common.waitUntilElementToBeVisible(workspaceBtn).click();
        common.pause(20);
        driver.switchTo().frame(addInFrame);
        common.pause(20);
        common.log("Click on Sign in with MDO account");
        common.waitUntilElementToBeVisible(signInWithMDO).click();
        common.log("Enter Organization ID");
        common.waitUntilElementToBeVisible(orgIdInput).sendKeys("AutoQA");
        common.log("Click on Continue");
        common.jsClick(continueBtn);
        common.pause(100);
    }

    public void readAndWriteOnlineExcel() throws Exception, IOException {
        String excelFileUrl = "https://prospectasvcazroutlook-my.sharepoint.com/:x:/r/personal/automation_prospecta_com/_layouts/15/doc2.aspx?sourcedoc=%7BBD7351B3-555B-4C9C-AD2F-A1331E07E5F4%7D&file=Book.xlsx&action=editnew&mobileredirect=true&wdNewAndOpenCt=1699265526324&ct=1699265526746&wdOrigin=OFFICECOM-WEB.START.NEW&wdPreviousSessionSrc=HarmonyWeb&wdPreviousSession=9f2de4e4-c7ac-4ba4-a3f3-4ac36b227eab&cid=74ca47b5-2bb1-47a3-a74c-617592d80b3a";

        driver.get("https://login.microsoftonline.com");
        common.waitUntilElementToBeVisible(officeEmail).sendKeys("automation@prospecta.com");
        common.waitUntilElementToBeVisible(officeNxtBtn).click();
        common.pause(20);
        common.waitUntilElementToBeVisible(PasswordField).sendKeys("Qal85349");
        common.waitUntilElementToBeVisible(officeNxtBtn).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(officeNxtBtn);
        common.jsClick(officeNxtBtn);
        common.pause(30);

        common.log("Select excel option");
        common.waitForElementToBeClickable(driver, selectExcel, 20);
        common.jsClick(selectExcel);
        common.log("Click on Blank work book");
        common.waitForElementToBeClickable(driver, blankWorkboook, 30);
        common.jsClick(blankWorkboook);

        // getWindowHandle method to get ID of main window(parent window)
        String Parent_id = driver.getWindowHandle();
        System.out.println(Parent_id);

        // getWindowHandle method to get ID of new window (child window)
        Set<String> Child_id = driver.getWindowHandles();

        for (String a : Child_id) {
            // it will print IDs of both window
            System.out.println(a);

            if (Parent_id.equals(a)) {
            } else { // to change focus on new window
                driver.switchTo().window(a);
                Thread.sleep(2000);


                //Workbook workbook = WorkbookFactory.create(new URL(excelFileUrl).openStream());

                driver.switchTo().frame(webAppFrame);

                common.waitForElementToBeClickable(driver, xFuseQarBtn, 150);

                if (!common.isElementDisplayed(xFuseQarBtn)) {
                    common.log("Click on drop down for more add ins");
                    common.waitUntilElementToBeVisible(excelmoreOptionBtn).click();
                }
                common.log("Click on XFuse Qar button");
                common.waitUntilElementToBeVisible(xFuseQarBtn).click();
                common.log("Click on Work space button");
                common.waitUntilElementToBeVisible(workspaceBtn).click();
                common.pause(20);
                driver.switchTo().frame(addInFrame);
                common.pause(20);
                common.log("Click on Sign in with MDO account");
                common.waitUntilElementToBeVisible(signInWithMDO).click();
                common.log("Enter Organization ID");
                common.waitUntilElementToBeVisible(orgIdInput).sendKeys("AutoQA");
                common.log("Click on Continue");
                common.jsClick(continueBtn);
                common.pause(30);


                //  Workbook workbook = WorkbookFactory.create(new URL(excelFileUrl).openStream());

                common.pause(15);
                loginPage.initiatorSignInForExcelWeb();

                common.type(selectFlow, "DAXE Flow");
                common.pause(15);
                common.findElement(selectFlow).sendKeys(Keys.DOWN);
                common.pause(5);
                common.findElement(selectFlow).sendKeys(Keys.ENTER);
                common.pause(20);

                if (common.isElementDisplayed(acceptWarning)) {
                    common.log("Click on OK button");
                    common.jsClick(acceptWarning);

                }

                try {
                    Thread.sleep(1 * 60 * 1000);
                } catch (InterruptedException e) {
                    // Handle the exception
                }

                //common.waitUntilElementToBeVisible(percetageRecord).getText().contains("100%");
                common.waitForElementToBeClickable(driver, selectFlow, 270);
                common.log("Get the current url:" + driver.getCurrentUrl());
                // String url = driver.getCurrentUrl().replace("https", "http");
                String url = driver.getCurrentUrl();

                JavascriptExecutor js = new JavascriptExecutor() {
                    @Override
                    public Object executeScript(String script, Object... args) {
                        return null;
                    }

                    @Override
                    public Object executeAsyncScript(String script, Object... args) {
                        return null;
                    }
                };


                try {
                    common.log("Enter value in sheet");
                    @SuppressWarnings("static-access")
                    XSSFWorkbook workbook = common.readExcelFileFromSharePoint(url);
                    // Now you can work with the workbook as needed
                    // For example, get a sheet and read data:
                    XSSFSheet sheet = workbook.getSheetAt(0);

                    Row row = sheet.getRow(5);

                    Cell cellA1 = row.getCell(0);

                    System.out.println("Value in A1: " + cellA1.getStringCellValue());

                    Cell cellB1 = row.createCell(5);

                    cellB1.setCellValue("Hello, World!");

                    workbook.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }


//				URL newUrl = new URL(url);
//				common.pause(100);
//			
//				Workbook workbook = WorkbookFactory.create(newUrl.openStream());
//				
//				// Get the first sheet in the workbook
//				Sheet sheet = workbook.getSheetAt(0);
//
//				Row row = sheet.getRow(0);
//				Cell cellA1 = row.getCell(0);
//				System.out.println("Value in A1: " + cellA1.getStringCellValue());
//
//				Cell cellB1 = row.createCell(5);
//				cellB1.setCellValue("Hello, World!");
//
//				workbook.write(new URL(excelFileUrl).openConnection().getOutputStream());
//
//				try {
//					Thread.sleep(1 * 60 * 1000);
//				} catch (InterruptedException e1) {
//					// Handle the exception
//				}
//				workbook.close();

            }


        }
    }


    //    workbook.close();


    public void goToNextPage() {
        common.log("Go to next page");
        common.jsClick(nextPageBtn);
        common.pause(5);
    }
}
