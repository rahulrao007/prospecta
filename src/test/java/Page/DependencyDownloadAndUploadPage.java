package Page;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Utils.Common;
import Utils.Locators;

public class DependencyDownloadAndUploadPage extends Locators {

	public static Common common;
	public static JavascriptExecutor js;

	public DependencyDownloadAndUploadPage(WebDriver driver) {
		super(driver);
		this.common = new Common(driver);
		PageFactory.initElements(this.driver, this);
	}

	static DataFormatter formatter = new DataFormatter();
	public static XSSFSheet ExcelWSheet;
	public static XSSFWorkbook ExcelWBook;
	public static XSSFCell Cell;
	public static XSSFRow Row;

	public void searchDataset() {
		common.pause(10);
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "finding data tab and clicking on it").click();

		common.pause(15);
		common.waitUntilElementToBeVisible(search);
		WebElement searchDataset = common.findElementBy(search, "finding search dataset input tag");
		searchDataset.sendKeys("Material Master");
		common.pause(10);

		common.waitUntilElementToBeVisible(materialMaster);
		common.findElementBy(materialMaster, "Finding and clicking on material master dataset").click();
	}
	

	public String getRuleId() {
		String currentUrl = driver.getCurrentUrl();
		String[] currenUrlArrya = currentUrl.split("/");
		List<String> currentUrlList = Arrays.asList(currenUrlArrya);
		String ruleId = currentUrlList.get(28);

		log(currentUrlList.toString() + "  current urls list is comming properly");
		log(currentUrlList.get(28));

		return ruleId;
	}
	
	
	

	public void openDependencyRule(SoftAssert softAssert, String formNameP) {

		common.pause(10);
		common.waitForElementToBeClickable(driver, formsAndRulesButton, 10);
		common.findElementBy(formsAndRulesButton, "Finding forms and rule button and clicking on it").click();
		common.pause(5);

		common.waitUntilElementToBeVisible(formSearch);
		WebElement formSearchBaar = common.findElementBy(formSearch, "Finging search baar for searching forms");

		List<WebElement> allSearchedForms = driver.findElements(By.xpath("//mat-sidenav//tbody[1]//tr"));
		Integer beforeSearchFormsCount = allSearchedForms.size();

		formSearchBaar.sendKeys(formNameP);
		common.pause(10);

		allSearchedForms = driver.findElements(By.xpath("//mat-sidenav//tbody[1]//tr"));
		Integer afterSearchFormsCount = allSearchedForms.size();

		log("after search and before searhc " + afterSearchFormsCount + " --- " + beforeSearchFormsCount);

		softAssert.assertTrue(beforeSearchFormsCount > afterSearchFormsCount,
				"asserting and checking the search is working fine for forms or not");

		for (WebElement singleForm : allSearchedForms) {

			List<WebElement> allColumn = singleForm.findElements(By.tagName("td"));
			WebElement formNameColumn = allColumn.get(1);
			String formName = formNameColumn.getText();
			log(formName + " form name is comming properly");

			if (formName.equalsIgnoreCase(formNameP)) {
				allColumn.get(0).findElement(By.tagName("div")).click();
				break;
			}
		}

		common.waitUntilElementToBeVisible(editOption);
		common.findElementBy(editOption, "finding edit form button and clicking on it").click();
		common.pause(15);

		common.waitUntilElementToBeVisible(dependencyRule);
		common.findElementBy(dependencyRule, "Finding and clicking on dependency rule button").click();

	}
	
	
	public void closeDependencyRuleSideSheet() {
		common.pause(20);
		common.waitUntilElementToBeVisible(closeIconForDependencyRuleSideSheet);
		common.findElementBy(closeIconForDependencyRuleSideSheet,
				"finding dependency rule side sheet close button and click").click();

		common.waitUntilElementToBeVisible(closeEditFormSideSheet);
		common.findElementBy(closeEditFormSideSheet, "Fingding and clicking on close edit form side sheet").click();
		common.pause(5);
		
		common.waitForElementToBeClickable(driver, closeFormSideSheet, 10);
		common.findElementBy(closeFormSideSheet, "Fingding and clicking on close edit form side sheet").click();
		common.pause(15);
	}
	
	
	

	public void downloadDependencyRule(SoftAssert softAssert) throws IOException {

		searchDataset();

		openDependencyRule(softAssert, "Material Creation Form INI");

		common.waitUntilElementToBeVisible(headerDependencyRule);
		common.findElementBy(headerDependencyRule, "Finding header dependency rule and clicking on it").click();
		common.pause(10);

		// Finding all conditions which is defined already
		List<WebElement> allRowOfConditions = driver.findElements(By.xpath("//tbody/mat-row"));
		Integer allConditionsSize = allRowOfConditions.size();
		Map<String, String> allConditions = new HashMap();

		for (WebElement webEle : allRowOfConditions) {

			List<WebElement> columns = webEle.findElements(By.tagName("mat-cell"));
			String fieldVlaue = columns.get(2).getText();
			allConditions.put(fieldVlaue, "tst");
		}

		String ruleId = getRuleId();

		common.waitUntilElementToBeVisible(eliplseIconOnDependencyRulePage);
		common.findElementBy(eliplseIconOnDependencyRulePage,
				"Finding elipse icon on dependency rule page and clicking on it").click();

		common.waitUntilElementToBeVisible(saveRuleToFile);
		common.findElementBy(saveRuleToFile, "Finding save to file button and clicking on it").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(libBannerForSaveRuleToFile);
		String message = common.findElementBy(libBannerForSaveRuleToFile,
				"Finding banner while we perform save to file dependency rule operation").getText();
		log(message + " banner and message is coming");
		softAssert.assertTrue(
				message.contains("Dependency combination download started... We will send email once completed."),
				"asserting and checking banner message is comming properly or not while doing save to file operation");

		closeDependencyRuleSideSheet();
		
		common.log("Click on Jobs icon");
		common.jsClick(jobsIcon);
		common.pause(10);
		common.refreshPage();
		common.pause(10);

		for (int i = 0; i <= 5; i++) {
			if (common.isElementDisplayed(downloadDependencyCompletedText)) {

				String downloadStatus = common.findElement(completedStatusForDownloadDependency).getText();
				common.log("Get the status of dropdown sync from Jobs: " + downloadStatus);
				common.pause(5);
				softAssert.assertEquals(downloadStatus, "COMPLETED", "Checking dependency download status");

				common.findElementBy(downloadDependencyFromJob, "downloading dependency rule file from job").click();
				common.pause(25);
				break;
			} else {
				common.refreshPage();
				common.pause(20);
			}
		}

		Path currentPath = Paths.get("");
		String downloadeFilePath = currentPath.toAbsolutePath().toString() + "//downloads//Rule_" + ruleId + "..xlsx";

		List<String> allSourceValue = new ArrayList<String>();

		formatter = new DataFormatter();
		FileInputStream fin = new FileInputStream(downloadeFilePath);
		ExcelWBook = new XSSFWorkbook(fin);
		ExcelWSheet = ExcelWBook.getSheet(ruleId);

		int rowCount = ExcelWSheet.getLastRowNum();
		for (int i = 3; i <= rowCount; i++) {

			Row = ExcelWSheet.getRow(i);
			Cell = Row.getCell(0);
			String data = Cell.getStringCellValue();
			allSourceValue.add(data);
		}

		log(allSourceValue.toString() + " -- all source data is comming");

		for (int i = 0; i < allSourceValue.size(); i++) {
			softAssert.assertTrue(allConditions.containsKey(allSourceValue.get(i)),
					"asserting source value from excel file and ui");
		}

		fin.close();
		File tempFile = new File(downloadeFilePath);
		tempFile.deleteOnExit();

		common.log("Close jobs");
		common.jsClick(closeJobsIcon);
		common.pause(5);

		common.pause(20);
	}
	
	
	

	public void downloadDependencyTemplate(SoftAssert softAssert) {

		searchDataset();
		openDependencyRule(softAssert, "Dependency form");

		common.waitForElementToBeClickable(driver, addDependencyRule, 10);
		common.findElementBy(addDependencyRule, "finding and clicking on add button for adding new dependency rule")
				.click();
		common.pause(5);

		common.waitForElementToBeClickable(driver, addNewDependencyRule, 10);
		common.findElementBy(addNewDependencyRule, "finding and clicking on add new button for dependency rule")
				.click();

		common.pause(17);
		common.waitForElementToBeClickable(driver, ellipsisIconForRule,10);
		common.findElement(ellipsisIconForRule).click();
		
		common.waitForElementToBeClickable(driver, renameDependencyRule, 10);
		common.findElement(renameDependencyRule).click();
		
		common.waitUntilElementToBeVisible(renameInputTag);
		WebElement renameInputTagForRule = common.findElement(renameInputTag);
		renameInputTagForRule.clear();
		common.pause(5);
		renameInputTagForRule.sendKeys("DependencyRuleTest");
		
		common.pause(10);
		String ruleId = getRuleId();

		// defining source and target field;
		// Industry Sector
		WebElement sourceInputField = common.findElementBy(sourceInputInDependency, "finding source input field");
		sourceInputField.sendKeys("Industry Sector");
		common.pause(10);

		Actions action = new Actions(driver);
		action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();

		WebElement tartgInputField = common.findElementBy(targetInputInDependency, "finding target input field");
		
		tartgInputField.sendKeys("Plant");
		common.pause(10);
		common.waitForElementToBeClickable(driver, plantTargetField, 10);
		common.findElementBy(plantTargetField, "finding and clicking on division target field").click();

		tartgInputField.sendKeys("Purchasing Org");
		common.pause(10);
		common.waitForElementToBeClickable(driver, purchagingOrgTargetField, 10);
		common.findElementBy(purchagingOrgTargetField, "finding and clicking on purchaging org target field").click();
		
		
		tartgInputField.sendKeys("Number of sheets");
		common.pause(10);
		common.waitForElementToBeClickable(driver, numberOfSheetTargetField, 10);
		common.findElementBy(numberOfSheetTargetField, "finding and clicking on purchaging org target field").click();
		
		
		common.waitForElementToBeClickable(driver, saveDependencyRule, 10);
		common.findElementBy(saveDependencyRule, "finding and clicking on save button for dependency rule").click();

		common.pause(15);

		common.waitUntilElementToBeVisible(eliplseIconOnDependencyRulePage);
		common.findElementBy(eliplseIconOnDependencyRulePage,
				"Finding elipse icon on dependency rule page and clicking on it").click();

		common.waitForElementToBeClickable(driver, downloadDependencyTemplate, 10);
		common.findElementBy(downloadDependencyTemplate,
				"finding and clicking on download template button for dependency rule").click();
		common.pause(20);

		Path currentPath = Paths.get("");
		String downloadedTemplateFilePath = currentPath.toAbsolutePath().toString()
				+ "\\downloads\\DependencyTemplate_" + ruleId + ".xlsx";
		
//		uploadAndVerifyEmptyTemplate(softAssert, downloadedTemplateFilePath, true);
		
		closeDependencyRuleSideSheet();
		
		
		//Uploading Dependency rule with wrong data{}
//		fillTheDownloadedDependencyTemplate(downloadedTemplateFilePath, ruleId, true);
//		common.pause(5);
//		
//		openDependencyRule(softAssert, "Dependency form");
//		common.pause(15);
//		common.refreshPage();
//		common.pause(15);
//		common.waitForElementToBeClickable(driver, rule_1_Dependency, 10);
//		common.findElementBy(rule_1_Dependency, "Finding and clicking on rule one which is created recently").click();;
//		common.pause(10);
//		
//		uploadAndVerifyEmptyTemplate(softAssert, downloadedTemplateFilePath, false);
//
//		//verifying jobs while uploading wrong data
//		closeDependencyRuleSideSheet();
//		uploadingJobVerify(softAssert, failedUploadDependencyJobMessage, "Dependency upload process failed to complete for Rule 1 dependency for Material Master dataset.");
//		openDependencyRule(softAssert, "Dependency form");
//		common.pause(15);
//		common.refreshPage();
//		common.pause(15);
//		common.waitForElementToBeClickable(driver, rule_1_Dependency, 15);
//		common.findElementBy(rule_1_Dependency, "Finding and clicking on rule one which is created recently").click();;
//		common.pause(10);
//		
//		common.waitUntilElementToBeVisible(noDatafoundBannerInDependency);
//		WebElement noDataFoundBanner = common.findElementBy(noDatafoundBannerInDependency,
//				"Finding no data found banner for dependency rule");
//		String noDataFoundMessage = noDataFoundBanner.getText();
//
//		softAssert.assertTrue(noDataFoundMessage.equals("Dependency upload process failed to complete for Rule 1 dependency for Material Master dataset"),
//				"asserting upload rule failed message");
		
		
		
		
		
		//uploading correct data
		fillTheDownloadedDependencyTemplate(downloadedTemplateFilePath, ruleId, false);
		common.pause(10);
		openDependencyRule(softAssert, "Dependency form");
		common.pause(10);
		
		common.waitForElementToBeClickable(driver, rule_1_Dependency, 15);
		common.findElementBy(rule_1_Dependency, "Finding and clicking on rule one which is created recently").click();;
		common.pause(10);
		uploadAndVerifyEmptyTemplate(softAssert, downloadedTemplateFilePath, false);
		
		//verifying jobs while uploading wrong data
		closeDependencyRuleSideSheet();
		uploadingJobVerify(softAssert, successDependencyUploadMessage, "Dependency upload process completed for DependencyRuleTest dependency for Material Master dataset.");
		common.pause(15);
		openDependencyRule(softAssert, "Dependency form");
		
		
		common.pause(50);
		common.refreshPage();
		common.pause(10);
		
		
		common.waitForElementToBeClickable(driver, rule_1_Dependency, 10);
		common.findElementBy(rule_1_Dependency, "Finding and clicking on rule one which is created recently").click();;
		common.pause(10);
				
		common.waitUntilElementToBeVisible(noDatafoundBannerInDependency);
		List<WebElement> noDataFoundBanner = driver.findElements(By.xpath("//div[@class='mdo-notice f-row mdo-notice-info']"));
		String noDataFoundMessage = noDataFoundBanner.get(1).getText();
		log(noDataFoundMessage);
		softAssert.assertTrue(noDataFoundMessage.contains("Dependency upload process completed for Rule 1 dependency for Material Master dataset -"),
				"asserting upload rule failed message");
		closeDependencyRuleSideSheet();
		common.pause(10);
		
		File tempFile = new File(downloadedTemplateFilePath);
		tempFile.deleteOnExit();
		common.pause(20);

	}
	
	
	

	public void uploadAndVerifyEmptyTemplate(SoftAssert softAssert, String filePath, boolean isEmptyFile) {
		common.pause(10);

		common.waitUntilElementToBeVisible(eliplseIconOnDependencyRulePage);
		common.findElementBy(eliplseIconOnDependencyRulePage,
				"Finding elipse icon on dependency rule page and clicking on it").click();

		common.waitForElementToBeClickable(driver, uploadDependencyFromFile, 10);
		common.findElementBy(uploadDependencyFromFile, "Finding upload rule from file button and clicking on it")
				.click();

		common.waitForElementToBeClickable(driver, confirmButton, 10);
		common.findElementBy(confirmButton, "Finding and clicking on confirm button").click();

		StringSelection stringSelection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);

		common.pause(15);

		Robot robot;
		try {
			robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyRelease(KeyEvent.VK_V);
			common.pause(10);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		} catch (AWTException e) {
			e.printStackTrace();
		}

		common.pause(25);

		if (isEmptyFile) {
			common.waitUntilElementToBeVisible(noDatafoundBannerInDependency);
			WebElement noDataFoundBanner = common.findElementBy(noDatafoundBannerInDependency,
					"Finding no data found banner for dependency rule");
			String noDataFoundMessage = noDataFoundBanner.getText();

			softAssert.assertTrue(noDataFoundMessage.equals("No Data was found for upload"),
					"asserting no data found message");
		}
	}
	
	
	
	
	
	public void fillTheDownloadedDependencyTemplate(String downloadedTemplateFilePath, String sheetName, boolean isWrongData) {
		
		Path currentPath = Paths.get("");

		String sourceFilePath = currentPath.toAbsolutePath().toString()+"\\Component_Testdata.xlsx";
		String targetFilePath = downloadedTemplateFilePath;

		try (FileInputStream sourceFile = new FileInputStream(sourceFilePath);
				FileInputStream targetFile = new FileInputStream(targetFilePath)) {

			Workbook sourceWorkbook = WorkbookFactory.create(sourceFile);
			Workbook targetWorkbook = WorkbookFactory.create(targetFile);

			// Specify the sheet names
			String sourceSheetName = isWrongData ? "duplicateDependencyRule" : "DependencyRule";
			String targetSheetName = sheetName;

			// Get the sheets by name
			Sheet sourceSheet = sourceWorkbook.getSheet(sourceSheetName);
			Sheet targetSheet = targetWorkbook.getSheet(targetSheetName);

			// Check if the sheets exist
			if (sourceSheet == null || targetSheet == null) {
				System.out.println("One or both of the sheets do not exist.");
				return;
			}

			// Copy data from source to target starting from row 4
			int rowNum = 3;
			Iterator<Row> sourceRowIterator = sourceSheet.iterator();

			while (sourceRowIterator.hasNext()) {
				Row sourceRow = sourceRowIterator.next();
				Row targetRow = targetSheet.createRow(rowNum++);

				Iterator<Cell> cellIterator = sourceRow.cellIterator();
				while (cellIterator.hasNext()) {
					Cell sourceCell = cellIterator.next();
					Cell targetCell = targetRow.createCell(sourceCell.getColumnIndex());

					switch (sourceCell.getCellType()) {
					case STRING:
						targetCell.setCellValue(sourceCell.getStringCellValue());
						break;
					case NUMERIC:
						targetCell.setCellValue(sourceCell.getNumericCellValue());
						break;
					case BOOLEAN:
						targetCell.setCellValue(sourceCell.getBooleanCellValue());
						break;
					case FORMULA:
						targetCell.setCellValue(sourceCell.getCellFormula());
						break;
					default:
						break;
					}
				}
			}

			// Writing changes back to the target file
			try (FileOutputStream outputStream = new FileOutputStream(targetFilePath)) {
				targetWorkbook.write(outputStream);
			}

			System.out.println("Data copied successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	public void uploadingJobVerify(SoftAssert softAssert, WebElement messageElement, String message) {
		
		common.log("Click on Jobs icon");
		common.jsClick(jobsIcon);
//		common.pause(10);
//		common.refreshPage();
//		common.pause(10);

		for (int i = 0; i <= 5; i++) {
			if (common.isElementDisplayed(messageElement)) {
				
				String failedOrSuccessMessage = common.findElement(messageElement).getText();
				log(failedOrSuccessMessage);
				common.pause(5);
				softAssert.assertTrue(failedOrSuccessMessage.contains(message), "verifying success or failed message is comming properly");
				break;
			} else {
				common.refreshPage();
				common.pause(20);
			}
		}
		common.pause(15);
		common.log("Close jobs");
		common.jsClick(closeJobsIcon);
		common.pause(5);
	}
	
	
	
	
	
	
	public void verifyDependencyRuleOnForm(SoftAssert softAssert) {
		
		common.pause(10);
		searchDataset();
		common.pause(10);
		
		common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);
        
        common.waitUntilElementToBeVisible(newRecorddependencyForm);
        common.findElementBy(newRecorddependencyForm, "finding dependency form for creating new record and clickint on it. ").click();
        
        common.pause(20);
        
        common.waitUntilElementToBeVisible(numberOfSheetLabel);
        WebElement numberOfSheetField = common.findElementBy(numberOfSheetLabel, "finding number of sheet field 1");
        
        softAssert.assertNotNull(numberOfSheetField, "finding number of sheet field and asserting it should not be null");
        
        common.waitUntilElementToBeVisible(openAllPlantMatMenu);
        common.findElementBy(openAllPlantMatMenu, "open mat menu  for all plant 1").click();
        
        common.pause(15);
        
        List<WebElement> allPlant = driver.findElements(By.xpath("//lib-filter-dropdown/div/div[2]/div/div/div/div"));
        
        log("All plant is coming and there size is --> "+ allPlant.size());
        softAssert.assertTrue(allPlant.size() > 1, "asserting without adding dependency rule all plant is comming");
        
//        common.waitUntilElementToBeVisible(overlayOnHomePage);
//        common.findElementBy(overlayOnHomePage, "finding secreen overlay and clicking on it to close mat menu for plant").click();

        common.waitUntilElementToBeVisible(plantSearchInput);
        common.findElementBy(plantSearchInput, "searching input field for plant data").sendKeys("");
        Actions act = new Actions(driver);
        act.keyDown(Keys.ESCAPE).build().perform();
        
        common.pause(15);
        
        common.findElementBy(industrySec, "finding industry sector input tag and sending key as M").sendKeys("Mechanical engineering");
        common.pause(10);
        Actions action = new Actions(driver);
        
        action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(15);
        
        numberOfSheetField = common.findElementBy(numberOfSheetMainDiv, "finding number of sheet field 2");
        String numberOfSheetFieldHeiddenAtr = numberOfSheetField.getAttribute("class");
        log("number of sheet all atribute comming --> "+numberOfSheetField.getAttribute("class"));
        softAssert.assertTrue(numberOfSheetFieldHeiddenAtr.contains("hidden-field"), "asserting number of sheet should be null after industry sectior selection");
        
        common.waitUntilElementToBeVisible(openAllPlantMatMenu);
        common.findElementBy(openAllPlantMatMenu, "open mat menu  for all plant 2").click();
        common.pause(10);
        
        allPlant = driver.findElements(By.xpath("//lib-filter-dropdown/div/div[2]/div/div/div/div"));
        log("All plant is coming and there size is --> "+ allPlant.size());
        softAssert.assertTrue(allPlant.size() == 1, "asserting without adding dependency rule all plant is comming 2");
        
        //finding and adding on 0001 plnat
        allPlant.get(0).findElement(By.xpath("//lib-filter-dropdown/div/div[2]/div/div/div/div/div//button")).click();
        
        common.pause(10);
        
        common.waitUntilElementToBeVisible(purchasingOrg);
        
        
        common.waitUntilElementToBeVisible(purchasingOrgDropdownIcon);
        common.findElementBy(purchasingOrgDropdownIcon, "Finding dropwdown icon for purchaging org and clicking on it").click();
        common.pause(10);
        
        List<WebElement> allPurchasingOrgOption = driver.findElements(By.xpath("//mat-option"));
        softAssert.assertTrue( allPurchasingOrgOption.size() == 1, "Asserting purchasing org is comin according to dependency rule or not");
        
        common.pause(10);
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "finding close form side sheet button and clicking on it.").click();
	
	}

	
	
	public void deleteDependencyRule(SoftAssert softAssert) {
		
		searchDataset();
		common.pause(10);
		
		openDependencyRule(softAssert, "Dependency form");
		common.pause(10);
		
		common.waitForElementToBeClickable(driver, rule_1_Dependency, 15);
		common.findElementBy(rule_1_Dependency, "Finding and clicking on rule one which is created recently").click();;
		common.pause(10);
		
		common.pause(17);
		common.waitForElementToBeClickable(driver, ellipsisIconForNewRule,10);
		common.findElement(ellipsisIconForNewRule).click();
		
		common.waitForElementToBeClickable(driver, removeDependencyRule, 10);
		common.findElement(removeDependencyRule).click();
		
		common.pause(10);
		closeDependencyRuleSideSheet();
	}
}
