package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.CreationOfParentWithChild;

import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


public class LanguageTranslationPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;
    String num;

    public LanguageTranslationPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
        num = new String(common.generateRandomNumber(2));
    }

    public void verifyLanguageTranslation_QAA_462() throws IOException, AWTException, InterruptedException {

        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();
        common.waitUntilElementToBeVisible(settingsProfile);
        common.findElementBy(settingsProfile, "Click on Setting button").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(organizationProfile);
        common.findElementBy(organizationProfile, "Click on organization button").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(language);
        common.findElementBy(language, "click on language button").click();
        common.pause(15);
        common.findElementBy(downloadLanguage, "click on Download language file button").click();

        common.waitUntilElementToBeVisible(languageSearch);
        common.findElementBy(languageSearch, "click on dataset search").click();
        common.pause(10);
        common.type(languageSearch, "Material Master");
        common.pause(10);
        common.waitUntilElementToBeVisible(materialMasterForDownloadLang);
        common.jsClick(materialMasterForDownloadLang);

        common.waitUntilElementToBeVisible(metadata);
        common.findElementBy(metadata, "Click on Metadata checkbox").click();
        common.pause(10);
        common.findElementBy(forms, "Click on Metadata checkbox").click();
        common.pause(10);
        common.findElementBy(businessRules, "Click on Metadata checkbox").click();
        common.pause(10);
        common.findElementBy(flows, "Click on Metadata checkbox").click();
        common.pause(10);

        common.findElementBy(download, "Click on Download button").click();
        common.pause(40);
        common.jsClick(clickHere);
        common.log("Click on Click Here button");
        common.pause(30);
        common.jsClick(clickHereJob);
        common.pause(50);

        // extract zip folder
        extractDownloadedFiles();

        // data manipulation
        updateBusinessRules();
        updateFlows();
        updateForms();
        updateMetadata();

        common.pause(20);

        common.jsClick(closeIconJob);
        common.log("Closing the Jobs");
        common.pause(15);

        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();

        common.waitUntilElementToBeVisible(settingsProfile);
        common.findElementBy(settingsProfile, "Click on Setting button").click();

        common.waitUntilElementToBeVisible(organizationProfile);
        common.findElementBy(organizationProfile, "Click on Organization button").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(language);
        common.findElementBy(language, "Click on Language button").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(uploadLanguage);
        common.log("Renaming files");

        renameFiles();
        common.pause(10);

        common.log("Uploading files");
        uploadFiles();
        common.pause(20);

        common.waitUntilElementToBeVisible(myProfile);
        common.findElement(myProfile).click();
        common.waitUntilElementToBeVisible(closeSettingsProfile1);
        common.findElementBy(closeSettingsProfile1, "Clicking Profile Setting icon").click();
        // deleting files.
        deleteUploadedFiles();

        common.pause(15);
        if (common.isDisplayed(closeSettingsProfile1)) {
            common.findElement(closeSettingsProfile1).click();
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(dataTab);
        common.startTime();
        common.refreshPage();
        common.pause(20);
        common.log("Click on Data Tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.pause(25);


        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");
        common.pause(15);
        common.waitUntilElementToBeVisible(materialMaster);
        common.pause(15);
        common.findElement(materialMaster).click();
        common.waitUntilElementToBeVisible(editDatasetIcon);
        common.findElementBy(editDatasetIcon, "Clicking on edit dataset icon").click();
        common.pause(25);

        driver.get("https://qar.masterdataonline.com/ui/pl/index.html#/home/list/fields/504349?update=true&s=1");
        common.pause(50);
        WebElement webElement = common.findElementBy(searchFields, "search fields");
        webElement.sendKeys("FLD_012988660");
        common.pause(20);
        common.waitUntilElementToBeVisible(abcIndicator);
        WebElement webElement1 = common.findElement(abcIndicator);
        String field = webElement1.getText();
        String actual0 = field.split("__/")[0];
//       String actual1 = field.split("__/")[1];
        common.assertTwoValuesAreEqual(actual0.toLowerCase(), "Wskaźnik ABC".toLowerCase());
        // common.assertTwoValuesAreEqual(actual1,num);
        common.log(actual0.toLowerCase() + " " + "Wskaźnik ABC".toLowerCase());
        //  common.log(actual1 +" "+ num);

        common.pause(20);
        common.waitUntilElementToBeVisible(discardButton);
        common.findElementBy(discardButton, "Clicking discard Button").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(formsAndRulesButton);
        common.findElementBy(formsAndRulesButton, "Clicking on Forms and Rules button").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(formsList);
        common.findElementBy(formsList, "Clicking on forms").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(formsSearch);
        WebElement form = common.findElementBy(formsSearch, "Searching 'Material Master Initiator' form");
        form.sendKeys("Material Master Initiator");
        common.pause(25);
        common.waitUntilElementToBeVisible(myForm);
        WebElement myform = common.findElement(myForm);
        myform.click();
        common.pause(20);
        String actualHeader = common.findElement(formHeader).getText();
        String expectedHeader = "Dane nagłówka" + "__/" + num;
        common.log(actualHeader + "---" + expectedHeader);
        common.pause(10);
        common.scrollToElement(formBasicData);
        common.waitUntilElementToBeVisible(formBasicData);

        String actualbasicData = common.findElement(formBasicData).getText();
        String expectedbasicData = "Podstawowe dane 1" + "__/" + num;
        //  common.assertTwoValuesAreEqual(actualbasicData,expectedbasicData);
        common.log(actualbasicData + "---" + expectedbasicData);
        common.pause(20);
        common.findElement(formCloseIcon).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(businessRulesList);
        common.findElementBy(businessRulesList, "Clicking on business rule ").click();
        common.pause(35);

        common.waitUntilElementToBeVisible(translatedBusinessRule);
        String actualbusiness = common.findElementBy(translatedBusinessRule, "Clicking on 'Material type is ERSA and Country is India'").getText();
        String expectedbusiness = "Rodzaj materiału to ERSA";
        common.log(actualbusiness);
        common.log(expectedbusiness);
        common.assertTwoValuesAreEqual(actualbusiness, expectedbusiness);
        common.findElementBy(closingFormListWindow, "Closing form and business rules ").click();
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.pause(20);
        common.waitUntilElementToBeVisible(newRecordPolish);
        common.findElement(newRecordPolish).click();
        common.pause(20);
        common.waitUntilElementToBeVisible(SearchFlow);
        common.findElement(SearchFlow).sendKeys("Sekwencyjna");
        common.pause(20);
        WebElement transFlow = common.findElement(translatedFlow);
        String actualFlow = transFlow.getText();
        String expectedFlow = "Sekwencyjna kontrola jakości" + "__/" + num;
        common.log(actualFlow);
        common.log(expectedFlow);
        common.assertTwoValuesAreEqual(actualFlow, expectedFlow);
        common.pause(10);

        WebElement datatab = common.findElement(dataTab);
        String translatedDataTab = datatab.getText();
        String expectedDatatab = "Dane";
        common.log(translatedDataTab);
        common.log(expectedDatatab);
        common.assertTwoValuesAreEqual(translatedDataTab, expectedDatatab);
        common.pause(25);

    }

    private void deleteUploadedFiles() throws IOException {
        Path currentRelativePath = Paths.get("");
        String zipFilePath = currentRelativePath.toAbsolutePath().toString();
        zipFilePath += "\\downloads\\";
        File folder = new File(zipFilePath);
        File[] files = folder.listFiles();
        File selectedFile = new File("");

        for (int i = 0; i < files.length; i++) {

            selectedFile = files[i];
            common.log("deleting file " + selectedFile);
            common.pause(10);
            Files.delete(selectedFile.toPath());

            common.pause(10);

        }
    }

    private void uploadFiles() throws AWTException, IOException {
        Path currentRelativePath = Paths.get("");
        String zipFilePath = currentRelativePath.toAbsolutePath().toString();
        zipFilePath += "\\downloads\\";

        File folder = new File(zipFilePath);
        File[] files = folder.listFiles();
        File selectedFile = new File("");

        for (int i = 0; i < files.length - 1; i++) {

            selectedFile = files[i];

            common.log("uploading file " + selectedFile);
            uploadFile(selectedFile.getAbsolutePath());
            common.pause(50);
        }

    }

    private void renameFiles() throws IOException {
        Path currentRelativePath = Paths.get("");
        String zipFilePath = currentRelativePath.toAbsolutePath().toString();
        zipFilePath += "\\downloads\\";

        File folder = new File(zipFilePath);
        File[] files = folder.listFiles();

        if (files != null) {
            for (int i = 0; i < files.length - 1; i++) {
                File selectedFile = files[i];

                if (selectedFile.isFile()) {
                    String oldName = selectedFile.getName();
                    String newName = oldName.split("_5")[0] + "_504349.xlsx";

                    Path oldPath = Paths.get(zipFilePath, oldName);
                    Path newPath = Paths.get(zipFilePath, newName);
                    common.pause(70);
                    try {
                        Files.move(oldPath, newPath);
                        common.pause(50);
                    } catch (IOException e) {
                        e.printStackTrace();
                        common.log("Failed to move or upload file: " + e.getMessage());
                    }
                }
            }
        }
    }

    private void updateBusinessRules() throws IOException {
        String fileName = getFileName("BusinessRules");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Business rule details", "BusinessRules");
        XSSFSheet businessSheet = common.getDataFromExcelSheetv4("Business rule details", "BusinessRules");
        common.log(translationSheet.getSheetName());
        int transRowCount = translationSheet.getPhysicalNumberOfRows();
        common.log(String.valueOf(transRowCount));
        int businessRowCount = businessSheet.getPhysicalNumberOfRows();

        for (int i = 0; i < transRowCount; i++) {

            String bussinessRuleId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String bussinessRuleType = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String bussinessRuleDetails = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String businessEnglish = translationSheet.getRow(i).getCell(3).getStringCellValue();
            String bussinessPolish = translationSheet.getRow(i).getCell(4).getStringCellValue();
            String bussinessGerman = translationSheet.getRow(i).getCell(5).getStringCellValue();

            String[] wordsPolish = bussinessPolish.split("__/");
            String[] wordsGerman = bussinessGerman.split("__/");

            if (i > 0) {

                bussinessPolish += "__/" + num;
                bussinessGerman += "__/" + num;

            }

            common.log(bussinessRuleId);
            common.log(bussinessRuleType);
            common.log(bussinessRuleDetails);
            common.log(businessEnglish);
            common.log(bussinessPolish);
            common.log(bussinessGerman);
            common.log(String.valueOf(i));
            common.log(fileName);
            common.log(businessSheet.getSheetName());
            common.setCellData(fileName, businessSheet.getSheetName(), bussinessRuleId, i, 0);
            common.setCellData(fileName, businessSheet.getSheetName(), bussinessRuleType, i, 1);
            common.setCellData(fileName, businessSheet.getSheetName(), bussinessRuleDetails, i, 2);
            common.setCellData(fileName, businessSheet.getSheetName(), businessEnglish, i, 3);
            common.setCellData(fileName, businessSheet.getSheetName(), bussinessPolish, i, 4);
            common.setCellData(fileName, businessSheet.getSheetName(), bussinessGerman, i, 5);

        }

    }

    // update forms
    private void updateForms() throws IOException {
        updateFormsDetails();
        updateSectionDetails();
    }

    private void updateSectionDetails() throws IOException {
        String fileName = getFileName("Forms");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Section details", "Forms");
        XSSFSheet flowsSheet = common.getDataFromExcelSheetv4("Section details", "Forms");

        int transRowCount = translationSheet.getPhysicalNumberOfRows();
        int businessRowCount = flowsSheet.getPhysicalNumberOfRows();

        for (int i = 0; i < transRowCount; i++) {

            String formId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String formName = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String sectionId = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String sectionEnglish = translationSheet.getRow(i).getCell(3).getStringCellValue();
            String sectionPolish = translationSheet.getRow(i).getCell(4).getStringCellValue();
            String sectionGerman = translationSheet.getRow(i).getCell(5).getStringCellValue();

            if (i > 0) {

                sectionPolish += "__/" + num;
                sectionGerman += "__/" + num;

            }

            common.log(formId);
            common.log(formName);
            common.log(sectionId);
            common.log(sectionEnglish);
            common.log(sectionPolish);
            common.log(sectionGerman);

            common.setCellData(fileName, flowsSheet.getSheetName(), formId, i, 0);
            common.setCellData(fileName, flowsSheet.getSheetName(), formName, i, 1);
            common.setCellData(fileName, flowsSheet.getSheetName(), sectionId, i, 2);
            common.setCellData(fileName, flowsSheet.getSheetName(), sectionEnglish, i, 3);
            common.setCellData(fileName, flowsSheet.getSheetName(), sectionPolish, i, 4);
            common.setCellData(fileName, flowsSheet.getSheetName(), sectionGerman, i, 5);

        }
    }

    private void updateFormsDetails() throws IOException {
        String fileName = getFileName("Forms");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Form details", "Forms");
        XSSFSheet flowsSheet = common.getDataFromExcelSheetv4("Form details", "Forms");

        int transRowCount = translationSheet.getPhysicalNumberOfRows();
        int businessRowCount = flowsSheet.getPhysicalNumberOfRows();

        for (int i = 0; i < transRowCount; i++) {

            String formId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String formEnglish = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String formPolish = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String formGerman = translationSheet.getRow(i).getCell(3).getStringCellValue();

            if (i > 0) {
                formPolish += "__/" + num;
                formGerman += "__/" + num;

            }

            common.log(formId);
            common.log(formEnglish);
            common.log(formPolish);
            common.log(formGerman);

            common.setCellData(fileName, flowsSheet.getSheetName(), formId, i, 0);
            common.setCellData(fileName, flowsSheet.getSheetName(), formEnglish, i, 1);
            common.setCellData(fileName, flowsSheet.getSheetName(), formPolish, i, 2);
            common.setCellData(fileName, flowsSheet.getSheetName(), formGerman, i, 3);

        }
    }

    //update flows
    private void updateFlows() throws IOException {
        updateFlowDetails();
        updateFlowSteps();
    }

    private void updateFlowSteps() throws IOException {
        String fileName = getFileName("Flows");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Step details", "Flows");
        XSSFSheet flowsSheet = common.getDataFromExcelSheetv4("Step details", "Flows");

        int transRowCount = translationSheet.getPhysicalNumberOfRows();
        int businessRowCount = flowsSheet.getPhysicalNumberOfRows();

        for (int i = 0; i < transRowCount; i++) {

            String flowId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String flowName = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String stepId = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String stepEnglish = translationSheet.getRow(i).getCell(3).getStringCellValue();
            String stepPolish = translationSheet.getRow(i).getCell(4).getStringCellValue();
            String stepGerman = translationSheet.getRow(i).getCell(5).getStringCellValue();

            if (i > 0) {

                stepPolish += "__/" + num;
                stepGerman += "__/" + num;

            }

            common.log(flowId + " " + flowName + " " + stepId + " " + stepId + " " + stepPolish + " " + stepGerman);

            common.setCellData(fileName, flowsSheet.getSheetName(), flowId, i, 0);
            common.setCellData(fileName, flowsSheet.getSheetName(), flowName, i, 1);
            common.setCellData(fileName, flowsSheet.getSheetName(), stepId, i, 2);
            common.setCellData(fileName, flowsSheet.getSheetName(), stepEnglish, i, 3);
            common.setCellData(fileName, flowsSheet.getSheetName(), stepPolish, i, 4);
            common.setCellData(fileName, flowsSheet.getSheetName(), stepGerman, i, 5);

        }
    }

    private void updateFlowDetails() throws IOException {
        String fileName = getFileName("Flows");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Flow details", "Flows");
        XSSFSheet flowsSheet = common.getDataFromExcelSheetv4("Flow details", "Flows");

        int transRowCount = translationSheet.getPhysicalNumberOfRows();
        int businessRowCount = flowsSheet.getPhysicalNumberOfRows();

        for (int i = 0; i < transRowCount; i++) {

            String flowId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String flowNameEnglish = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String flowPolish = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String flowGerman = translationSheet.getRow(i).getCell(3).getStringCellValue();

            if (i > 0) {

                flowPolish += "__/" + num;
                flowGerman += "__/" + num;

            }

            common.log(flowId + " " + flowNameEnglish + " " + flowPolish + " " + flowGerman);

            common.setCellData(fileName, flowsSheet.getSheetName(), flowId, i, 0);
            common.setCellData(fileName, flowsSheet.getSheetName(), flowNameEnglish, i, 1);
            common.setCellData(fileName, flowsSheet.getSheetName(), flowPolish, i, 2);
            common.setCellData(fileName, flowsSheet.getSheetName(), flowGerman, i, 3);

        }
    }

    // upload files.
    public void uploadFile(String path) throws AWTException {
        common.log("<b>Verifying Uploading file</b>");

        StringSelection s = new StringSelection(new File(path).getAbsolutePath());

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
        common.log("Click on upload button");
        common.waitUntilElementToBeVisible(uploadLanguage);
        common.findElementBy(uploadLanguage, "clicking on upload ").click();
        WebElement fileInput = driver.findElement(By.xpath("//input[@type='file' and @class='hide-input']"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", fileInput);

        // Send the file path to the input element
        fileInput.sendKeys(path);
        common.pause(30);

        common.pause(10);
        log("file uploaded.");
    }

    private void updateMetadata() throws IOException {

        updateDataset();
        updateHierarchydetails();
        updateFieldValues();

    }

    private void updateHierarchydetails() throws IOException {

        String fileName = getFileName("Metadata");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Hierarchy details", "Metadata");
        XSSFSheet hierarchySheet = common.getDataFromExcelSheetv4("Hierarchy details", "Metadata");

        int rowCountTranslation = translationSheet.getPhysicalNumberOfRows();
        int rowCountDataset = hierarchySheet.getPhysicalNumberOfRows();

        for (int i = 1; i < rowCountTranslation; i++) {
            String hierarchyId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String hierarchyEnglish = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String hierarchyPolish = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String hierarchyGerman = translationSheet.getRow(i).getCell(3).getStringCellValue();

            if (i > 0) {
                hierarchyPolish = hierarchyPolish + "__/" + num;
                hierarchyGerman = hierarchyGerman + "__/" + num;
            }
            common.log(hierarchyId + " -> " + hierarchyEnglish + " -> " + hierarchyPolish + " ->" + hierarchyGerman);
            common.setCellData(fileName, "Hierarchy details", hierarchyId, i, 0);
            common.setCellData(fileName, "Hierarchy details", hierarchyEnglish, i, 1);
            common.setCellData(fileName, "Hierarchy details", hierarchyPolish, i, 2);
            common.setCellData(fileName, "Hierarchy details", hierarchyGerman, i, 3);

        }
    }

    private void updateFieldValues() throws IOException {

        String fileName = getFileName("Metadata");

        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Field details", "Metadata");
        XSSFSheet fieldSheet = common.getDataFromExcelSheetv4("Field details", "Metadata");
        common.log(translationSheet.getRow(1).getCell(2).getStringCellValue());
        common.log(fieldSheet.getRow(1).getCell(2).getStringCellValue());

        int englishCol = 4;
        int polishCol = 5;
        int germanCol = 6;

        int rowCountTranslation = translationSheet.getPhysicalNumberOfRows();
        int rowCountDataset = fieldSheet.getPhysicalNumberOfRows();

        for (int i = 0; i < 25; i++) {
            String hierarchyId = translationSheet.getRow(i).getCell(0).getStringCellValue();
            String hierarchyName = translationSheet.getRow(i).getCell(1).getStringCellValue();
            String fieldId = translationSheet.getRow(i).getCell(2).getStringCellValue();
            String fieldDetails = translationSheet.getRow(i).getCell(3).getStringCellValue();
            String fieldEnglish = translationSheet.getRow(i).getCell(4).getStringCellValue();
            String fieldPolish = translationSheet.getRow(i).getCell(5).getStringCellValue();
            String fieldGerman = translationSheet.getRow(i).getCell(6).getStringCellValue();

            if (i > 0) {
                fieldPolish += "__/" + num;
                fieldGerman += "__/" + num;

            }

            common.log(fieldId + " -> " + fieldEnglish + " -> " + fieldPolish + " ->" + fieldGerman);
            common.setCellData(fileName, "Field details", hierarchyId, i, 0);
            common.setCellData(fileName, "Field details", hierarchyName, i, 1);
            common.setCellData(fileName, "Field details", fieldId, i, 2);
            common.setCellData(fileName, "Field details", fieldDetails, i, 3);
            common.setCellData(fileName, "Field details", fieldEnglish, i, 4);
            common.setCellData(fileName, "Field details", fieldPolish, i, 5);
            common.setCellData(fileName, "Field details", fieldGerman, i, 6);

        }
    }

    private void updateDataset() throws IOException {

        String fileName = getFileName("Metadata");
        XSSFSheet translationSheet = common.getDataFromExcelSheetv3("Dataset details", "Metadata");

        XSSFSheet datasetSheet = common.getDataFromExcelSheetv4("Dataset details", "Metadata");

        String mmPolish = translationSheet.getRow(1).getCell(1).getStringCellValue();
        String mmGerman = translationSheet.getRow(1).getCell(2).getStringCellValue();
        common.log(mmPolish);
        common.log(mmGerman);

        common.setCellData(fileName, "Dataset details", "Polish (PL)", 0, 3);
        common.setCellData(fileName, "Dataset details", "German (DE)", 0, 4);
        common.setCellData(fileName, "Dataset details", mmPolish, 1, 3);
        common.setCellData(fileName, "Dataset details", mmGerman, 1, 4);
        common.setCellData(fileName, "Dataset details", mmPolish, 2, 3);
        common.setCellData(fileName, "Dataset details", mmGerman, 2, 4);

    }

    private void extractDownloadedFiles() {
        Path currentRelativePath = Paths.get("");
        String zipFilePath = currentRelativePath.toAbsolutePath().toString();
        String destDir = currentRelativePath.toAbsolutePath().toString();
        common.log(zipFilePath);

        destDir += "\\downloads";
        zipFilePath += "\\downloads\\Download_Dataset_504349.zip";

        common.log(zipFilePath);
        common.log(destDir);

        try {
            common.unzip(zipFilePath, destDir);
            System.out.println("Extraction complete.");
        } catch (IOException e) {
            System.out.println("Error extracting zip file: " + e.getMessage());
            e.printStackTrace();
        }
        common.pause(20);

        common.log("extraction done.");
    }

    private String getFileName(String substr) {
        Path currentRelativePath = Paths.get("");
        String zipFilePath = currentRelativePath.toAbsolutePath().toString();
        zipFilePath += "\\downloads\\";
        File folder = new File(zipFilePath);
        File[] files = folder.listFiles();
        File selectedFile = new File("");
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().contains(substr)) {
                selectedFile = files[i];
            }
        }

        return selectedFile.getName();
    }

    public void verifyUserShouldBeAbleToSeeTheLanguageDropdownOnTheSignupOrSigninPage() {

        common.waitUntilElementToBeVisible(fieldDropdownArrow);
        common.assertElementPresent(fieldDropdownArrow);
        common.log("Verified language dropdown is visible.");

        common.waitUntilElementToBeVisible(defaultLanguage);
        common.assertElementPresent(defaultLanguage);
        WebElement language = common.findElement(defaultLanguage);
        String lang = language.getAttribute("value");
        common.log("Verified by default language." + lang);
        common.assertTwoValuesAreEqual(lang, "English");

        String usernameLabel = common.findElement(userName).getText();
        common.assertTwoValuesAreEqual(usernameLabel, "Username");
        common.log("Verified username label is visible in english language >>" + usernameLabel);

        String continueButton = common.findElement(signupContinuebtn).getText();
        common.assertTwoValuesAreEqual(continueButton, "Continue");
        common.log("Verified continue button is visible in english language >>" + continueButton);

        String signUp = common.findElement(signupButton).getText();
        common.assertTwoValuesAreEqual(signUp, "Sign up");
        common.log("Verified sign up link is visible in english language >>" + signUp);

        String accountLabel = common.findElement(dontHaveAccountLabel).getText();
        common.assertTwoValuesAreEqual(accountLabel, "DON'T HAVE AN ACCOUNT?");
        common.log("Verified don't have account label is visible in english language >>" + accountLabel);

        common.waitUntilElementToBeVisible(fieldDropdownArrow);
        common.jsClick(fieldDropdownArrow);
        common.log("Click on dropdown arrow.");

        List<WebElement> languageList = driver.findElements(By.xpath("//div[@id='mat-autocomplete-0']/child::mat-option//span"));
        int list = languageList.size();
        common.log("Total number of language in list >>" + list);

        for (WebElement ele : languageList) {
            common.log("Language in the dropdown >>" + ele.getText());
        }

        String languageCount = Integer.toString(list);
        common.assertTwoValuesAreEqual(languageCount, "27");
        common.log("Verified total count of language in list.");
    }

    public void verifyStaticContentInTheSigninOrSignupPageIsTranslatedOnSelectingAnyLanguage() {

        common.waitUntilElementToBeVisible(fieldDropdownArrow);
        common.jsClick(fieldDropdownArrow);
        common.log("Click on dropdown arrow.");

        common.waitUntilElementToBeVisible(frenchLanguageOption);
        common.jsClick(frenchLanguageOption);
        common.log("Select french language from dropdown.");

        common.waitUntilElementToBeVisible(userName);
        String usernameLabel = common.findElement(userName).getText();
        common.assertTwoValuesAreEqual(usernameLabel, "Nom d'utilisateur");
        common.log("Verified username label is visible in english language >>" + usernameLabel);

        String continueButton = common.findElement(signupContinuebtn).getText();
        common.assertTwoValuesAreEqual(continueButton, "Continuer");
        common.log("Verified continue button is visible in english language >>" + continueButton);

        String signUp = common.findElement(signupButton).getText();
        common.assertTwoValuesAreEqual(signUp, "S'inscrire");
        common.log("Verified sign up link is visible in english language >>" + signUp);

        String accountLabel = common.findElement(dontHaveAccountLabel).getText();
        common.assertTwoValuesAreEqual(accountLabel, "VOUS N'AVEZ PAS DE COMPTE ?");
        common.log("Verified don't have account label is visible in english language >>" + accountLabel);

        common.waitUntilElementToBeVisible(inputViewName);
        common.type(inputViewName, "xyz#$");
        common.log("Enter invalid username.");

        common.waitUntilElementToBeVisible(signupContinuebtn);
        common.jsClick(signupContinuebtn);
        common.log("Click on Continue button.");

        common.waitUntilElementToBeVisible(erroMessageText);
        String errorMessage = common.findElement(erroMessageText).getText();
        common.assertTwoValuesAreEqual(errorMessage, "Nom d'utilisateur invalide, veuillez saisir un nom d'utilisateur correct.");
        common.log("Verified error message >>" + errorMessage);

        common.waitUntilElementToBeVisible(fieldDropdownArrow);
        common.jsClick(fieldDropdownArrow);
        common.log("Click on Dropdown arrow.");

        common.waitUntilElementToBeVisible(englishLanguageOption);
        common.jsClick(englishLanguageOption);
        common.log("Set default Language back to English.");

    }
}