package Page;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.StringUtils;
import org.eclipse.sisu.reflect.Soft;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.CSVWriterBuilder;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class InitialCutoverFunctionalityPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    LoginPage loginPage;
    public static JavascriptExecutor js;

    public InitialCutoverFunctionalityPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        loginPage = new LoginPage(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

    /**
     * This section is for all assertion logic
     *
     * @param softAssert
     */
    public void verifyProfileDetailsAfterClickingOnSettingsButton(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(userIdInMyProfile);
        WebElement userIdInMyProfileLabel = common.findElementBy(userIdInMyProfile, "Finding userId label in my profile");
        WebElement userIdInMyProfileLabelInput = userIdInMyProfileLabel.findElement(By.tagName("input"));
        String userId = userIdInMyProfileLabelInput.getAttribute("value");

        getPropertyValue(environmentName + "InitiatorUserName");
        String logedInUser = getPropertyValue(environmentName + "InitiatorUserName");

        log("user id text is coming --> " + userId + " ------ " + logedInUser);
        softAssert.assertEquals(logedInUser, userId, "asserting logedin userId and another which I found in my profile.");
    }

    public void verifyOrgDetails(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(orgnizationName);
        WebElement orgnizationNameLabel = common.findElementBy(orgnizationName, "Finding organization lable");
        WebElement orgnizationNameInput = orgnizationNameLabel.findElement(By.tagName("input"));
        String orgName = orgnizationNameInput.getAttribute("value");
        log("verifying organization name is coming --> " + orgName);
        softAssert.assertNotNull(orgName, "asserting and verifying organization name is coming properly");

        common.waitUntilElementToBeVisible(dataManagementProfile);
        WebElement dataManagement = common.findElementBy(dataManagementProfile, "Finding data management tab");
        softAssert.assertNotNull(dataManagement, "Asserting dataManagement tab is coming or not");
    }

    public void verifyAllDatasetIsCommingOrNot(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(allDatasetInsideDataManagement);
        List<WebElement> allDataset = driver.findElements(By.xpath("//td[@class='mat-cell cdk-cell cdk-column-datasetId mat-column-datasetId ng-star-inserted']"));
        softAssert.assertTrue(allDataset.size() > 0, "Asserting and checking all dataset is coming or not");
    }


    public void verifySearchDatasetInDataManagement(SoftAssert softAssert, String searchString) {

        common.waitUntilElementToBeVisible(allDatasetInsideDataManagement);
        common.pause(20);
        List<WebElement> allDataset = driver.findElements(By.xpath("//td[@role='cell']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Material Master']"));

        String dataSetName = allDataset.get(0).getText();

        log("Dataset Name --> " + dataSetName + " Search String --> " + searchString);
        softAssert.assertEquals(dataSetName, searchString, "asserting and checking search dataset is working properly or not😊");
    }


    public void verifySelectedFileIsVisibleInLeftSideOrNot(SoftAssert softAssert, String selectedFileName) {

        common.waitUntilElementToBeVisible(selectedHeaderCSV);
        String fileName = common.findElementBy(selectedHeaderCSV, "finding CSV name which is selected from file directory").getText();

        log("Uploaded File name is comming --> " + fileName);
        softAssert.assertTrue(selectedFileName.toLowerCase().contains(fileName.toLowerCase()), "checking the selected file name is coming correctly");
    }


    public void selectFileAndVerifyOtherFileFormateShouldNoteGetUploadedAndUploadValidFile(SoftAssert softAssert, String filePath) {
        log("File Path is comming properly --> " + filePath);
        StringSelection stringSelection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(stringSelection, null);


        WebElement fileInput = driver.findElement(By.xpath("//input[@type='file' and @hidden]"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", fileInput);
        String tempFile = fileInput.getAttribute("value");
        if (tempFile != null && !tempFile.isBlank()) {
            fileInput.clear();
        }

        fileInput = driver.findElement(By.xpath("//input[@type='file' and @hidden]"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", fileInput);
        fileInput.sendKeys(filePath);


        if (filePath.contains("html")) {
            common.waitUntilElementToBeVisible(successMessageToast);
            WebElement alertMessage = common.findElementBy(successMessageToast, "Finding the alert message while uploading wrong file type");
            String message = alertMessage.getText();

            softAssert.assertEquals(message, "index.html is not supported", "asserting and checking the validation message while uploading wrong file formate");
        }
    }


    public boolean verifyInitialUploadLog(SoftAssert softAssert) {

        common.pause(25);
        common.refreshPage();
        common.pause(15);

        common.waitUntilElementToBeVisible(allInitialUploadLog);
        WebElement allInitialUploadLogContainer = common.findElementBy(allInitialUploadLog, "finding container of all initial cutover log");
        List<WebElement> allLogs = allInitialUploadLogContainer.findElements(By.tagName("mat-expansion-panel"));

        WebElement latestLog = allLogs.get(0);
        String latestLogUploadTime = latestLog.getText();
        log("latest LogUpload Time --> " + latestLogUploadTime);

        String[] latestLogUploadDetailsText = latestLogUploadTime.trim().split("\n");
        String uploaderName = latestLogUploadDetailsText[0].trim();
        String uploadTime = latestLogUploadDetailsText[2].trim();

        if (!uploaderName.equals("Auto Initiator")) {
            common.pause(20);
            common.refreshPage();
            common.pause(10);
        }

        ZoneId zoneId = ZoneId.systemDefault();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy h").withZone(zoneId);
        String currentTime = dtf.format(now);
        System.out.println(dtf.format(now));

        //initial cutover process log
        softAssert.assertEquals(uploaderName, "Auto Initiator", "checking and asserting tope initial cutover log is associated with Auto Initiator user");
        softAssert.assertTrue(uploadTime.contains(currentTime), "verifying initial cutover upload time");
        log("upload time is comming properly --> " + uploadTime);

        latestLog.click();
        log("Top log inner text is comming --> " + latestLogUploadDetailsText[0] + " ---> " + latestLogUploadDetailsText[2]);
        WebElement tBodyForCutOverDataAndStatus = latestLog.findElement(By.tagName("tbody"));

        List<WebElement> allRowInTBody = tBodyForCutOverDataAndStatus.findElements(By.tagName("tr"));
        int count = 0;
        int allRowCountInTBody = allRowInTBody.size();
        for (int i = 0; i < allRowCountInTBody; i++) {

            WebElement tr = allRowInTBody.get(i);
            List<WebElement> allColumnInTBody = tr.findElements(By.tagName("td"));
            String totalRecords = allColumnInTBody.get(1).getText().trim();
            String faildRecords = allColumnInTBody.get(2).getText().trim();
            String completedRecords = allColumnInTBody.get(3).getText().trim();
            String status = allColumnInTBody.get(4).getText().trim();

            if (status.equals("RUNNING")) {
                common.pause(60);
                common.refreshPage();
                common.pause(15);
                common.waitUntilElementToBeVisible(allInitialUploadLog);
                allInitialUploadLogContainer = common.findElementBy(allInitialUploadLog, "finding container of all initial cutover log");
                allLogs = allInitialUploadLogContainer.findElements(By.tagName("mat-expansion-panel"));

                latestLog = allLogs.get(0);
                latestLog.click();
                tBodyForCutOverDataAndStatus = latestLog.findElement(By.tagName("tbody"));
                allRowInTBody = tBodyForCutOverDataAndStatus.findElements(By.tagName("tr"));

                tr = allRowInTBody.get(i);
                allColumnInTBody = tr.findElements(By.tagName("td"));
                totalRecords = allColumnInTBody.get(1).getText().trim();
                faildRecords = allColumnInTBody.get(2).getText().trim();
                completedRecords = allColumnInTBody.get(3).getText().trim();
                status = allColumnInTBody.get(4).getText().trim();
            }

            if (!"0".equals(faildRecords)) {
                softAssert.assertEquals(status, "FAILED", "Failed status assertion test");
            } else if ("0".equals(faildRecords) && !"0".equals(completedRecords)) {
                softAssert.assertEquals(status, "COMPLETED", "Completed status assertion test");
                count++;
            } else {
                softAssert.assertNotEquals(status, "RUNNING", "Running status assertion test");
            }
            log("All status text is comming --> " + allColumnInTBody.get(1).getText() + " --- " + allColumnInTBody.get(2).getText() + " -- " + allColumnInTBody.get(3).getText() + " --- " + allColumnInTBody.get(4).getText());
        }

        common.waitUntilElementToBeVisible(closeImportLogsSideSheet);
        common.findElementBy(closeImportLogsSideSheet, "closing cutover logs side sheet").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(crossIconS);
        common.findElementBy(crossIconS, "closing profile settings page").click();
        ;

        if (count == allRowInTBody.size()) {
            return true;
        } else {
            return false;
        }


    }


    public void searchDataset() {
        common.pause(10);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Finding data tab and clicking on it").click();
        common.jsClick(dataTab);

        if (!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.pause(15);
        common.waitUntilElementToBeVisible(search);
        WebElement searchDataset = common.findElementBy(search, "finding search dataset input tag");
        searchDataset.clear();
        searchDataset.sendKeys("Material Master");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Finding and clicking on material master dataset").click();
    }

    public void searchRecord(String recordNumber) {

        common.waitUntilElementToBeVisible(searchButton);
        WebElement searchBaar = common.findElementBy(searchButton, "finding the search baar for searching the record");

        searchBaar.sendKeys(recordNumber);
        common.pause(15);

        common.waitUntilElementToBeVisible(idFilterPill);
        common.findElementBy(idFilterPill, "finding id filter pill and clicking on it").click();

        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "finding apply search button and clicking on it").click();
        common.pause(17);
    }

    public String verifyUploadedRecordProcessLogsSummeryAndUpdateFile(SoftAssert softAssert, String filePath) {//		if(filePath.contains("Header") || filePath.contains("Header")) {
        searchDataset();
//		}

        String searchedRecordNumber = "";
        CSVReader reader = null;
        String recordNumber = null;

        try {

            //parsing a CSV file into CSVReader class constructor
            reader = new CSVReader(new FileReader(new File(filePath)));
            List<String[]> csvBody = reader.readAll();
            log("csv is comming -->" + csvBody.get(0)[0].toString());

            recordNumber = csvBody.get(1)[0].toString();

            //This is for search the record and verifying record change and there process logs
            searchRecord(recordNumber);


            List<WebElement> allRecordsAfterSearch = driver.findElements(By.xpath("//tbody/tr"));
            WebElement targetRecord = null;

            for (WebElement record : allRecordsAfterSearch) {
                List<WebElement> allColumnOfRecord = record.findElements(By.tagName("td"));
                searchedRecordNumber = allColumnOfRecord.get(1).getText().toString();
                if (searchedRecordNumber.equals(recordNumber)) {
                    targetRecord = record;
                    log("record is comming --> " + searchedRecordNumber);
                }
            }

            //Opening process log page and verify process log
            verifyProcessLog(softAssert, targetRecord);

            //Opening summary page with configured form
            openSummeryPage(false);

            //verify summary page data
            String labelName = "";
            if (filePath.contains("Header")) {

                labelName = "Material Description";
                String currentCsvValue = csvBody.get(1)[12].toString();
                verifySummaryPageData(softAssert, labelName, currentCsvValue);

                String[] values = currentCsvValue.trim().split(" ");
                Integer changingValue = Integer.parseInt(values[values.length - 1]);
                Integer changedValue = (changingValue + 1);
                log("currentCsvValue 1 is comming --> " + currentCsvValue);
                values[values.length - 1] = changedValue.toString();
                String updateString = String.join(" ", values);

                csvBody.get(1)[12] = updateString;
            } else if (filePath.contains("Plantt")) {

                labelName = "MRP Type";
                String currentCsvValue = csvBody.get(1)[4].toString();
                verifySummaryPageData(softAssert, labelName, currentCsvValue);

                String[] values = currentCsvValue.trim().split("");
                Integer changingValue = Integer.parseInt(values[values.length - 1]);
                Integer changedValue = changingValue >= 9 ? 1 : (changingValue + 1);
                values[values.length - 1] = changedValue.toString();
                String updateString = String.join("", values);

                csvBody.get(1)[4] = updateString;

            } else if (filePath.contains("MBEWW")) {

                labelName = "Valuation Cat.";
                String currentCsvValue = csvBody.get(1)[3].toString();
                verifySummaryPageData(softAssert, labelName, currentCsvValue);

                String[] values = currentCsvValue.trim().split("");
                Integer changingValue = Integer.parseInt(values[values.length - 1]);
                Integer changedValue = (changingValue + 1);
                values[values.length - 1] = changedValue.toString();
                String updateString = String.join("", values);

                csvBody.get(1)[3] = updateString;

            } else if (filePath.contains("MARD")) {

                labelName = "Storage Bin";
                String currentCsvValue = csvBody.get(1)[3].toString();
                log("current storage value -> " + currentCsvValue);
                common.waitUntilElementToBeVisible(storageDataOnSummaryPage);
                common.findElementBy(storageDataOnSummaryPage, "Finding storage data button in hierarchy and clicking on it").click();
                common.pause(15);

                verifySummaryPageData(softAssert, labelName, currentCsvValue);

                String[] values = currentCsvValue.trim().split("/");
                Integer changingValue = Integer.parseInt(values[values.length - 1]);
                Integer changedValue = (changingValue + 1);
                values[values.length - 1] = changedValue.toString();
                String updateString = String.join("/", values);

                csvBody.get(1)[3] = updateString;
            } else if (filePath.contains("HEADERRR")) {

                log("haeakdfjder is commoing");

                labelName = "Gross Weight";
                String currentCsvValue = csvBody.get(1)[7].toString();
                log("current storage value -> " + currentCsvValue);
                verifySummaryPageData(softAssert, labelName, currentCsvValue);

                String[] values = currentCsvValue.trim().split(".");
                Integer changingValue = Integer.parseInt(values[0]);
                Integer changedValue = (changingValue + 1);
                values[0] = changedValue.toString();
                String updateString = String.join(".", values);

                csvBody.get(1)[7] = updateString;
            }


            CSVWriter writer = (CSVWriter) new CSVWriterBuilder(new FileWriter(filePath))
                    .withSeparator(',')
                    .withQuoteChar(CSVWriter.NO_QUOTE_CHARACTER)
                    .build();

            writer.writeAll(csvBody);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return searchedRecordNumber;
    }


    public void verifySummaryPageData(SoftAssert softAssert, String labelName, String currentCsvValue) {

        String dynamicSummaryPageFieldPath = "//lib-text-line[normalize-space() ='" + labelName + "']//../following-sibling::div//input";
        WebElement summaryInputField = driver.findElement(By.xpath(dynamicSummaryPageFieldPath));
        common.waitUntilElementToBeVisible(summaryInputField);
        String fieldValue = summaryInputField.getAttribute("value");
        log("all data is comming from excel and summary page --> " + currentCsvValue + " --- " + fieldValue);
        softAssert.assertEquals(currentCsvValue, fieldValue, "verifying current field value and csv value is equal or not");

        common.pause(10);
        common.waitUntilElementToBeVisible(closeBtn);
        common.findElementBy(closeBtn, "find close summary button and click").click();
    }


    public void verifyProcessLog(SoftAssert softAssert, WebElement targetRecord) {

        WebElement elipsisButton = targetRecord.findElement(By.tagName("button"));
        elipsisButton.click();
        common.pause(5);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Finding view process log button and clicking on it").click();

        common.waitUntilElementToBeVisible(processLogMatExpansion);
        List<WebElement> processLog = driver.findElements(By.xpath("(//mat-accordion)[2]//mat-expansion-panel"));
        processLog.get(processLog.size() - 1).click();
        common.pause(10);

        //verifying process log time
        common.waitUntilElementToBeVisible(processLogDateTime);
        WebElement processLogTime = common.findElementBy(processLogDateTime, "Finding process log date and time");
        String[] dateTimeArr = processLogTime.getText().trim().split("\n");
        String t = String.join(" ", dateTimeArr);

        ZoneId zoneId = ZoneId.systemDefault();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy h").withZone(zoneId);
        String currentTime = dtf.format(now);

        log("process log time is coming properly --> " + t + " -Current time --> " + currentTime);
        softAssert.assertTrue(t.contains(currentTime), "verifying process log time with current time");

        //closing process log side sheet
        common.waitUntilElementToBeVisible(crossIconS);
        common.findElementBy(crossIconS, "finding cross button and closing process log side sheet").click();

    }


    public void openSummeryPage(boolean isClassification) {
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        if (!isClassification) {
            common.waitUntilElementToBeVisible(initialCutoverAutomationTestForm);
            common.findElementBy(initialCutoverAutomationTestForm, "click on initialCutoverAutomationTest Form").click();
        } else {
            common.waitUntilElementToBeVisible(DescriptionRuleFlow);
            common.findElementBy(DescriptionRuleFlow, "finding description rule flow and clicking on it. ").click();
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);
    }


    /**
     * Below code is related to logic parts
     *
     * @param softAssert
     * @param filePath
     */


    public void importTheFileAndClickOnMenuallyMapping(SoftAssert softAssert, String filePath) {

//			common.isElementDisplayed(profileIcon);
        common.pause(20);
        if (common.isElementDisplayed(profileIcon)) {
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.pause(10);
        } else {
            common.log("Click on profile icon");
            common.jsClick(profileIcon1);
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(settingsProfile);
        common.findElementBy(settingsProfile, "Click on profile setting").click();
        verifyProfileDetailsAfterClickingOnSettingsButton(softAssert);

        common.waitUntilElementToBeVisible(organizationProfile);
        WebElement orgnizationButton = common.findElementBy(organizationProfile, "Click on oragnization");
        softAssert.assertNotNull(orgnizationButton, "asserting organization button is coming or not");
        orgnizationButton.click();
        verifyOrgDetails(softAssert);

        common.waitUntilElementToBeVisible(dataManagementProfile);
        common.findElementBy(dataManagementProfile, "Click on dataManagement in organization tab").click();

        common.waitUntilElementToBeVisible(searchProfile);
        WebElement datasetSearchBox = common.findElementBy(searchProfile, "Finding search box to search dataset");
        datasetSearchBox.sendKeys("Material Master");
        common.pause(10);
        verifySearchDatasetInDataManagement(softAssert, "Material Master");

        common.waitUntilElementToBeVisible(importData);
        WebElement importDataButton = common.findElementBy(importData, "Finding import data button and click");
        importDataButton.click();

        common.waitUntilElementToBeVisible(importDataFromMaterialMasterInitialCutover);
        WebElement newImportButton = common.findElementBy(importDataFromMaterialMasterInitialCutover, "Finding new import button and click");
        newImport.click();
        common.waitUntilElementToBeVisible(uploadFromFile);
        WebElement uploadFromFileButton = common.findElementBy(uploadFromFile, "Finding upload from file button and click");
        softAssert.assertNotNull(uploadFromFileButton, "asserting and checking upload from file button visible");
        uploadFromFileButton.click();

        common.pause(10);

        Path currentpath = Paths.get("");
        String absolutePath = currentpath.toAbsolutePath().toString() + "\\testCasesResorces\\index.html";
        common.pause(20);
        selectFileAndVerifyOtherFileFormateShouldNoteGetUploadedAndUploadValidFile(softAssert, absolutePath);
        common.pause(15);

        common.waitUntilElementToBeVisible(closeUplodFromFileSideSheet);
        common.findElementBy(closeUplodFromFileSideSheet, "Finding close button for upload from file side sheet").click();
//			common.findElementBy(uploadButton, "finding cross button for upload from file side sheet").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(newImport);
        newImportButton = common.findElementBy(newImport, "Finding new import button and click");
        newImportButton.click();

        common.waitUntilElementToBeVisible(uploadFromFile);
        uploadFromFileButton = common.findElementBy(uploadFromFile, "Finding upload from file button and click");
        uploadFromFileButton.click();

        common.waitUntilElementToBeVisible(upload);


        common.pause(10);
        selectFileAndVerifyOtherFileFormateShouldNoteGetUploadedAndUploadValidFile(softAssert, filePath);
        common.pause(10);
        verifySelectedFileIsVisibleInLeftSideOrNot(softAssert, filePath);

        common.waitUntilElementToBeVisible(defineMappingManually);
        WebElement defineMappingManuallyButton = common.findElementBy(defineMappingManually, "Find and click on define manually mapping button");
        softAssert.assertNotNull(defineMappingManuallyButton, "Checking define manual mapping button is coming properly");
        defineMappingManuallyButton.click();
        common.pause(10);

        common.log("Close the Data upload page");
        common.jsClick(closeDataUploadForm);
    }

    public void selectDatasetHierarchy(SoftAssert softAssert, String hierarchy) {

        common.pause(15);
        common.waitUntilElementToBeVisible(selectDatasetHierarchy);
        WebElement selectDatasetHierarchyInput = common.findElementBy(selectDatasetHierarchy, "Finding the select dataset hierarchy input tage and sending searchString");
        common.type(selectDatasetHierarchyInput, hierarchy);
        common.pause(15);

        common.waitUntilElementToBeVisible(selectDatasetHierarchyFromOption);
        WebElement selectDatasetHierarchyFromOptionButton = common.findElementBy(selectDatasetHierarchyFromOption, "Clicking on searched header");
        log("searched header is coming on top --> " + selectDatasetHierarchyFromOptionButton.getText());
        selectDatasetHierarchyFromOptionButton.click();

    }

    public void createHeaderHierarchyAndMdoFieldInMap(SoftAssert softAssert, String sheetName, boolean isInitializeUpload) throws IOException {

        log("sheet name --> " + sheetName);
        WebElement initializeUploadButton;

        if (isInitializeUpload && !sheetName.contains("QAA-TC-592")) {
            initializeUploadButton = common.waitUntilElementToBeVisible(initializeUpload);
            Boolean isClickable = common.isElementClickable(initializeUploadButton);
            log("Initialize upload button is enable --> " + isClickable);
            softAssert.assertFalse(isClickable, "Asserting and checking initialize upload button is clickable or not");
        }

        List<String> excelAllField = common.getColumnDataComponentTestData(sheetName, "Excel_field");
        List<String> mdoField = common.getColumnDataComponentTestData(sheetName, "Mdo_field");

        Map<String, String> map = new HashMap<>();

        for (int i = 0; i < excelAllField.size(); i++) {
            map.put(excelAllField.get(i), mdoField.get(i));
        }
        log("message is coming -> " + map.toString());

        //Calling this method to map mdo fields
        mapAllfields(map, softAssert);

        common.pause(10);
        if (isInitializeUpload) {
            common.waitUntilElementToBeVisible(initializeUploadEnabled);
            initializeUploadButton = common.findElementBy(initializeUploadEnabled, "Finding initialize upload button and click");
            common.jsClick(initializeUploadButton);
        }

    }

    public void mapAllfields(Map<String, String> excelAndMdoMap, SoftAssert softAssert) {

        common.pause(10);
        List<WebElement> allFieldMappingRows = driver.findElements(By.xpath("//mat-accordion[@class='mat-accordion lib-accordion']//tbody//tr"));
        Integer allFieldMappingRowsSize = allFieldMappingRows.size();

        for (int i = 0; i < allFieldMappingRowsSize; i++) {

            allFieldMappingRows = driver.findElements(By.xpath("//mat-accordion[@class='mat-accordion lib-accordion']//tbody//tr"));
            List<WebElement> cloumnOfEachRow = allFieldMappingRows.get(i).findElements(By.tagName("td"));
            String excelFieldNameFromUi = cloumnOfEachRow.get(0).getText();
//			cloumnOfEachRow.get(cloumnOfEachRow.size() - 1).click();
            WebElement enterFieldInput = cloumnOfEachRow.get(cloumnOfEachRow.size() - 1).findElement(By.tagName("input"));
            Actions action = new Actions(driver);

            String nameOfExcelField = excelAndMdoMap.get(excelFieldNameFromUi);

            if (nameOfExcelField != null || StringUtils.isNotBlank(nameOfExcelField)) {
                if (!nameOfExcelField.equals("Record Number")) {
                    enterFieldInput.sendKeys(nameOfExcelField);
                    common.pause(5);
                    WebElement searchedOption = driver.findElement(By.xpath("//mat-option//span[normalize-space()='" + nameOfExcelField + "']//.."));
                    common.pause(5);
                    searchedOption.click();
                } else {
//					enterFieldInput.sendKeys("");
                    new Actions(driver).moveToElement(enterFieldInput).click().perform();
                    common.pause(10);
                    WebElement searchedOption = driver.findElement(By.xpath("//mat-option//span[normalize-space()='" + nameOfExcelField + "']//.."));
                    common.pause(5);
                    searchedOption.click();
                }

            }

            log("Name of excel column --->  " + excelFieldNameFromUi + "  ----->  " + nameOfExcelField);
        }
        WebElement saveMappingButton = common.findElement(saveMapping);
        common.pause(5);
        try {
            common.scrollToElement(saveMappingButton);
            common.pause(5);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        saveMappingButton.click();
        common.pause(17);
        
    }

    public void uploadMultipleFile(SoftAssert softAssert, String filePath) {

        common.waitUntilElementToBeVisible(plusIconForUploadNewFile);
        WebElement newUploadPlusIcon = common.findElementBy(plusIconForUploadNewFile, "Finding plus icon and clicking on it to upload new file");
        newUploadPlusIcon.click();

        common.pause(10);
        selectFileAndVerifyOtherFileFormateShouldNoteGetUploadedAndUploadValidFile(softAssert, filePath);
        common.pause(10);
        verifySelectedFileIsVisibleInLeftSideOrNot(softAssert, filePath);

        common.waitUntilElementToBeVisible(defineMappingManually);
        WebElement defineMappingManuallyButton = common.findElementBy(defineMappingManually, "Find and click on define manually mapping button");
        softAssert.assertNotNull(defineMappingManuallyButton, "Checking define menual maping button is coming properly");
        defineMappingManuallyButton.click();
    }

    public void verifySummaryDataOfClassificationDataUpload(SoftAssert softAssert, String longDescFilePath, String shorDescFilePath) {

        searchDataset();

        CSVReader reader = null;
        String recordNumber = null;

        try {

            //parsing a CSV file into CSVReader class constructor
            reader = new CSVReader(new FileReader(new File(shorDescFilePath)));
            List<String[]> csvBody = reader.readAll();
            log("csv is comming -->" + csvBody.get(0)[0].toString());

            recordNumber = csvBody.get(1)[0].toString();

            //This is for search the record and verifying record change and there process logs
            searchRecord(recordNumber);


            List<WebElement> allRecordsAfterSearch = driver.findElements(By.xpath("//tbody/tr"));
            WebElement targetRecord = null;

            for (WebElement record : allRecordsAfterSearch) {
                List<WebElement> allColumnOfRecord = record.findElements(By.tagName("td"));
                String searchedRecordNumber = allColumnOfRecord.get(1).getText().toString();
                if (searchedRecordNumber.equals(recordNumber)) {
                    targetRecord = record;
                    log("record is coming --> " + searchedRecordNumber);
                }
            }

            //Opening process log page and verify process log
            verifyProcessLog(softAssert, targetRecord);

            //Opening summary page with configured form
            openSummeryPage(true);

            common.waitUntilElementToBeVisible(shortDesc);
            String shortDescText = common.findElementBy(shortDesc, "finding short description input tag and fetching the description").getAttribute("value");

            common.waitUntilElementToBeVisible(uploadedClassNeme);
            String uiClassName = common.findElementBy(uploadedClassNeme, "finding class name on summary page which is uploaded by initial cutover. ").getAttribute("value");
            log("Class name is coming on summary page properly. --> " + uiClassName);

            common.waitUntilElementToBeVisible(longDescTextArea);
            String longDescText = common.findElementBy(longDescTextArea, "finding long description input tag and fetching the description").getAttribute("value");

            //verifying and updating csv file for short description
            String shortDescExcelText = csvBody.get(1)[2].toString();

            log("short description is coming properly on ui --> " + shortDescText + "  and on excel --> " + shortDescExcelText);

            softAssert.assertTrue(shortDescText.equalsIgnoreCase(shortDescExcelText), "finding short description from excel and checking it's comming correctly");

            String[] shortDescArrValue = shortDescExcelText.trim().split(" ");
            Integer upatedShortVal = Integer.parseInt(shortDescArrValue[shortDescArrValue.length - 1]) + 1;
            shortDescArrValue[shortDescArrValue.length - 1] = upatedShortVal.toString();
            shortDescExcelText = String.join(" ", shortDescArrValue);

            csvBody.get(1)[2] = shortDescExcelText;
            CSVWriter writer = null;

            writer = (CSVWriter) new CSVWriterBuilder(new FileWriter(shorDescFilePath)).withSeparator(',')
                    .withQuoteChar(CSVWriter.NO_QUOTE_CHARACTER).build();

            writer.writeAll(csvBody);
            writer.close();

            //verifying and updating the csv file for long description

            reader = new CSVReader(new FileReader(new File(longDescFilePath)));
            csvBody = reader.readAll();
            log("csv is coming 2 -->" + csvBody.get(0)[0].toString());

            String longDescriptionExcelText = csvBody.get(1)[2].toString();
            softAssert.assertTrue(longDescText.equalsIgnoreCase(longDescriptionExcelText), "finding Long description from excel and checking it's comming correctly");

            String[] longDescArrValue = longDescriptionExcelText.trim().split(" ");
            Integer upatedLongVal = Integer.parseInt(longDescArrValue[longDescArrValue.length - 1]) + 1;
            longDescArrValue[longDescArrValue.length - 1] = upatedLongVal.toString();
            longDescriptionExcelText = String.join(" ", longDescArrValue);

            csvBody.get(1)[2] = longDescriptionExcelText;

            writer = (CSVWriter) new CSVWriterBuilder(new FileWriter(longDescFilePath))
                    .withSeparator(',')
                    .withQuoteChar(CSVWriter.NO_QUOTE_CHARACTER)
                    .build();

            writer.writeAll(csvBody);
            writer.close();

            log(shortDescText + "----" + longDescText);

            reader.close();

            //reading classification data
            Path currentPath = Paths.get("");
            String currentPathOfClassificationData = currentPath.toAbsolutePath().toString() + "\\Classification data upload test.csv";
            reader = new CSVReader(new FileReader(new File(currentPathOfClassificationData)));
            csvBody = reader.readAll();

            String className = csvBody.get(1)[1].toString();

            log(className + " ----- " + uiClassName);
            softAssert.assertTrue(className.equals(uiClassName), "Asserting class name is coming properly in description");

            reader.close();

            common.pause(10);
            common.waitUntilElementToBeVisible(closeBtn);
            common.findElementBy(closeBtn, "find close summary button and click").click();

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }

    }

    public void changeProcessOnInitialCutoverRecord(SoftAssert softAssert, String recordNumber) {
        common.pause(10);

        searchDataset();
        common.pause(10);
        common.log("recordNumber " + recordNumber);
        searchRecord(recordNumber);
        common.pause(10);

        List<WebElement> allRecordsAfterSearch = driver.findElements(By.xpath("//tbody/tr"));
        WebElement targetRecord = null;

        for (WebElement record : allRecordsAfterSearch) {
            List<WebElement> allColumnOfRecord = record.findElements(By.tagName("td"));
            String searchedRecordNumber = allColumnOfRecord.get(1).getText().toString();
            if (searchedRecordNumber.equals(recordNumber)) {
                targetRecord = record;
                log("record is coming --> " + searchedRecordNumber);
            }
        }

        WebElement elipsisButton = targetRecord.findElement(By.tagName("button"));
        elipsisButton.click();
        common.pause(5);

        common.waitUntilElementToBeVisible(editOption);
        common.findElementBy(editOption, "Finding Edit button and clicking on it").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(quickIntegrationFlowButton);
        common.findElementBy(quickIntegrationFlowButton, "finding quick integration flow and clicking on it").click();

        common.pause(20);

        //adding and changing value of record

        common.waitUntilElementToBeVisible(industrySec);
        WebElement industrySector = common.findElementBy(industrySec, "finding industry sec input field");
        industrySector.clear();
        common.pause(5);
        industrySector.sendKeys("Mechanical engineering");
        common.pause(15);
        Actions ac = new Actions(driver);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(5);

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        WebElement unitOfWeightInput = common.findElementBy(unitOfWeightFieldInputField, "finding unit of waight input field");
        unitOfWeightInput.clear();
        common.pause(5);
        unitOfWeightInput.sendKeys("Gram");
        common.pause(15);
        ac = new Actions(driver);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(5);


        // language grid
        List<WebElement> gridRowPresentOrNot = driver.findElements(By.xpath(
                "//td[@role='cell']//lib-button[@type='plain']//mat-icon[@role='img'][normalize-space()='ellipsis-h'] | //td[@role='cell']//lib-button[@type='plain']//mat-icon[@role='img']"));
        common.log("gridRowPresentOrNot size " + gridRowPresentOrNot.size());
        if (gridRowPresentOrNot.size() > 0) {
            common.findElementBy(actionIconGrid, "Click on first value action icon").click();
            common.pause(10);
            common.findElementBy(editOption, "Click on Edit option").click();
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();
            common.waitUntilElementToBeVisible(englishLanguage);
            common.findElementBy(englishLanguage, "Select English language from option").click();
            common.pause(10);
            common.findElement(materialDescField).sendKeys(Keys.META, "a");
            common.pause(2);
            common.findElement(materialDescField).sendKeys(Keys.CONTROL, "a");
            common.pause(2);
            common.findElement(materialDescField).sendKeys(Keys.DELETE);
            common.pause(5);
            common.findElementBy(materialDescFieldBlank, "Enter material description").sendKeys("New Material");
            common.pause(20);
            common.findElementBy(saveFormView, "Click on save on form view").click();
        } else {
            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(30);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();
            common.waitUntilElementToBeVisible(englishLanguage);
            common.findElementBy(englishLanguage, "Select English language from option").click();
            common.pause(10);
            common.findElementBy(materialDescField, "Enter material description").sendKeys("New Material");
            common.pause(20);
            common.findElementBy(saveFormView, "Click on save on form view").click();
        }

        common.waitUntilElementToBeVisible(mrpInputTypeInputField);
        WebElement mrpTypeInputfield = common.findElementBy(mrpInputTypeInputField, "finding mrp type input field and sending search string");
        mrpTypeInputfield.clear();
        mrpTypeInputfield.sendKeys("ND");
        common.pause(15);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(5);

        common.waitUntilElementToBeVisible(availibilityCheckInput);
        common.findElementBy(availibilityCheckInput, "finding availabilityCheckInput and sending empty string").click();
        common.pause(15);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(5);

        common.waitUntilElementToBeVisible(textABCIndicator);
        WebElement abcInicatior = common.findElementBy(textABCIndicator, "finding abc indicator and sending search string");
        abcInicatior.clear();
        abcInicatior.sendKeys("B");
        common.pause(15);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(5);

        common.waitUntilElementToBeVisible(loadngGroupField);
        common.findElementBy(loadngGroupField, "finding loading group input field and sending key as 0001").sendKeys("0001");
        common.pause(15);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(5);

        /*
         * common.waitUntilElementToBeVisible(saveButton);
         * common.findElementBy(saveButton,
         * "finding save button and clicking on it").click();
         */

        // submit
        common.pause(10);
        common.log("Click on submit button");
        common.jsClick(approveButton);
        common.pause(20);

    }

    public void verifySummeryForCutoverChangeRecord(SoftAssert softAssert, String recordNumber) {
        common.pause(10);

        /*
         * searchDataset(); common.pause(10); searchRecord(recordNumber);
         */
        common.pause(10);

        List<WebElement> allRecordsAfterSearch = driver.findElements(By.xpath("//tbody/tr"));
        WebElement targetRecord = null;

        for (WebElement record : allRecordsAfterSearch) {
            List<WebElement> allColumnOfRecord = record.findElements(By.tagName("td"));
            String searchedRecordNumber = allColumnOfRecord.get(1).getText().toString();
            if (searchedRecordNumber.equals(recordNumber)) {
                targetRecord = record;
                log("record is coming --> " + searchedRecordNumber);
            }
        }

        WebElement elipsisButton = targetRecord.findElement(By.tagName("button"));
        elipsisButton.click();
        common.pause(5);

        common.waitUntilElementToBeVisible(summaryButton);
        common.findElementBy(summaryButton, "finding summary button and clicking on it").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(quickIntegrationFlowButton);
        common.findElementBy(quickIntegrationFlowButton, "finding quick integration flow and clicking on it").click();

        common.pause(20);

        String industrySectorValue = common.findElementBy(industrySec, "finding industry sec input field").getAttribute("value");
        log("industry sector value is coming -> " + industrySectorValue);

        softAssert.assertTrue(industrySectorValue.contains("Mechanical engineering"), "industry sector field assertion");

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        String unitOfWeightvalue = common.findElementBy(unitOfWeightFieldInputField, "finding unit of waight input field").getAttribute("value");
        common.log("unit of weight is coming -> " + unitOfWeightvalue);
        common.pause(5);
//	      unitOfWeightInput.sendKeys("Gram");
        softAssert.assertEquals(unitOfWeightvalue, "G -- Gram", "unit of weight is coming properly");

        common.waitUntilElementToBeVisible(mrpInputTypeInputField);
        String mrpTypeInputfieldValue = common.findElementBy(mrpInputTypeInputField, "finding mrp type input field and sending search string").getAttribute("value");
        common.log("mrp type is coming properly -> " + mrpTypeInputfieldValue);
//	      mrpTypeInputfield.sendKeys("ND");
        softAssert.assertTrue(mrpTypeInputfieldValue.contains("ND -- No planning"), "mrp type asserting");

        common.waitUntilElementToBeVisible(availibilityCheckInput);
        String availabilityCheckValue = common.findElementBy(availibilityCheckInput, "finding availabilityCheckInput and sending empty string").getAttribute("value");
        common.log("availability check dropdown data coming -> " + availabilityCheckValue);
//	      softAssert

        common.waitUntilElementToBeVisible(textABCIndicator);
        String abcInicatiorValue = common.findElementBy(textABCIndicator, "finding abc indicator and sending search string").getAttribute("value");
        common.log("abc indicatior value is coming -> " + abcInicatiorValue);
//	      softAssert

        common.waitUntilElementToBeVisible(loadngGroupField);
        String loadingGroupFieldValue = common.findElementBy(loadngGroupField, "finding loading group input field and sending key as 0001").getAttribute("value");
        common.log("loading group field value is coming -> " + loadingGroupFieldValue);
        common.pause(15);
//	      softAssert

    }

    public String[] getRowValuesFromCsv(String filePath, int rowNum) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int currentRow = 0;
            while ((line = br.readLine()) != null) {
                if (currentRow == rowNum) {
                    return line.split(",");
                }
                currentRow++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new String[0];
    }

    public void processCsvFile() {

        String filePath = "C:\\Users\\ChandanKumarRanjan\\OneDrive - Prospecta AD\\Downloads\\projectOn19Aug\\test_automation_script\\headerdata.csv";
        int rowNum = 0;

        String[] rowValues = getRowValuesFromCsv(filePath, rowNum);


        for (String value : rowValues) {
            System.out.println(value);
        }
    }

    public void verifyInitialUploadLogForUser() {
        common.pause(20);
        common.refreshPage();

        common.pause(30);

// Wait for the table to be visible
        common.waitForElementToBeVisible("(//tbody)[2]//tr[1]//td", 30);

// Initialize a boolean flag to track the "Completed" status
        boolean isCompleted = false;

// Get all the <td> elements from the first row
        List<WebElement> allTdFromFirstRow = driver.findElements(By.xpath("(//tbody)[2]//tr[1]//td"));

        common.log("All size printed" + allTdFromFirstRow.size());

// Check if the list has enough elements
        if (allTdFromFirstRow.size() != 0) {

            // Loop until the status in the 8th column is "Completed"
            while (!isCompleted) {
                String status = allTdFromFirstRow.get(6).getText(); // Index 7 corresponds to the 8th column (0-based index)

                System.out.println("COMPLETED".equalsIgnoreCase(status));

                // If the status is "Completed", set the flag to true, stop refreshing, and break the loop
                if ("COMPLETED".equalsIgnoreCase(status)) {
                    isCompleted = true;
                    common.log("Status is already 'Completed'. No more refreshing.");
                    break; // Stop the loop when the status is "Completed"
                } else if ("FAILED".equalsIgnoreCase(status)) {
                    common.log("File upload process failed");
                    break;
                } else {
                    // If not "Completed", refresh the page and wait before checking again
                    System.out.println("Status is not 'Completed'. Refreshing the page...");
                    common.refreshPage();
                    common.pause(30); // Wait before retrying

                    // Re-fetch the <td> elements in case the page refresh changes the content
                    allTdFromFirstRow = driver.findElements(By.xpath("(//tbody)[2]//tr[1]//td"));
                }
            }
        } else {

            // If the row doesn't have enough columns, refresh the page and try again
            System.out.println("Row does not have enough columns. Refreshing the page...");
            common.refreshPage();
            common.pause(30); // Wait before retrying
        }
    }

    public void initialCutoverStaticFilter(String filter) {
        common.waitForElementToBeVisible(statusButton, 30);
        common.waitForElementToBeClickable(statusButton, 30).click();
        common.pause(20);
//common.jsClick(statusButton);
        String dynamcXpath = "//*[contains(text(),'" + filter + "')]/ancestor::label/span[1]";
        common.waitForElementToBeVisible(dynamcXpath, 30);
        common.waitForElementToBeClickable(dynamcXpath, 30).click();
//common.jsClick(dynamcXpath);
        common.pause(10);
        common.waitForElementToBeClickable(initialCutoverApplyFilterButton, 20);
        common.jsClick(initialCutoverApplyFilterButton);
    }

    public void clickOnImportedByIntialCutover(String username) {
        common.waitForElementToBeVisible(importedBy, 30);
        common.waitForElementToBeClickable(importedBy, 30).click();
//common.jsClick(importedBy);
        common.waitForElementToBeVisible(searchUser, 30);
        common.waitForElementToBeClickable(searchUser, 30).click();
//common.jsClick(searchUser);
        common.type(searchUser, username);
        common.waitForElementToBeClickable(clickCheckBox, 30).click();
        common.waitForElementToBeVisible(initialCutoverApplyFilterButton, 30);
        common.waitForElementToBeClickable(initialCutoverApplyFilterButton, 30).click();


    }

    public void verifyImportedBy(String userName, SoftAssert softAssert) {
        common.pause(30);
        List<WebElement> headerWebElements = driver.findElements(By.xpath("(//table)[3]//tr/th"));
        int count = 0;
        for (WebElement e : headerWebElements) {
            common.log("Success: " + e.getText());
            count++;
            if (e.getText().trim().equalsIgnoreCase("Imported By")) {
                break;
            }
        }
        List<WebElement> importedByColumnWebElements = driver.findElements(By.xpath("(//table)[3]//tr/td[" + count + "]"));
        for (WebElement e : importedByColumnWebElements) {
//softAssert.assertEquals(webElements,"The value did not match.");
            softAssert.assertEquals(e.getText().trim(), userName, "The value did not match for UI Value : " + e.getText());
            common.log("imported by user found --> " + e.getText().trim());
        }
    }

    public void verifyStatus(SoftAssert softAssert) {
        common.pause(30);
        List<WebElement> webElements = driver.findElements(By.xpath("(//table)[2]//tr//th[2]/../../..//tbody//tr//td[7]//div//lib-label/span"));
        for (WebElement e : webElements) {
            common.log("Status completed: " + e.getText());

            softAssert.assertEquals(e.getText(), "The value did not match.");
//  softAssert.assertEquals(webElements,"The value did not match.");
            common.log("status by user found");
        }
    }

    public void closeSheetForInitial() {
        common.waitForElementToBeVisible(closeSheetForInitialUpload, 30);
        common.waitForElementToBeClickable(closeSheetForInitialUpload, 30).click();
        common.waitForElementToBeVisible(closeSheetForSetting, 30);
        common.waitForElementToBeClickable(closeSheetForSetting, 30);
        common.jsClick(closeSheetForSetting);

    }

    public String verifyProcessLog(String filePath) {
        String recordNumber = "";
        String searchedRecordNumber = "";
        CSVReader reader = null;
        try {
            // Parsing the CSV file to get the record number
            reader = new CSVReader(new FileReader(new File(filePath)));
            List<String[]> csvBody = reader.readAll();
            log("csv is comming -->" + csvBody.get(0)[0].toString());
            // Getting the record number from the CSV
            recordNumber = csvBody.get(1)[0].toString();
            // Searching for the record
            searchRecord(recordNumber);


            // Finding all records after search
            List<WebElement> allRecordsAfterSearch = driver.findElements(By.xpath("//tbody/tr"));
            WebElement targetRecord = null;
            // Looping through the records and matching with the searched record number
            for (WebElement record : allRecordsAfterSearch) {
                List<WebElement> allColumnOfRecord = record.findElements(By.tagName("td"));
                searchedRecordNumber = allColumnOfRecord.get(1).getText().toString();
                if (searchedRecordNumber.equals(recordNumber)) {
                    targetRecord = record;
                    log("record is comming --> " + searchedRecordNumber);
                }
            }
            // Verifying the process log for the target record
            if (targetRecord != null) {
                verifyProcessLog(null, targetRecord); // Assuming you have a method to verify process logs
            } else {
                log("Record not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return searchedRecordNumber;
    }

    public void pagination() {
        common.waitForElementToBeVisible(paginationInitialCutover, 30);
        common.waitForElementToBeClickable(paginationInitialCutover, 20).click();
        common.log("Pagination button clicked");
    }

    public void validationMessageForWrongCsvFile(SoftAssert softAssert) {
        common.waitForElementToBeVisible(viewMoreOptions, 30);
        common.waitForElementToBeClickable(viewMoreOptions, 30).click();
        common.log("view more option is clicked");

    }

    public void validationMessageText(SoftAssert softAssert) {
        String dynamicXpath = "//tr[1]/td[count(//*[contains(text(),'Info')]/ancestor::tr/th)][contains(@class,'mat-column-info')]//lib-text-line//span[1]";
        common.waitForElementToBeVisible(dynamicXpath, 30);

        WebElement element = driver.findElement(By.xpath(dynamicXpath));
        String actualText = element.getText();

        String expectedText = "Column names can’t have special characters. Please fix 'mat-type'.";

        softAssert.assertEquals(actualText, expectedText, "Text in the Info column is not as expected.");
        common.log("Assertion passed");
    }

    public void validationMessageTextForWrongCharacter(SoftAssert softAssert) {
        String dynamicXpath = "//tr[1]/td[count(//*[contains(text(),'Info')]/ancestor::tr/th)][contains(@class,'mat-column-info')]//lib-text-line//span[1]";
        common.waitForElementToBeVisible(dynamicXpath, 30);

        WebElement element = driver.findElement(By.xpath(dynamicXpath));
        String actualText = element.getText();

        String expectedText = "Column names can’t have special characters. Please fix 'Loading group'.";

        softAssert.assertEquals(actualText, expectedText, "Text in the Info column is not as expected.");
        common.log("Assertion passed");
    }

}




