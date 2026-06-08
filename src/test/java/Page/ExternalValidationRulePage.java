package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.AutoClaimEntity;
import Utils.Entity.CrossDataSetMaterialToHers;
import Utils.Entity.Workflow1Entity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
//import jdk.internal.misc.ScopedMemoryAccess;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import Utils.Entity.CreationOfParentWithChild;
import org.openqa.selenium.interactions.Actions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import static org.testng.Assert.*;

public class ExternalValidationRulePage extends Locators {
	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	SoftAssert soft = new SoftAssert();
	Workflow1Entity workflow1Entity;
	AutoClaimEntity autoClaimEntity;
	LoginPage loginPage;
	CrossDataSetMaterialToHers crossDataSetMaterialToHers;
	SoftAssert softAssert = new SoftAssert();
	CreationOfParentWithChild creationOfParentWithChild;
	String connectionNameValue;
	String connectionNameValueforEdit;
	String interfaceName1;
	String interfaceNameForEdit;
	String ruleName;
	String extValPackage;

	public ExternalValidationRulePage(WebDriver driver) throws Exception {
		super(driver);
		common = new Common(driver);
		loginPage = new LoginPage(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		workflow1Entity = new Workflow1Entity();
		autoClaimEntity = new AutoClaimEntity();
		crossDataSetMaterialToHers = new CrossDataSetMaterialToHers();
		workflow1Entity.setAutomationNumberValue(common.generateRandomNumber(8));
		creationOfParentWithChild = new CreationOfParentWithChild();
		connectionNameValue = "Rest_open_auth" + common.generateRandomNumber(3);
		connectionNameValueforEdit = "Rest_open_auth" + common.generateRandomNumber(3);
		interfaceName1 = "Restvalinterface" + common.generateRandomNumber(3);
		interfaceNameForEdit = "RestInterface" + common.generateRandomNumber(3);
		ruleName = "Externalvalidationruleweb" + common.generateRandomNumber(3);
		extValPackage = "ExVal_Automate_Pckg"+ common.generateRandomNumber(3);
	}

	public void goToMaterialMasterSection() throws Exception {

		common.waitUntilElementToBeVisible(dataTab);
		common.log("Click on Data Tab");
		common.jsClick(dataTab);
		common.refreshPage();
		common.jsClick(dataTab);
		common.pause(5);

		common.log("Click on Material Master from left side menus");
		common.waitUntilElementToBeVisible(search);
		common.endTime("Data tab");
		common.type(search, "Material Master");
		common.pause(5);
		common.jsClick(materialMaster);
	}

	public void createNewDQMatrix() {

		common.waitUntilElementToBeVisible(formsAndRulesButton);
		common.log("Click on Forms and Rules");
		common.findElement(formsAndRulesButton).click();

		common.waitUntilElementToBeVisible(dataQualityScoresOption);
		common.log("Click on Data Quality Score option");
		common.findElement(dataQualityScoresOption).click();

		common.waitUntilElementToBeVisible(newScoreButton);
		common.log("Click on new score");
		common.findElement(newScoreButton).click();

		// NEED TO REQUIRE SEQUENCE
		int runCount = common.getTestRunCounter();
		common.waitUntilElementToBeVisible(nameInputField);
		common.log("Add a name: Matrix Automate Ext. vals");
		common.type(nameInputField, "Matrix Automate Ext. vals");

		common.log("Click on Business Rule field");
		common.log("Add value: Volume unit is Liter");
		common.type(businessRuleInputField, "Volume unit is Liter");
		common.pause(10);
		common.findElement(businessRuleInputField).sendKeys(Keys.DOWN);
		common.pause(5);
		common.findElement(businessRuleInputField).sendKeys(Keys.ENTER);
		common.pause(5);

		common.log("Add value: External Validation Rule");
		common.type(businessRuleInputField, "External Validation Rule");
		common.pause(5);
		common.findElement(businessRuleInputField).sendKeys(Keys.DOWN);
		common.pause(5);
		common.findElement(businessRuleInputField).sendKeys(Keys.ENTER);
		common.pause(5);

		common.log("Click on Balance icon");
		common.jsClick(balanceIcon);
		common.pause(5);
		common.log("Click on confirm in Balance popup");
		common.waitUntilElementToBeVisible(confirmBalance);
		common.jsClick(confirmBalance);
		common.pause(30);

		int externalValidationInput = Integer.parseInt(externalValidationInputField.getAttribute("value"));
		common.log("<b>Verifying default value after Balanced: " + externalValidationInput + "</b>");
		int volumeUnitValidationInput = Integer.parseInt(volumeUnitInputField1.getAttribute("value"));
		common.log("<b>Verifying default value after Balanced: " + externalValidationInput + "</b>");

		common.assertTwoValuesAreEqualInt(volumeUnitValidationInput, externalValidationInput);
		common.log(String.valueOf(volumeUnitValidationInput));
		common.log(String.valueOf(externalValidationInput));

		common.log("Click on save");
		common.jsClick(saveScoreButton);
		common.pause(10);

		common.log("Search the new added score: Matrix Automate Ext. vals");
		common.waitUntilElementToBeVisible(searchDataQualityField);
		common.type(searchDataQualityField, "Matrix Automate Ext. vals");
		common.pause(20);

		WebElement eleRecord = driver.findElement(By.xpath("//p[normalize-space()='Matrix Automate Ext. vals']"));
		common.log("Record name appear in list: " + eleRecord.getText());
		assertFalse(eleRecord.getText().isEmpty());
		common.pause(10);

		common.waitUntilElementToBeVisible(ellipsisEditDQMatrix);
		common.findElementBy(ellipsisEditDQMatrix, "Click on the edit button").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(deleteSavedFilters);
		common.findElementBy(deleteSavedFilters, "Click on the delete button").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(confirmBtn);
		common.findElementBy(confirmBtn, "Click on the confirm button").click();
		common.pause(30);

		common.findElement(closeFlowSidesheet).click();
		common.log("Closed SideSheet");

	}

	public String createRecord(boolean isSuccess) {

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn);
		common.pause(10);

		common.waitUntilElementToBeVisible(flowSearchInputField);
		common.pause(10);
		common.findElementBy(flowSearchInputField, "Flow With Rejection").sendKeys("Flow With Rejection");
		common.pause(5);
		common.waitUntilElementToBeVisible(flowWithRejectionTest);
		common.jsClick(flowWithRejectionTest);

		common.pause(50);

		// Material type
		common.jsClick(materialType);
		if (isSuccess) {
			common.findElement(materialType).sendKeys("ERSA");
		} else {
			common.findElement(materialType).sendKeys("CBAU");
		}
		common.pause(20);
		common.findElement(materialType).sendKeys(Keys.DOWN);
		common.findElement(materialType).sendKeys(Keys.ENTER);
		String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		// Volume Unit
		common.jsClick(volumeUnitField);
		if (isSuccess) {
			common.findElement(volumeUnitField).sendKeys("L");
			common.waitUntilElementToBeVisible(scrollLstContainer);
			driver.findElement(By.xpath("//mat-option//span[normalize-space()='L -- Liter']"));
		} else {
			common.findElement(volumeUnitField).sendKeys("01");
			common.waitUntilElementToBeVisible(scrollLstContainer);
			driver.findElement(By.xpath("//mat-option//span[normalize-space()='01 -- testtest']"));
		}
		common.pause(20);
		common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
		common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
		String getValueOfVolumeUnit = common.findElement(volumeUnitField).getAttribute("value");
		creationOfParentWithChild.setVolumeUnit(getValueOfVolumeUnit);
		common.log("Value under Material Type is " + creationOfParentWithChild.getVolumeUnit());

		// Automation Number
		common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
		String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
		creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
		common.log("Value under Automation Number: " + getValueOfAutomationNumber);

		common.pause(40);
		common.waitUntilElementToBeVisible(submitButton);
		common.log("Click on Submit Button");
		common.jsClick(submitButton);
		common.pause(40);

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

		common.waitUntilElementToBeVisible(searchButton);
		if (isSuccess) {
			common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
		} else {
			common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
		}
		if (isSuccess) {
			common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		} else {
			common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		}
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.pause(50);
		common.waitUntilElementToBeVisible(getRecordNumber);

		String getUserRecord = getRecordNumber.getText();
		creationOfParentWithChild.setGetRecordNumber(getUserRecord);
		common.log("<b>User record id is: " + getUserRecord + "</b>");

		return getUserRecord;

	}

	public void checkDqStatusSuccessOrErrorWithDashBoardAndCount(boolean isSuccess, String recordNumber,
			boolean isCount, boolean isDashboard, SoftAssert softAssert) throws Exception {

		if (!isDashboard) {
			common.startTime();
			goToMaterialMasterSection();
		}

		common.refreshPage();

		common.pause(30);

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter Automation number in search Box: " + recordNumber);
		common.type(searchButton, recordNumber);
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.pause(50);

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElement(actionIconForFirstValue).click();
		common.log("Click on ellipsis icon");

		common.waitUntilElementToBeVisible(dataQualityLogOption);
		common.findElementBy(dataQualityLogOption, "Select Data quality log option").click();

		common.pause(10);
		common.waitUntilElementToBeVisible(closeIconForDataQualityLog);

		common.log("Select Matrix Automate Ext. val option from Run via filter");
		common.waitUntilElementToBeVisible(runViaFilter);
		common.jsClick(runViaFilter);
		common.waitUntilElementToBeVisible(runViaFilterDqSearch);
		common.type(runViaFilterDqSearch, "Matrix Automate Ext. val");
		common.waitUntilElementToBeVisible(materialAutomateExtAutomationOption);
		common.jsClick(materialAutomateExtAutomationOption);
		common.log("Click on apply in filter");
		common.jsClick(applyFilterButton);
		common.pause(20);

		List<WebElement> webElementsStatus = driver
				.findElements(By.xpath("//div[@class='f-col data-listing']//tr//td[4]"));

		for (WebElement e : webElementsStatus) {
			common.log(e.getText());
			if (isSuccess) {
				assertEquals(e.getText(), "SUCCESS", "Both are success");
			} else {
				assertEquals(e.getText(), "ERROR", "Both are success");
			}
		}

		if (!isDashboard && !isSuccess) {
			String[] errorMessages = { "External Validation Rule has failed", "Volume Unit Should be Litre" };
			String[] errorColumns = { "Material Type", "Volume unit" };

			common.log("Error Messages and columns for " + recordNumber);
			for (int i = 0; i < errorMessages.length; i++) {
				common.log("Error Message: " + errorMessagesWebElements.get(i).getText());
				common.log("Error Column: " + errorColumnsWebElements.get(i).getText());
				softAssert.assertEquals(errorMessages[i].toLowerCase(),
						errorMessagesWebElements.get(i).getText().toLowerCase(),
						"Error message should be " + errorMessages[i]);
				softAssert.assertEquals(errorColumns[i].toLowerCase(),
						errorColumnsWebElements.get(i).getText().toLowerCase(),
						"Error column should be " + errorColumns[i]);
			}
		}

		String[] businessRuleName = { "External Validation Rule", "Volume unit is Liter" };
		List<WebElement> businessRuleNameUis = driver
				.findElements(By.xpath("//div[@class='f-col data-listing']//tr//td[2]"));

		for (int i = 0; i < businessRuleNameUis.size(); i++) {
			common.log(businessRuleName[i]);
			common.log(businessRuleNameUis.get(i).getText());
			assertEquals(businessRuleName[i].toLowerCase(), businessRuleNameUis.get(i).getText().toLowerCase(),
					"Rule name at " + i + " is equal");
		}

		common.pause(10);

		common.findElement(closeFlowSidesheet).click();
		common.log("Closing sideSheet");

		common.pause(20);

		if (isDashboard) {

			gotToDashboard();

			String dashBoardName = "External Validation Automate";

			selectdashBoard(dashBoardName);

			common.waitUntilElementToBeVisible(externalValidationDashboard);

			String widgetName = "CDE Table";

			String widgetPath = String.format("//h5[normalize-space()='%s']", widgetName);

			common.dynamicScrollToElementWithPath(widgetPath);

			common.pause(5);

			common.waitUntilElementToBeVisible(dashBoardObjeNumberSearch);
			common.waitForElementToBeClickable(dashBoardObjeNumberSearch,10).click();
			common.waitForElementToBeClickable(inputObjectNumber,10).sendKeys(recordNumber);
			common.findElement(inputObjectNumber).sendKeys(Keys.ENTER);
			common.waitForElementToBeClickable(applyOBJNumber,10).click();


			common.waitUntilElementToBeVisible(dashBoardTableBody);

			List<WebElement> tableRowData = driver
					.findElements(By.xpath("(//mat-card-content//..//table//tbody)[1]//tr"));

			Map<String, Map<String, String>> tableData = new HashMap<>();
			String[] businessRuleNameDashBoards = { "Volume unit is Liter", "External Validation Rule" };

			for (int tableRowCount = 0; tableRowCount < tableRowData.size(); tableRowCount++) {
				String xpathExpression = String.format("//mat-card-content//..//table//tbody//tr[%d]/td[5]",
						tableRowCount + 1);
				String cdTableBrName = driver.findElement(By.xpath(xpathExpression)).getText();
				String statusExpression = String.format("//mat-card-content//..//table//tbody//tr[%d]/td[6]",
						tableRowCount + 1);
				String cdTableBrStatus = driver.findElement(By.xpath(statusExpression)).getText();
				String errorFieldExpression = String.format("//mat-card-content//..//table//tbody//tr[%d]/td[7]",
						tableRowCount + 1);
				String cdTableErrorFields = driver.findElement(By.xpath(errorFieldExpression)).getText();

				Map<String, String> rowData = new HashMap<>();
				rowData.put("status", cdTableBrStatus);
				rowData.put("errorFields", cdTableErrorFields);
				rowData.put("brName", cdTableBrName);
				tableData.put(cdTableBrName, rowData);
			}

			for (Map.Entry<String, Map<String, String>> entry : tableData.entrySet()) {
				String brName = entry.getKey();
				Map<String, String> rowData = entry.getValue();

				// Print or log the values as needed
				System.out.println("BR Name: " + brName);
				System.out.println("Status: " + rowData.get("status"));
				System.out.println("Error Fields: " + rowData.get("errorFields"));
				System.out.println("---");
			}

			if (isCount) {
				widgetPath = "//h5[normalize-space()='Business Rule Name']";
				common.dynamicScrollToElementWithPath(widgetPath);

				List<WebElement> brNameTableRowData = driver.findElements(By.xpath(
						"//h5[normalize-space()='Business Rule Name']//..//..//..//mat-card-content//..//table//tbody//tr"));

				for (int i = 0; i < brNameTableRowData.size(); i++) {
					String countXpathExpression = String.format(
							"//h5[normalize-space()='Business Rule Name']//..//..//..//mat-card-content//..//table//tbody//tr[%d]//td[2]",
							i + 1);
					String count = driver.findElement(By.xpath(countXpathExpression)).getText();
					common.log("Count for BR Rule Name at " + i + " is " + Integer.parseInt(count));
					assertEquals(1, Integer.parseInt(count), "Both count match");
				}

				widgetPath = String.format("//h5[normalize-space()='BR name and BR Status']");
				common.dynamicScrollToElementWithPath(widgetPath);

				List<WebElement> brStatusTableRows = driver.findElements(By.xpath(
						"//h5[normalize-space()='BR name and BR Status']//..//..//..//mat-card-content//..//table//tbody//tr"));
				Map<String, String> brStatusData = new HashMap<>();
				Map<String, Integer> brCountData = new HashMap<>();

				for (int i = 0; i < brStatusTableRows.size(); i++) {
					String brNameXPath = String.format(
							"//h5[normalize-space()='BR name and BR Status']//..//..//..//mat-card-content//..//table//tbody//tr[%d]//td[2]",
							i + 1);
					String brName = driver.findElement(By.xpath(brNameXPath)).getText();
					String brStatusXPath = String.format(
							"//h5[normalize-space()='BR name and BR Status']//..//..//..//mat-card-content//..//table//tbody//tr[%d]//td[1]",
							i + 1);
					String brStatus = driver.findElement(By.xpath(brStatusXPath)).getText();
					String countXPath = String.format(
							"//h5[normalize-space()='BR name and BR Status']//..//..//..//mat-card-content//..//table//tbody//tr[%d]//td[3]",
							i + 1);
					String count = driver.findElement(By.xpath(countXPath)).getText();
					brCountData.put(brName, Integer.parseInt(count));
					brStatusData.put(brName, brStatus);
				}

				// Check that the status of tableData matches the status of the BR name and BR
				// status table for that particular business rule
				for (Map.Entry<String, Map<String, String>> entry : tableData.entrySet()) {
					String brName = entry.getKey();
					String expectedStatus = entry.getValue().get("status");

					if (brStatusData.containsKey(brName)) {
						String actualStatus = brStatusData.get(brName);
						common.log("----- " + " STATUS " + " for BR Name : " + brName + " for record Number : "
								+ recordNumber + " -------");
						common.log(expectedStatus);
						common.log(actualStatus);
						assertEquals(actualStatus, expectedStatus, "Status for " + brName + " matches");
					} else {
						fail("Business rule " + brName + " not found in BR name and BR status table");
					}
				}

				for (Map.Entry<String, Integer> entry : brCountData.entrySet()) {
					common.log("Count for business rule " + entry.getKey() + " is " + entry.getValue());
					assertEquals(entry.getValue(), 1, "Count for business rule " + entry.getKey() + " should be 1");
				}

			} else {
				for (int i = 0; i < businessRuleNameDashBoards.length; i++) {
					String expectedRuleName = businessRuleNameDashBoards[i];
					Map<String, String> rowData = tableData.get(expectedRuleName);

					if (rowData != null) {
						String actualStatus = rowData.get("status");
						String actualErrorFields = rowData.get("errorFields");
						String actualRuleName = rowData.get("brName");

						assertEquals(actualRuleName.toLowerCase(), expectedRuleName.toLowerCase(),
								"Rule name at " + i + " is equal");
						if (isSuccess) {
							assertEquals(actualStatus, "SUCCESS", "Both are success");
							assertTrue(actualErrorFields.trim().isEmpty(), "The input field should be empty.");
						} else {
							assertEquals(actualStatus, "ERROR", "Both are error");
							assertFalse(actualErrorFields.trim().isEmpty(), "The input field should not be empty.");
						}
						common.log("The expected status against the rule name : " + expectedRuleName + " is "
								+ actualStatus);
						common.log("The fields against the rule name : " + expectedRuleName + " is "
								+ actualErrorFields.trim().isEmpty());
					} else {
						fail("No data found for the business rule: " + expectedRuleName);
					}
				}
			}
		}

	}

	private void gotToDashboard() {

		common.log("Click on Dashboards tab");
		common.waitUntilElementToBeVisible(dashboardTab);
		common.jsClick(dashboardTab);
		common.pause(10);
		common.jsClick(dashboardTab);

		common.pause(20);

		common.waitForElementToBeVisible(dashboardDataTab, 30);

	}

	private void selectdashBoard(String dashboardName) {

		common.log(dashboardName + " dashboard");
		common.waitUntilElementToBeVisible(searchBoxForDashboard);
		common.type(searchBoxForDashboard, dashboardName);
		common.pause(10);
		common.waitUntilElementToBeVisible(externalValidationOption);
		common.jsClick(externalValidationOption);
		common.pause(30);

	}

	public String fill_Data_Initiator(String materialTypeValue, String flowName) {

		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.pause(5);
		common.jsClick(dataTab);

		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(5);

		common.type(search, "Material Master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.pause(10);

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on add new record button");
		common.jsClick(newRecordBtn);

		common.pause(5);
		common.waitUntilElementToBeVisible(flowList);

		if ("validation".equalsIgnoreCase(flowName)) {
			common.waitUntilElementToBeVisible(externalValidationFlowWeb);
			common.log("Click on External Validation Flow option");
			common.jsClick(externalValidationFlowWeb);

		}else {
			common.waitUntilElementToBeVisible(NewIntegrationWIHFlowWeb);
			common.log("Click on NewIntegrationWIH Flow option");
			common.jsClick(NewIntegrationWIHFlowWeb);
		}

		common.waitForElementToBeClickable(materialType, 20);
		common.findElement(materialType).sendKeys(materialTypeValue);
		common.pause(20);
		common.findElement(materialType).sendKeys(Keys.DOWN);
		common.findElement(materialType).sendKeys(Keys.ENTER);
		String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		if ("integration".equalsIgnoreCase(flowName)) {
			// default grid
			common.waitForElementToBeClickable(defaultGridAddRec, 40);
			common.findElement(defaultGridAddRec).click();
			common.waitForElementToBeClickable(saveButtonFilterPopup, 40);
			common.findElement(saveButtonFilterPopup).click();
		}

		// Material Group
		common.waitUntilElementToBeClickable(materialGroup);
		common.findElement(materialGroup).click();
		common.findElementBy(materialGroup, "Material Group").sendKeys("Mechanics");
		common.pause(8);
		common.findElement(materialGroup).sendKeys(Keys.DOWN);
		common.findElement(materialGroup).sendKeys(Keys.ENTER);
		String getValueOfMaterialGroup = common.findElement(materialGroup).getAttribute("value");
		creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
		common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

		// Industry sector
		common.findElement(industrySector).sendKeys("Mechanical engineering");
		common.pause(8);
		common.findElement(industrySector).sendKeys(Keys.DOWN);
		common.findElement(industrySector).sendKeys(Keys.ENTER);
		String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
		creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
		common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

		// Automation Number
		common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
		String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
		creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
		common.log("Value under Automation Number: " + getValueOfAutomationNumber);

		// Add Plant
		common.waitUntilElementToBeVisible(plantDataTreeIcon);
		common.findElementBy(plantDataTreeIcon, "Click on Select plant option").click();
		common.waitUntilElementToBeVisible(plant0001Plus);
		common.findElement(plant0001Plus).click();
		common.pause(10);

		common.pause(40);
		common.waitUntilElementToBeVisible(submitButton);
		common.log("Click on Submit Button");
		common.jsClick(submitButton);
		common.pause(40);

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

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.pause(50);
		common.waitUntilElementToBeVisible(getRecordNumber);

		String getUserRecord = getRecordNumber.getText();
		creationOfParentWithChild.setGetRecordNumber(getUserRecord);
		common.log("<b>User record id is: " + getUserRecord + "</b>");

		return getUserRecord;
	}

	public void verify_external_Validation_Approver(String recordNumber, SoftAssert softAssert) {

		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();

		common.pause(10);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
		common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);

		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.findElementBy(viewPLog, "View Process Log Option").click();
		softAssert.assertTrue(driver.findElement(By.xpath("//p[normalize-space()='Approver']")).isDisplayed());
		common.log(
				"Approver exits -" + driver.findElement(By.xpath("//p[normalize-space()='Approver']")).isDisplayed());
		common.pause(25);
		common.findElementBy(closeIconForProcessLog, "Close process logs").click();
		common.pause(25);

		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.findElementBy(approveBtn, "Approve option available").click();
		common.waitUntilElementToBeVisible(headerData);
		common.findElementBy(headerData, "Verify Header data appear");
		common.pause(15);

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 4);

		// Base unit of measure
		common.findElement(baseUnitOfMeasureInputField).sendKeys("EA");
		common.pause(20);
		common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
		common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
		String getValueOfbaseUnitOfMeasureInputField = common.findElement(baseUnitOfMeasureInputField)
				.getAttribute("value");
		creationOfParentWithChild.setbaseUnitOfMeasureInputField(getValueOfbaseUnitOfMeasureInputField);
		common.log("Value under Base Unit of Measure is " + creationOfParentWithChild.getbaseUnitOfMeasureInputField());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 3);

		// Mrp Type
		common.findElement(mrpTypeInputField).sendKeys("ND");
		common.pause(20);
		common.findElement(mrpTypeInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpTypeInputField).sendKeys(Keys.ENTER);
		String mrpTypeFieldValue = common.findElement(mrpTypeInputField).getAttribute("value");
		creationOfParentWithChild.setMrpType(mrpTypeFieldValue);
		common.log("MRP TYpe Field Value is " + creationOfParentWithChild.getMrpType());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 2);

		// volume unit
		common.waitUntilElementToBeVisible(volumeUnitField);
		common.pause(20);
		common.findElement(volumeUnitField).sendKeys("Liter");
		common.pause(8);
		common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
		common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
		String getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
		creationOfParentWithChild.setVolumeUnit(getValueOfVolumUnit);
		common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());
		common.pause(5);

		// Material type
		common.jsClick(materialType);
		common.findElement(materialType).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(materialType).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(materialType).sendKeys(Keys.DELETE);
		common.pause(10);
		common.findElement(materialType).sendKeys("ERSA");
		common.pause(20);
		common.findElement(materialType).sendKeys(Keys.DOWN);
		common.findElement(materialType).sendKeys(Keys.ENTER);
		String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.pause(5);
		common.jsClick(dataTab);

		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(5);

		common.type(search, "Material Master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.pause(10);

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter record number in search Box: " + recordNumber);
		common.type(searchButton, recordNumber);
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.pause(50);
		common.waitUntilElementToBeVisible(getRecordNumber);

		common.log("Verify filtered status available");
		common.waitUntilElementToBeVisible(systemStatusFirstRow);
		softAssert.assertTrue(common.findElement(systemStatusFirstRow).isDisplayed(), "status should be system");

	}

	public void verify_Messages(SoftAssert softAssert, int countOfMsg) {
		List<WebElement> errorMessages = driver.findElements(By.xpath("//lib-text-line[@textcolor='error']"));
		common.log("Error messages size -" + errorMessages.size());
		softAssert.assertTrue(errorMessages.size() == countOfMsg);

		for (int i = 0; i < countOfMsg; i++) {
			common.log("Error messages " + i + " - " + errorMessages.get(i).getText());
		}

	}

	public void verify_external_Validation_Reviewer(String recordNumber, SoftAssert softAssert, String process) {

		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();

		common.pause(10);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
		common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);

		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.findElementBy(viewPLog, "View Process Log Option").click();
		softAssert.assertTrue(driver.findElement(By.xpath("//p[normalize-space()='Reviewer']")).isDisplayed());
		common.log(
				"Reviewer exits -" + driver.findElement(By.xpath("//p[normalize-space()='Reviewer']")).isDisplayed());
		common.pause(25);
		common.findElementBy(closeIconForProcessLog, "Close process logs").click();
		common.pause(25);

		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.findElementBy(approveBtn, "Approve option available").click();
		common.waitUntilElementToBeVisible(headerData);
		common.findElementBy(headerData, "Verify Header data appear");
		common.pause(15);

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 3);

		// Base unit of measure
		common.findElement(baseUnitOfMeasureInputField).sendKeys("EA");
		common.pause(20);
		common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
		common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
		String getValueOfbaseUnitOfMeasureInputField = common.findElement(baseUnitOfMeasureInputField)
				.getAttribute("value");
		creationOfParentWithChild.setbaseUnitOfMeasureInputField(getValueOfbaseUnitOfMeasureInputField);
		common.log("Value under Base Unit of Measure is " + creationOfParentWithChild.getbaseUnitOfMeasureInputField());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 2);

		// Mrp Type
		common.findElement(mrpTypeInputField).sendKeys("ND");
		common.pause(20);
		common.findElement(mrpTypeInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpTypeInputField).sendKeys(Keys.ENTER);
		String mrpTypeFieldValue = common.findElement(mrpTypeInputField).getAttribute("value");
		creationOfParentWithChild.setMrpType(mrpTypeFieldValue);
		common.log("MRP TYpe Field Value is " + creationOfParentWithChild.getMrpType());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 1);

		// volume unit
		common.waitUntilElementToBeVisible(volumeUnitField);
		common.pause(20);
		common.findElement(volumeUnitField).sendKeys("Liter");
		common.pause(10);
		common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
		common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
		String getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
		if (getValueOfVolumUnit.isEmpty()) {
			common.findElement(volumeUnitField).sendKeys("Liter");
			common.pause(10);
			common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
			common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
			getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
		}
		creationOfParentWithChild.setVolumeUnit(getValueOfVolumUnit);
		common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());
		common.pause(5);

		// Material type
		common.jsClick(materialType);
		common.findElement(materialType).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(materialType).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(materialType).sendKeys(Keys.DELETE);
		common.pause(10);
		common.findElement(materialType).sendKeys("CBAU");
		common.pause(20);
		common.findElement(materialType).sendKeys(Keys.DOWN);
		common.findElement(materialType).sendKeys(Keys.ENTER);
		String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		verify_Messages(softAssert, 1);

		// Material type
		common.jsClick(materialType);
		common.findElement(materialType).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(materialType).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(materialType).sendKeys(Keys.DELETE);
		common.pause(10);
		common.findElement(materialType).sendKeys("ERSA");
		common.pause(20);
		common.findElement(materialType).sendKeys(Keys.DOWN);
		common.findElement(materialType).sendKeys(Keys.ENTER);
		String getValueOfMaterialTypeNew = common.findElement(materialType).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialTypeNew);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);

		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.pause(5);
		common.jsClick(dataTab);

		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(5);

		common.type(search, "Material Master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.pause(10);

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter record number in search Box: " + recordNumber);
		common.type(searchButton, recordNumber);
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.pause(50);
		common.waitUntilElementToBeVisible(getRecordNumber);

		if("validation".equalsIgnoreCase(process)) {
			common.log("Verify filtered status available");
			common.waitUntilElementToBeVisible(systemStatusFirstRow);
			softAssert.assertTrue(common.findElement(systemStatusFirstRow).isDisplayed(), "status should be system");
		}

	}

	public String externalValidationRuleCreation(SoftAssert softAssert) {

		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.pause(5);
		common.jsClick(dataTab);

		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(5);

		common.type(search, "Material Master");
		common.waitUntilElementToBeClickable(materialMaster).click();
		common.pause(10);
		common.jsClick(formsAndRulesButton);

		common.pause(20);
		common.jsClick(businessRulesList);
		common.log("businnes rules");
		common.pause(40);

		common.log("Create new business rules");
		common.jsClick(newBusinessRule);

		// Select Rule Type

		common.waitForElementToBeVisible(ruleType, 15).sendKeys("external validation");

		common.pause(5);
		common.findElement(ruleType).sendKeys(Keys.DOWN);
		common.findElement(ruleType).sendKeys(Keys.ENTER);

		// Select category
		common.pause(5);
		common.findElementBy(completeness, "Select Category Type").sendKeys("completeness");
		common.pause(5);
		common.findElement(completeness).sendKeys(Keys.DOWN);
		common.findElement(completeness).sendKeys(Keys.ENTER);

		// Provide Rule name
		common.pause(5);
		String ruleName = "Externalvalidationruleweb" + common.generateRandomNumber(3);
		common.log("The random name for rule is : " + ruleName);
		common.findElementBy(typeRuleNameToAdd, "Provide Rule Name").sendKeys(ruleName);

		// Select Interface name
		common.pause(5);
		common.findElementBy(interfaceForRule, "Select Interface").sendKeys("External validation For automation");
		common.pause(5);
		common.findElement(interfaceForRule).sendKeys(Keys.DOWN);
		common.findElement(interfaceForRule).sendKeys(Keys.ENTER);

		// Select error fields
		common.pause(5);
		common.findElementBy(errorFields, "select Error Fields").sendKeys("Material Type");
		common.pause(10);
		common.findElement(errorFieldFirst).click();

		common.pause(5);
		common.findElementBy(errorFields, "select Error Fields").sendKeys("Industry Sector");
		common.pause(10);
		common.findElement(errorFieldSecond).click();
		
		
		
		// Save rule
		common.pause(5);
		common.findElementBy(businessRuleSaveBtn, "Save external validation rule").click();
		common.pause(20);
		
		return ruleName;

	}

	public void assignValidationRuleToFlow( String ruleName,String flowName) {

		// Assign Rule to Flow

		common.waitForElementToBeClickable(closeFormsAndRulesSheet, 10).click();
		common.log("Close Forms And Rule Side Sheet");

		navigateToFlow(flowName);

		common.waitForElementToBeClickable(selectInitiatorStep, 5);
		common.jsClick(selectInitiatorStep);
		common.log("Select Initiator Step");

		common.waitForElementToBeClickable(flowPlusIcon, 5);
		common.jsClick(flowPlusIcon);
		common.log("Click on Plus Icon");

		common.waitForElementToBeClickable(selectBusinessRulesformPlusIcon, 5);
		common.jsClick(selectBusinessRulesformPlusIcon);
		common.log("click on Business Rule");

		common.waitForElementToBeClickable(searchBusinessRulesformLibrary, 5);
		common.jsClick(searchBusinessRulesformLibrary);
		common.log("Click the Search Bar");

		common.log("the rule name retured from above function is :" + ruleName);
		common.waitForElementToBeClickable(searchBusinessRulesformLibrary, 10).sendKeys(ruleName);
		common.log("Search External validation Rule");


		common.waitForElementToBeClickable("//*[contains(text(),'"+ruleName+"')]//ancestor::tr//button[@style]", 10).click();

		common.log("Click select to add rule");
		common.waitForElementToBeClickable(saveRule, 10).click();
		common.log("Save the Rule");
		common.pause(15);
		common.waitForElementToBeVisible(validateRuleWIH, 10);
		common.jsClick(validateRuleWIH);
		common.log("Click on Validate Rule WIH Step");

		common.waitForElementToBeClickable(flowPlusIcon, 5);
		common.jsClick(flowPlusIcon);
		common.log("Click on Plus Icon");

		common.waitForElementToBeClickable(businessRule2, 5);
		common.jsClick(businessRule2);
		common.log("click on the Business rule");

		common.waitForElementToBeClickable(searchBusinessRulesformLibrary, 5).sendKeys(ruleName);
		common.log("Click the Search Bar");

		//common.waitForElementToBeClickable(searchBusinessRulesformLibrary, 10).sendKeys(ruleName);

		common.log("Search External validation Rule");

		common.waitForElementToBeClickable("//*[contains(text(),'"+ruleName+"')]//ancestor::tr//button[@style]", 10).click();

		common.log("Add Rule Name");

		common.waitForElementToBeClickable(saveRule, 10).click();
		common.log("Save the Rule");
		common.pause(15);

	}

	public void assignInterfacetoFlow() {

		// add interface Enrichemnt interface to Flow in REST Adapt.

		common.waitForElementToBeClickable(restAdaptorStep, 10).click();
		//common.jsClick(restAdaptorStep);
		common.log("Click on REST Adapter step.");

		common.waitForElementToBeClickable(flowPlusIcon, 5);
		common.jsClick(flowPlusIcon);
		common.log("Click on Plus icon to add interface");

		common.waitForElementToBeClickable(addInterface, 5);
		common.jsClick(addInterface);
		common.log("Click on Interface.");

		common.waitForElementToBeClickable(clicktoAddDataset, 10).click();
		common.jsClick(clicktoAddDataset);
		common.waitForElementToBeClickable(clicktoAddDataset, 10).sendKeys("Material Master");
		common.pause(5);
		common.waitForElementToBeClickable(selectMaterialMaster, 10).click();
		
		
		common.log("Select Material Master Dataset");
		common.pause(10);
		
		common.waitForElementToBeClickable(clicktoAddInterface, 10).sendKeys(interfaceName1);
		common.pause(10);
		common.waitForElementToBeClickable(clicktoAddInterface, 10).sendKeys(Keys.DOWN);
		common.waitForElementToBeClickable(clicktoAddInterface, 10).sendKeys(Keys.ENTER);
		common.log("Select The interface" + interfaceName1);
		common.waitForElementToBeClickable(saveInterface, 10).click();
		common.log("Save the Interface");

	}

	public void removeRuleFromSteps(String flowName) {

		// Delete the Rules from Flow Steps:
		common.waitForElementToBeClickable(flowTab, 10).click();
		common.log("Navigate to Flow Tab");
		common.waitForElementToBeClickable(searchFlows, 5).clear();
		common.findElementBy(searchFlows, "Search Flow name").sendKeys(flowName);
		common.log("Search Flow name");

		common.waitForElementToBeClickable(extValFlow, 10).click();
		common.log("Open Flow");
		common.waitForElementToBeClickable(selectInitiatorStep, 5);
		common.jsClick(selectInitiatorStep);
		common.log("Select Initiator Step");

		common.waitForElementToBeClickable(businessPill, 5);
		common.jsClick(businessPill);
		common.log("Click on Business RUle Pill");

		common.waitForElementToBeClickable(deleteRuleInitiator, 5);
		common.jsClick(deleteRuleInitiator);
		common.log("Delete Rule form Initiator");
		common.waitForElementToBeClickable(ruleDeleteConfirm, 5);
		common.jsClick(ruleDeleteConfirm);
		common.log("Click on Confirm");
		common.pause(5);
		common.waitForElementToBeClickable(validateRuleWIH, 5).click();
		common.log("Select Validate Rule WIH Step");

		common.waitForElementToBeClickable(deleteRuleWIH, 5);
		common.jsClick(deleteRuleWIH);
		common.log("click on delete button");

		common.waitForElementToBeClickable(ruleDeleteConfirm, 5);
		common.jsClick(ruleDeleteConfirm);
		common.log("Click on Confirm");
	}
	
	public void removeRestIntegrationfromFLow(String flowName) {
		
		//Remove Rest Adapter form flow:
		
		common.waitForElementToBeClickable(restAdaptorStep, 10).click();
		common.jsClick(restAdaptorStep);
		common.log("Click on REST Adapter step.");
		
		common.waitForElementToBeClickable(deletInterfaceFlow, 5);
		common.jsClick(deletInterfaceFlow);
		common.log("Click on Delet button REST Interface");
		
		common.waitForElementToBeClickable(ruleDeleteConfirm, 5);
		common.jsClick(ruleDeleteConfirm);
		common.log("Click on Confirm");

		common.waitUntilElementToBeVisible(restAdaptorStep);
		
		common.waitForElementToBeClickable(closeFlowConfigSheet, 10).click();

		common.log("Close The Flow Config");

	}
	

	public void validationRuleDuplicateandDeletion(String ruleName) {

		// Navigate back to Data Tab :

		common.waitForElementToBeClickable(dataTab, 10);
		common.jsClick(dataTab);
		common.log("Navigate back to Data tab");

		common.waitForElementToBeClickable(search, 10);
		common.log("Click on Material master from left nav");

		common.type(search, "Material Master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.log("search for Material master Dataset");

		common.log("open forms and Rules");
		common.jsClick(formsAndRulesButton);
		common.pause(20);

		common.log("click on Business Rule");
		common.jsClick(businessRulesList);
		common.log("businnes rules");
		common.pause(40);

		// Search rule
		common.waitForElementToBeClickable(businessRuleSearchIcon, 10).sendKeys(ruleName);

		common.log("Search Business rules");

		// Duplicate rule
		common.findElementBy(firstBusinessRule, "Click on three dots against the rule").click();
		common.findElementBy(duplicateBusinessRule, "Click on Duplicate").click();

		// Verify that rule got duplicated
		common.pause(10);
		List<WebElement> duplicatedRule = driver.findElements(By.xpath("//p[normalize-space()='" + ruleName + "']"));
		softAssert.assertEquals(duplicatedRule.size(), 2, "Duplicate rule size should be 2");
		common.log("duplicate rule size -" + duplicatedRule.size());

		driver.findElement(By.xpath("(//p[normalize-space()='" + ruleName + "'])[1]")).click();
		validateRuleData(softAssert, ruleName);

		common.pause(10);

		driver.findElement(By.xpath("(//p[normalize-space()='" + ruleName + "'])[2]")).click();
		validateRuleData(softAssert, ruleName);

		common.log("delete rules");
		common.pause(10);
		driver.findElement(By.xpath("(//th[contains(text(),'Rule name')]//following::mat-icon[@role='img'])[1]"))
				.click();
		common.pause(5);
		common.jsClick(deleteBusinessRule);
		common.pause(5);
		common.jsClick(confirmDeleteView);

		common.pause(20);
		driver.findElement(By.xpath("(//th[contains(text(),'Rule name')]//following::mat-icon[@role='img'])[1]"))
				.click();
		common.pause(5);
		common.jsClick(deleteBusinessRule);
		common.pause(5);
		common.jsClick(confirmDeleteView);

		common.log("delete rules complete");

		common.jsClick(businessRuleSearchIcon);
		common.findElement(businessRuleSearchIcon).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(businessRuleSearchIcon).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(businessRuleSearchIcon).sendKeys(Keys.DELETE);
		common.findElementBy(businessRuleSearchIcon, "Search Business rules").sendKeys(ruleName);
		common.pause(10);
		List<WebElement> duplicatedRuleNew = driver.findElements(By.xpath("//p[normalize-space()='" + ruleName + "']"));
		common.log("Rule size after deletion " + duplicatedRuleNew.size());
		softAssert.assertEquals(duplicatedRuleNew.size(), 0, "Duplicate rule size should be 0");

	}

	public void editValidationRule(String ruleName) {
		common.log("add rule:" + ruleName);
		// Search rule
		common.waitForElementToBeClickable(businessRuleSearchIcon, 10).sendKeys(ruleName);
		common.log("Search Business rules");
		common.findElementBy(firstBusinessRule, "Click on three dots against the rule").click();
		common.jsClick(editBusinessRule);

		common.pause(10);
		common.findElementBy(deleteErrorField, "Remove error field").click();

		// Save rule
		common.pause(5);
		common.findElementBy(businessRuleSaveBtn, "Save external validation rule").click();
	}

	public void validateRuleData(SoftAssert softAssert, String ruleName) {

		common.pause(10);
		common.log(
				" category value " + common.findElementBy(completeness, "Select Category Type").getAttribute("value"));
		softAssert.assertEquals(common.findElementBy(completeness, "Select Category Type").getAttribute("value"),
				"Completeness", "category verification");

		common.log(" Rule value " + common.findElementBy(typeRuleNameToAdd, "Select Rule name").getAttribute("value"));

		softAssert.assertEquals(common.findElementBy(typeRuleNameToAdd, "Select Rule name").getAttribute("value"),
				ruleName, "Rule name verification");

		common.log(
				" Interface value " + common.findElementBy(interfaceForRule, "Select Interface").getAttribute("value"));

		softAssert.assertEquals(common.findElementBy(interfaceForRule, "Select Interface").getAttribute("value"),
				"External validation For automation", "Interface name verification");

		common.log(" Error field value " + common.findElementBy(errorChip, "Select Error field").getText());
		softAssert.assertEquals(common.findElementBy(errorChip, "Select Error field").getText(), "Material Type",
				"Error field name verification");

		common.pause(10);

		common.findElement(closeBussinessRuleTab).click();

	}

	public void postApiForGetSuccessStatusForDqScore(String token, String automationNumber, boolean isError) {

		common.log("<b>Post API started</b>");
		common.startTime();
		String apiUrl = "https://qar.masterdataonline.com/process/MDORest/initiate?flowId=L52occ5Y70rg%2F47kaMSKFSbqXF5kEnVO04sCSBD%2B%2FBU%3D";
		common.log("Enter API URL: " + apiUrl);
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpPost httpPost = new HttpPost(apiUrl);
			httpPost.setHeader(HttpHeaders.AUTHORIZATION, "Bearer " + token);
			String successPayload = new String(
					Files.readAllBytes(Paths.get("payloads/DqPayloadSuccess.json").toAbsolutePath()));
			JSONObject jsonObject = new JSONObject(successPayload);

			JSONObject hdvs = jsonObject.getJSONObject("mdoRecordES").getJSONObject("hdvs");

			JSONObject firstVcObject = hdvs.getJSONObject("FLD_545886285").getJSONArray("vc").getJSONObject(0);
			firstVcObject.put("c", automationNumber);

			if (isError) {
				JSONObject materialType = hdvs.getJSONObject("FLD_399866174").getJSONArray("vc").getJSONObject(0);
				JSONObject volumeUnit = hdvs.getJSONObject("FLD_875839712").getJSONArray("vc").getJSONObject(0);
				materialType.put("c", "CBAU");
				materialType.put("t", "Compatible Unit");
				volumeUnit.put("c", "ML");
				volumeUnit.put("t", "MiliLiter");
			}

			String jsonBody = jsonObject.toString();
			StringEntity entity = new StringEntity(jsonBody, ContentType.APPLICATION_JSON);
			httpPost.setEntity(entity);
			common.log("Uploaded payload for All Success status");

			HttpResponse response = httpClient.execute(httpPost);
			common.log("<b>Status code: " + response.getStatusLine().getStatusCode() + "</b>");
			int strSuccessCode = 200;
			common.assertTwoValuesAreEqualInt(response.getStatusLine().getStatusCode(), strSuccessCode);
			HttpEntity responseEntity = response.getEntity();

			if (responseEntity != null) {
				String stringResponse = EntityUtils.toString(responseEntity);
				JSONObject jsonResponse = new JSONObject(stringResponse);
				common.log("Response status: " + jsonResponse.get("status"));
				common.log(("Response: " + stringResponse));
				common.assertTwoValuesAreEqual(jsonResponse.get("status"), "SUCCESS");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		common.log("<b>Post API completed</b>");
		common.endTime("Post API Response ");
	}

	public void verifyRestTypeSystemCreation(SoftAssert softAssert) {
		common.pause(20);
		common.log("Click on profile icon");
		common.findElement(profileIcon).click();
		common.log("Click on setting icon");
		common.findElement(settingsProfile).click();
		common.pause(20);
		common.log("Click on connectivity icon");
		common.findElement(connectivity).click();
		common.log("Click on New button icon");
		common.findElement(newBtn).click();
		common.log("Click on New system icon");
		common.findElement(newSystem).click();
		String interfaceHeaderTitle = common.findElement(interfaceAdaptorHeader).getText();
		softAssert.assertEquals(interfaceHeaderTitle, "Interface adaptors");
		softAssert.assertEquals(common.waitForElementToBeVisible(sapBtp, 10).getText(), "SAP BTP");
		common.moveToElement(sapBtpTooltip);
		softAssert.assertEquals(common.waitForElementToBeVisible(sapBtpHelpMsg, 20).getText() ,"Adaptor can be used to integrate data with SAP ERP and S4HANA systems");
		
		
		common.findElement(searchConnectors).sendKeys("Rest");
		common.log("Select Rest tye connection");
		common.log("verify the tool tip message for Rest type adaptor");
		common.moveToElement(restTypeTooltip);
		softAssert.assertEquals(common.waitForElementToBeVisible(restTypeAdaptorHelpMsg, 20).getText(), "Adaptor can be used to integrate MDO data with other external systems and perform data validations or to enrich data");
		Actions actions =new Actions(driver);  
		actions.sendKeys(Keys.ESCAPE).perform();
		
		common.waitUntilElementToBeClickable(restTypeSelect);
		common.findElement(restTypeSelect).click();

		common.log("Fill information for New system Creation");
		common.findElement(connectionName).sendKeys(connectionNameValue);
		common.findElement(aliasConnection).sendKeys(connectionNameValue);
		common.findElement(systemDescription).sendKeys(connectionNameValue);
		enterSystemInvalidUrlCredentials(softAssert, systemUrl);
	}

	public void enterSystemInvalidUrlCredentials(SoftAssert softAssert, WebElement hostURl) {
		common.log("invalid url with https");
		String invalidSystemUrlName = "https://cpi-non-production-bwvnkkkk.it-cpi002-rt.cfapps.ap10.hana.ondemand.com";
		String invalidUrlHealthCheck = "/http/rvalidateq";
		String invalidSystemUrlName1 = "//cpi-non-production-bwvnkkkk.it-cpi002-rt.cfapps.ap10.hana.ondemand.com";
		String invalidUrlHealthCheck1 = "/http/rvalidat";
		String invalidUsername = "sb-51b0f500-d936-4c09-9c20-6844effc3698!b2260|it-rt-cpi-non-production-bwvnkkkk!b";
		String invalidPassword = "a41e0637-d4a7-4aaa-ad4e-c8f5fc4928d2$jFyUTnpAvkXgXz7y1_yPpF6UuPIWYMLxC6c5S0W8Y";

		String validSystemUrl = "https://cpi-non-production-bwvnkkkk.it-cpi002-rt.cfapps.ap10.hana.ondemand.com";
		String validUrlHealthCheck = "/http/rvalidateqarnew";
		String validUsername = "sb-51b0f500-d936-4c09-9c20-6844effc3698!b2260|it-rt-cpi-non-production-bwvnkkkk!b80";
		String validPassword = "a41e0637-d4a7-4aaa-ad4e-c8f5fc4928d2$jFyUTnpAvkXgXz7y1_yPpF6UuPIWYMLxC6c5S0W8Y4o=";

		common.fieldClear(hostURl, "remove existing url");
		common.findElement(hostURl).sendKeys(invalidSystemUrlName);
		common.fieldClear(healthCheckEndpoint, "remove existing healthcheckendpoint");
		common.findElement(healthCheckEndpoint).sendKeys(invalidUrlHealthCheck);
		common.fieldClear(username, "remove existing username");
		common.findElement(username).sendKeys(validUsername);
		common.fieldClear(password, "remove existing password");
		common.findElement(password).sendKeys(validPassword);
		common.waitUntilElementToBeClickable(systemSubmitButton);
		common.findElement(systemSubmitButton).click();
		common.pause(20);

		common.log("connectionName" + connectionNameValue);
		softAssert.assertEquals(invalidURLWithhttps.getText(),
				"Unable to reach " + connectionNameValue + ". Please check the system URL and try again.");

		common.log("invalid url without https");
		common.findElement(hostURl).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(hostURl).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(hostURl).sendKeys(Keys.DELETE);
		common.findElement(hostURl).sendKeys(invalidSystemUrlName1);
		
		common.fieldClear(healthCheckEndpoint, "remove existing healthcheckendpoint");
		common.findElement(healthCheckEndpoint).sendKeys(invalidUrlHealthCheck1);
		common.waitUntilElementToBeClickable(systemSubmitButton);
		common.findElement(systemSubmitButton).click();
		common.pause(20);

		softAssert.assertEquals(urlErrorValidationMsg.getText(),
				"Invalid System URL. Please check your URL and try again.");

		common.log("invalid username");

		common.findElement(hostURl).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(hostURl).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(hostURl).sendKeys(Keys.DELETE);
		common.findElement(hostURl).sendKeys(validSystemUrl);
		
		common.fieldClear(healthCheckEndpoint, "remove existing healthcheckendpoint");
		common.findElement(healthCheckEndpoint).sendKeys(validUrlHealthCheck);

		common.findElement(username).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(username).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(username).sendKeys(Keys.DELETE);
		common.findElement(username).sendKeys(invalidUsername);
		common.waitUntilElementToBeClickable(systemSubmitButton);
		common.findElement(systemSubmitButton).click();
		common.pause(20);

		softAssert.assertEquals(credentialsErrMsg.getText(),
				"Invalid credentials. Please check your login credentials and try again.");

		common.log("invalid password");
		common.findElement(username).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(username).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(username).sendKeys(Keys.DELETE);
		common.findElement(username).sendKeys(validUsername);
		common.waitUntilElementToBeClickable(systemSubmitButton);
		common.pause(20);

		common.findElement(password).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(password).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(password).sendKeys(Keys.DELETE);
		common.findElement(password).sendKeys(invalidPassword);
		common.waitUntilElementToBeClickable(systemSubmitButton);
		common.findElement(systemSubmitButton).click();
		common.pause(20);

		softAssert.assertEquals(credentialsErrMsg.getText(),
				"Invalid credentials. Please check your login credentials and try again.");

		common.log("enter valid credentials");
		common.findElement(password).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(password).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(password).sendKeys(Keys.DELETE);
		common.findElement(password).sendKeys(validPassword);
		common.waitUntilElementToBeClickable(systemSubmitButton);
		common.findElement(systemSubmitButton).click();
		common.pause(40);

	}

	public void verifyTestEditDeleteFunctionalities(SoftAssert softAssert) {

		common.log("Edit System");
		common.findElement(searchSystem).sendKeys(connectionNameValue);
		common.pause(20);
		common.findElement(systemEllipsisIcon).click();
		common.findElement(testConnection).click();
		common.log("Test connection");
		softAssert.assertEquals(testConnetionSuccessMsg.getText(), "Test connection is successful!");
		common.pause(20);

		common.findElement(systemEllipsisIcon).click();
		common.pause(20);
		common.findElement(systemEdit).click();
		common.fieldClear(aliasConnectionEdit, "clear alias field value");
		common.findElement(aliasConnectionEdit).sendKeys(connectionNameValueforEdit);
		common.fieldClear(connectionDesc, "clear connection Description value");
		common.findElement(connectionDesc).sendKeys(connectionNameValueforEdit);
		enterSystemInvalidUrlCredentials(softAssert, hostName);
		summaryVerificationAfterEdit(softAssert);

	}

	public void summaryVerificationAfterEdit(SoftAssert softAssert) {
		common.log("Summary verification");
		common.findElement(systemEllipsisIcon).click();
		common.findElement(systemEdit).click();
		common.log("Value - " + aliasConnectionEdit.getAttribute("value") + " - " + connectionNameValueforEdit);
		softAssert.assertEquals(aliasConnectionEdit.getAttribute("value"), connectionNameValueforEdit);
		common.log("Value - " + connectionDesc.getAttribute("value") + " - " + connectionNameValueforEdit);
		softAssert.assertEquals(connectionDesc.getAttribute("value"), connectionNameValueforEdit);
		common.pause(10);
		common.findElement(crossIconConnectionSettings).click();
	}

	public void createInterface(SoftAssert softAssert, String selectInterfaceType) {

		common.log("Create new interface");
		common.findElement(newBtn).click();
		common.findElement(newInterface).click();

		common.waitUntilElementToBeClickable(interfaceName);
		common.log("Fill interface Information");
		common.findElement(interfaceName).sendKeys(interfaceName1);

		// Select dataset
		common.findElement(selectDatasetForInterface).sendKeys("Material Master");
		common.waitUntilElementToBeClickable(materialMasterDataset);
		common.findElement(materialMasterDataset).click();

		if ("MDO REST for Enrichment".equalsIgnoreCase(selectInterfaceType)) {
			common.log("Creating Enrichment Type Interface");
			// Interface
			common.findElement(interfaceType).sendKeys(selectInterfaceType);
			common.waitUntilElementToBeClickable(enrichmentType);
			common.findElement(enrichmentType).click();

			common.findElement(dataSettings).sendKeys("Complete data");
			common.waitUntilElementToBeClickable(completeData);
			common.findElement(completeData).click();
		} else {
			common.log("Creating Validations Type Interface");
			// Interface
			common.findElement(interfaceType).sendKeys(selectInterfaceType);
			common.waitUntilElementToBeClickable(validationType);
			common.findElement(validationType).click();
		}

		common.findElement(aliasInterface).sendKeys(connectionNameValue);
		common.pause(5);
		common.findElement(aliasInterface).sendKeys(Keys.DOWN);
		common.findElement(aliasInterface).sendKeys(Keys.ENTER);
		common.findElement(urlEndpoint).sendKeys("/http/rvalidateqarnew");

		common.findElement(activeToggle).isEnabled();

		common.log("Save Interface");
		common.waitUntilElementToBeClickable(saveButtonExternal);
		common.findElement(saveButtonExternal).click();

	}

	public void verifyEditDuplicateActiveOptionsForInterface(SoftAssert softAssert, String interfaceTypeSelect) {

		common.waitUntilElementToBeClickable(interfaceHeaderTab);
		common.jsClick(interfaceHeaderTab);
		common.log("Search interface " + interfaceName1);
		common.jsClick(searchInterface);
		common.findElement(searchInterface).sendKeys(interfaceName1);
		common.pause(30);
		common.findElement(ellipsisIconOfInterface).click();
		common.log("Click on edit");
		common.findElement(systemEdit).click();
		common.log("Change data");

		common.waitUntilElementToBeClickable(interfaceName);
		common.fieldClear(interfaceName, "change the interface name");
		common.pause(10);
		common.findElement(interfaceName).sendKeys(interfaceNameForEdit);

		common.fieldClear(selectDatasetForInterface, "change dataset");
		common.findElement(selectDatasetForInterface).sendKeys("Business Partner");
		common.waitUntilElementToBeClickable(businessPartnerDataset);
		common.findElement(businessPartnerDataset).click();

		common.findElement(activeToggle).click();

		if ("MDO REST for Enrichment".equalsIgnoreCase(interfaceTypeSelect)) {

			common.fieldClear(dataSettings, "change data setting");
			common.findElement(dataSettings).sendKeys("changes only");
			common.waitUntilElementToBeClickable(changesOnly);
			common.findElement(changesOnly).click();
		}

		common.log("Click on save");
		common.findElement(saveButtonExternal).click();
		common.waitUntilElementToBeClickable(searchInterface);
		common.fieldClear(searchInterface, "clear interface name and enter edited interface name");
		common.findElement(searchInterface).sendKeys(interfaceNameForEdit);
		common.pause(20);
		WebElement statusOfInterface= common.waitForElementToBeVisible("//p[normalize-space()='"+interfaceNameForEdit+"']/../../..//span[contains(text(),'Inactive')]", 40);
		common.waitForElementToBeVisible(statusOfInterface, 40);
		common.log("interface status "+statusOfInterface.getText());
		softAssert.assertEquals(statusOfInterface.getText().toLowerCase(), "Inactive".toLowerCase());
		softAssert.assertEquals(interfaceNameAfterEdit.getText(), interfaceNameForEdit);
		softAssert.assertEquals(datasetNameAfterEdit.getText().toLowerCase(), "Business Partner".toLowerCase());

		common.findElement(ellipsisIconOfInterface).click();
		common.findElement(activateButton).click();
		common.waitUntilElementToBeClickable(confirmButton);
		common.findElement(confirmButton).click();

		// Summary of config verificiation
		common.findElement(ellipsisIconOfInterface).click();
		common.waitUntilElementToBeClickable(systemEdit);
		common.log("Click on Interface to verify summary");
		common.findElement(systemEdit).click();
		common.waitUntilElementToBeVisible(interfaceName);
		common.log("Verify interface name");
		softAssert.assertEquals(interfaceName.getAttribute("value").toLowerCase(), interfaceNameForEdit.toLowerCase());
		if ("MDO REST for Enrichment".equalsIgnoreCase(interfaceTypeSelect)) {
			common.log("Verify interface type");
			softAssert.assertEquals(interfaceType.getAttribute("value").toLowerCase(),
					"MDO REST for Enrichment".toLowerCase());
			common.log("Verify interface data setting");
			softAssert.assertEquals(dataSettings.getAttribute("value").toLowerCase(), "changes only".toLowerCase());
		} else {
			common.log("Verify interface type");
			softAssert.assertEquals(interfaceType.getAttribute("value").toLowerCase(),
					"MDO REST for Validations".toLowerCase());
		}

		common.findElementBy(closeBussinessRuleTab, "close window").click();
		WebElement statusOfInterfaceNew= common.waitForElementToBeVisible("//p[normalize-space()='"+interfaceNameForEdit+"']/../../..//span[contains(text(),'Active')]", 40);
		common.log("printing value for assertion for active/inactive - " + statusOfInterfaceNew.getText());
		common.waitForElementToBeVisible(statusOfInterfaceNew, 40);
		softAssert.assertEquals(statusOfInterfaceNew.getText().toLowerCase(), "Active".toLowerCase());

		deleteInterface(interfaceNameForEdit);
		deleteRestTypeConnection(connectionNameValue);

	}

	void deleteInterface(String interfaceNameToBeDeleted) {

		common.waitUntilElementToBeClickable(interfaceHeaderTab);
		common.jsClick(interfaceHeaderTab);
		common.log("Search interface for deletion " + interfaceNameToBeDeleted);
		common.jsClick(searchInterface);
		common.fieldClear(searchInterface, "Clear serach");
		common.findElement(searchInterface).sendKeys(interfaceNameToBeDeleted);
		common.pause(20);
		WebElement interfaceToBeDeleted = common.waitForElementToBeVisible("//p[normalize-space()='"+interfaceNameToBeDeleted+"']/../../..//mat-icon[@role='img']", 40);
		common.findElement(interfaceToBeDeleted).click();
		common.findElement(deleteOption).click();
		common.log("Click on delete");
		common.waitUntilElementToBeClickable(confirmButton);
		common.log("Click on confirm");
		common.findElement(confirmButton).click();
	}

	void deleteRestTypeConnection(String connectionNameValueForDeletion) {
		common.findElement(systemHeadertab).click();
		common.waitUntilElementToBeClickable(searchSystem);
		common.log("Search rest type connection for deletion");
		common.fieldClear(searchSystem, "clear search field of system");
		common.findElement(searchSystem).sendKeys(connectionNameValueForDeletion);
		WebElement systemToBeDeleted = common.waitForElementToBeVisible("//p[normalize-space()='"+connectionNameValueForDeletion+"']/../../..//mat-icon[@role='img']", 40);
		common.findElement(systemToBeDeleted).click();
		common.log("Click on delete");
		common.findElement(deleteOption).click();
		common.log("Click on confirm");
		common.findElement(confirmButton).click();
	}

	// close connectivity Settings page:

	public void closeConnectivityPage() {
		common.waitUntilElementToBeClickable(closeSettings).click();

		common.waitForElementToBeInvisible(closeSettings ,10);
		

	}

	// close forms and rules page:

	public void closeFormsandRulesPage() {
		common.waitUntilElementToBeClickable(closeFormsAndRulesSheet).click();

	}

	public void closeFlowConfig() {
		common.waitUntilElementToBeClickable(closeFlowConfigSheet).click();
	}

	// Add Flow to Package:
	
	public void addFlowinPackage(SoftAssert softAssert, String flowName) {
		
		
		common.log("Click on profile icon");
		common.waitUntilElementToBeClickable(profileIcon).click();
		common.log("Click on setting icon");
		common.waitUntilElementToBeClickable(settingsProfile).click();
		
		common.log("Click on Settings");
		common.waitUntilElementToBeClickable(clickOnPackages).click();
		
		common.log("click on Packages");
		  common.waitForElementToBeClickable(clickOnNewPackage, 10);
		  common.jsClick(clickOnNewPackage);
		  common.log("Click on New Package Button.");
		  common.waitForElementToBeClickable(buildYourOwn, 10);
		  common.jsClick(buildYourOwn); common.log("Click on build your own Button.");
		  common.waitForElementToBeClickable(packageName, 10).sendKeys(extValPackage);
		  common.log("Name given to the Package :" + extValPackage);
		  common.jsClick(searchPackageElements);
		 
		
		
		common.waitForElementToBeClickable(searchPackageElements, 10).sendKeys(flowName);
		common.log("Search flow name: "+ flowName);
		common.waitForElementToBeClickable(flowPackage, 10).click();
		common.log("Click on Flow name: "+ flowName);
	
		common.waitUntilElementToBeVisible(flowPackage);
        common.log("Drag N Drop PackageTest");
        
        common.dragAndDrop(flowPackage, dragNDropSection);
        
        common.log("Flow has been added to package.");
        common.pause(10);
        common.waitForElementToBeClickable(savePackage,10);
		common.jsClick(savePackage);
		
		common.log("Save the Package");
		common.waitForElementToBeVisible(clickOnNewPackage, 10);
		
		common.refreshPage();
		
        common.waitForElementToBeClickable(searchPackge, 20).sendKeys(extValPackage);
		common.log("search for Package");
		common.pause(10);
		common.waitForElementToBeClickable(ellipsisIconPackage, 10).click();
		common.log("Click on Ellipsis icon");
		common.waitForElementToBeClickable(publishPackage, 10).click();
		common.log("Publish package.");
		
	}
	
	
		public void importPackage() {
			
			
			  common.log("Click on profile icon");
			  common.waitUntilElementToBeClickable(profileIcon).click();
			  common.log("Click on setting icon");
			  common.waitUntilElementToBeClickable(settingsProfile).click();
			 
			  common.waitUntilElementToBeClickable(clickOnPackages).click();
			 
			 
			common.log("click on Packages");
			common.waitForElementToBeClickable(clickOnNewPackage, 10);
			common.jsClick(clickOnNewPackage);
			common.log("Click on New Package");
			common.waitForElementToBeClickable(exploreConnectHubOption, 10);
			common.jsClick(exploreConnectHubOption);
			common.log("Explore connkethub");
			
			
			common.waitForElementToBeClickable(searchInputPackages, 10).sendKeys(extValPackage);
			common.log("search for Package in ConnektHub");
			common.pause(15);
			common.waitForElementToBeClickable(getButton, 10).click();
			common.log("Get the package");
			
			common.waitForElementToBeClickable(confirmPackageImport, 10).click();
			common.log("confirm the package import");
			common.waitForElementToBeClickable(closeExploreconnekthub, 10).click();
			common.log("Close ConnektHub");
		
	}
		
		public void Searchinjobs() {
		    common.waitForElementToBeClickable(jobsIcon,10).click();
		    common.waitForElementToBeClickable(JobSearch,10).click();
		    common.type(JobSearch,extValPackage);
	    	WebElement job = common.waitUntilElementToBeVisible(jobComplete);
		    String jobStatus = job.getText();
		    int retry = 0;
		    
		    common.log("This is jobstatus: "+jobStatus);
		    
		     
		    while(jobStatus.equals("RUNNING")) {
		    	
		    	
			    common.waitForElementToBeClickable(JobSearch,10).click();
			    common.type(JobSearch,extValPackage);
		    	job = common.waitUntilElementToBeClickable(jobComplete);
		    	jobStatus = job.getText();
		    	if(jobStatus.equals("COMPLETED")) {
		    		break;
		    	}else {
		    		common.pause(10);
		    		common.waitForElementToBeClickable(upcomingJob,10).click();
		    		retry++;
		    		common.waitForElementToBeClickable(currentJob, 10).click();
		    	}
		    	
		    	if(retry >= 10) {
		    		break;
		    	}
		    }
		    if(jobStatus.equals("COMPLETED")) {
		    	common.log("package completed");
		    }else if(jobStatus.equals("FAILED")){
		    	common.log("package failed");
		    }else {
		    	common.log("something went wrong");
		    }
		    common.pause(10);
		    common.waitForElementToBeClickable(closeBtn,30).click();
		    
	        }
		
		
		public void verifyFlow(SoftAssert softAssert, String flowName, String ruleName) {
			
			
			common.waitForElementToBeClickable(flowTab, 10).click();
			common.log("Navigate to Flow Tab");

			common.waitForElementToBeClickable(searchFlows, 5).sendKeys(flowName);
			common.log("Search Flow Name");

			common.waitForElementToBeClickable(extValFlow, 20).click();
			common.log("Open Flow");

			common.waitForElementToBeClickable(selectInitiatorStep, 5);
			common.jsClick(selectInitiatorStep);
			common.log("Select Initiator Step");
			
			common.waitForElementToBeClickable(businessPill, 5);
			common.jsClick(businessPill);
			common.log("Click on Business RUle Pill");
			
			
			WebElement ruleNameonFLow = common.waitForElementToBeVisible("//*[contains(text(),'"+ruleName+"')]", 25);
					
					//driver.findElement(By.xpath("//p[normalize-space()='" + ruleName + "']"));
		    String ruleNameonimportedFlow = ruleNameonFLow.getText();
			//assertion

			softAssert.assertEquals(ruleNameonimportedFlow,ruleName);
			

			common.waitForElementToBeClickable(validateRuleWIH, 10);
			common.jsClick(validateRuleWIH);
			common.log("Click on Validate Rule WIH Step");

			//assertion
			
			softAssert.assertEquals(ruleNameonimportedFlow,ruleName);
	        
			
			
			common.pause(15);
			common.waitForElementToBeClickable(restAdaptorStep, 10).click();
			common.jsClick(restAdaptorStep);
			common.log("Click on REST Adapter step.");
			
			
			WebElement interfaceNameonFLow = common.waitForElementToBeVisible("//*[contains(text(),'"+interfaceName1+"')]", 25);
			
			//driver.findElement(By.xpath("//p[normalize-space()='" + interfaceName1 + "']"));
		    String interfaceNameonimportedFlow = interfaceNameonFLow.getText();
			//assertion
			softAssert.assertEquals(interfaceNameonimportedFlow,interfaceName1 );
			
		}
		

		public void goToConnectivityPage() {
			common.log("Click on profile icon");
			common.waitForElementToBeClickable(profileIcon,20).click();
			common.log("Click on setting icon");
			common.waitForElementToBeClickable(settingsProfile,20).click();
			common.log("Click on connectivity icon");
			common.waitForElementToBeClickable(connectivity,20).click();
		}
		public void clickOnInterfaceHeaderAndApplyFilters() throws Exception {
			common.log("click on interface tab");
			common.waitForElementToBeClickable(interfaceHeaderTab, 20).click();
			common.log("click on type filter");
			common.waitForElementToBeClickable(typeFilter, 10).click();
			common.log("apply data upload filter");
			common.waitForElementToBeClickable(dataUploadFilter, 10).click();
			common.log("click on apply");
			common.waitForElementToBeClickable(applyFilterButton, 10).click();
			common.waitForElementToBeInvisible(applyFilterButton, 30);
			common.waitForElementToBeVisible(interfacesTypeList.get(0), 30);
			verifyInterfaceTypeFilter("data Upload", softAssert);
			common.refreshPage();
			common.log("click on interface tab");
			common.waitForElementToBeVisible(interfaceHeaderTab, 20);
			common.waitForElementToBeClickable(interfaceHeaderTab, 20).click();
			common.log("click on type filter");
			common.waitForElementToBeClickable(typeFilter, 20);
			common.waitForElementToBeClickable(typeFilter, 10).click();
	
			common.scrollToElement(mdoRestInterfaceFilter);
			common.waitForElementToBeClickable(mdoRestInterfaceFilter, 20).click();
			common.log("click on apply");
			common.waitForElementToBeClickable(applyFilterButton, 10).click();
			common.waitForElementToBeInvisible(applyFilterButton, 30);
			common.waitForElementToBeVisible(interfacesTypeList.get(0), 30);
			
			verifyInterfaceTypeFilter("MDO REST for Validations", softAssert);
		}
		
		public void verifyInterfaceTypeFilter(String interfaceType, SoftAssert softAssert) {
			common.pause(40);
			
			common.log("Verify interface type filters");
			List <WebElement> interfaceList=interfacesTypeList;
			for(WebElement typeOfInterface : interfaceList)
			{
				
				System.out.println("typeOfInterface.getText() : "+typeOfInterface.getText() );
				softAssert.assertEquals(typeOfInterface.getText(), interfaceType, "The element "+typeOfInterface.getText()+" is different than "+interfaceType);
			}
			
			 
		}
		
	
		
	
		    


		
		
		

public void goToInterfaces(SoftAssert softAssert, String dataSetting) {

			common.waitForElementToBeClickable(profileIcon, 20);
			common.log("Click on profile icon");
			common.findElement(profileIcon).click();
			common.waitForElementToBeClickable(settingsProfile, 20);
			common.log("Click on setting icon");
			common.findElement(settingsProfile).click();
			common.waitForElementToBeClickable(connectivity, 20);
			common.log("Click on connectivity icon");
			common.findElement(connectivity).click();
			common.log("Click on New button icon");

			common.log("Click on interface tab");
			common.waitForElementToBeClickable(interfaceHeaderTab, 20);
			common.findElement(interfaceHeaderTab).click();
			common.log("Create new interface");
			common.waitForElementToBeClickable(newBtn, 20);
			common.findElement(newBtn).click();
			common.findElement(newInterface).click();

			common.findElement(interfaceType).sendKeys("data upload");
			common.waitForElementToBeClickable(dataUpload,20);
			common.findElement(dataUpload).click();
			common.log("data setting should not be visible " + dataSettingVisibility.size());
			softAssert.assertEquals(dataSettingVisibility.size(), 0);

			common.log("export dataset file option should not be visible " + exportDatasetFile.size());
			softAssert.assertEquals(exportDatasetFile.size(), 0);

			common.waitForElementToBeClickable(closeBussinessRuleTab,20);
			common.jsClick(closeBussinessRuleTab);

			common.waitForElementToBeClickable(searchInterface,20);
			common.log("Search interface " + "Integration Restadapter");
			common.jsClick(searchInterface);
			common.findElement(searchInterface).sendKeys("Integration Restadapter");

			common.waitForElementToBeClickable(interfaceNameInt, 30);
			common.findElement(ellipsisIconOfInterface).click();
			common.log("Click on edit");
			common.findElement(systemEdit).click();
			common.log("Change data");
			common.waitUntilElementToBeClickable(interfaceName);
			common.fieldClear(selectDatasetForInterface, "change dataset");
			common.findElement(selectDatasetForInterface).sendKeys("Material Master");
			common.waitForElementToBeClickable(materialMasterDataset,20).click();

			if("complete".equalsIgnoreCase(dataSetting)) {
				common.fieldClear(dataSettings, "change data setting");
				common.findElement(dataSettings).sendKeys("Complete data");
				common.waitUntilElementToBeClickable(completeData);
				common.findElement(completeData).click();
			}else {
				common.fieldClear(dataSettings, "change data setting");
				common.findElement(dataSettings).sendKeys("changes only");
				common.waitUntilElementToBeClickable(changesOnly);
				common.findElement(changesOnly).click();
			}

			common.log("Click on save");
			//common.waitForElementToBeClickable(saveButton,20);
			common.jsClick(saveButtonExternal);


		}

		public void verifyIntegrationLog(SoftAssert softAssert, String recordNumber, String dataSetting) {
			common.waitForElementToBeClickable(homeTab, 200);
			common.jsClick(homeTab);

			common.waitForElementToBeClickable(dataTab, 200);
			common.jsClick(dataTab);
			common.log("Click on Material master from left nav");
			common.waitForElementToBeClickable(search, 100);
			common.findElement(search).click();
			common.type(search, "Material Master");
			common.waitForElementToBeClickable(materialMaster, 20);
			common.findElement(materialMaster).click();
			common.waitForElementToBeClickable(searchPlaceHolder, 20);
			common.findElementBy(searchPlaceHolder, recordNumber);
			common.type(searchPlaceHolder, recordNumber);
			common.log("Click on apply");
			common.waitForElementToBeClickable(applySearch, 20);
			common.findElement(applySearch).click();
			common.waitForElementToBeClickable(firstValueMaterialMaster, 80);
			common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
			common.waitUntilElementToBeVisible(viewPLog);
			common.findElementBy(viewPLog, "Select view process log option").click();
			common.waitUntilElementToBeVisible(closeIconForProcessLog);
			if (common.isElementDisplayed(processLogTitle)) {
				common.waitUntilElementToBeVisible(processLogTitle);
				String pLog = common.findElement(processLogTitle).getText();
				common.log("Process Log Title is : " + pLog);
				common.jsClick(processLogTitle);
				common.pause(5);
				String status = common.findElement(statusLabel).getText();
				common.log("Process Log Status is : " + status);
				softAssert.assertEquals(status, "N.A");
				common.waitForElementToBeClickable(viewIntegrationLogs, 40);
				common.findElementBy(viewIntegrationLogs, "Click on integration log").click();

				common.waitForElementToBeClickable(viewDetailInt, 40);
				common.findElementBy(viewDetailInt, "click on view details").click();

				common.waitForElementToBeClickable(integrationRequest, 40);
				String requestInt = common.findElement(integrationRequest).getText();
				readAndValidateData(dataSetting,softAssert,requestInt);

				common.log("Close View process log page ");
				common.jsClick(closeIconForProcessLog);
				common.pause(10);
			} else {
				common.log("Blank page appear in view process log popup");
				common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
				softAssert.assertTrue(false,"Blank screen, process log not available");
			}
		}

		public void readAndValidateData(String dataSetting, SoftAssert softAssert, String jsonRequest) {

			JSONObject jsonObject = new JSONObject(jsonRequest);
			JSONObject hdvs = jsonObject.getJSONObject("hdvs");
			JSONObject hyvs = jsonObject.getJSONObject("hyvs").getJSONObject("2").getJSONArray("rows").getJSONObject(0);

			int fieldCount = hdvs.length();
			int hierarchyFieldCount = hyvs.length();

			common.log("Field Count hvds - "+fieldCount);
			common.log("Field count hyds - "+hierarchyFieldCount);

			if("complete".equalsIgnoreCase(dataSetting)) {
				JSONObject gvs = jsonObject.getJSONObject("gvs");
				int gridFieldCount = gvs.length();
				common.log("Field Count gvs - "+gridFieldCount);
				softAssert.assertEquals(fieldCount, 12);
				softAssert.assertEquals(hierarchyFieldCount, 8);
				softAssert.assertEquals(gridFieldCount,1);

			}else {
				softAssert.assertEquals(fieldCount, 17);
				softAssert.assertEquals(hierarchyFieldCount, 2);
				softAssert.assertEquals(jsonObject.has("gvs"), false);
			}
		}

		public void editMaterialToVerifyChangeOnly(SoftAssert softAssert, String recordNumber) throws IOException{

			common.waitForElementToBeClickable(dataTab, 200);
			common.jsClick(dataTab);
			common.log("Click on Material master from left nav");
			common.waitForElementToBeClickable(search, 100);
			common.findElement(search).click();
			common.type(search, "Material Master");
			common.waitForElementToBeClickable(materialMaster, 20);
			common.findElement(materialMaster).click();
			common.waitForElementToBeClickable(searchPlaceHolder, 20);
			common.findElementBy(searchPlaceHolder, recordNumber);
			common.type(searchPlaceHolder, recordNumber);
			common.log("Click on apply");
			common.waitForElementToBeClickable(applySearch, 20);
			common.findElement(applySearch).click();
			common.waitForElementToBeClickable(firstValueMaterialMaster, 20);
			common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
			common.log("Click on first value action icon");
			common.waitForElementToBeClickable(editOption,40);
			common.jsClick(editOption);
			common.waitForElementToBeClickable(NewIntegrationWIHFlowWeb,40);
			common.jsClick(NewIntegrationWIHFlowWeb);
			common.log("Click on NewIntegrationWIH");

			//Material Group
			common.waitForElementToBeClickable(materialGroup, 40);
			common.jsClick(materialGroup);
			common.fieldClear(materialGroup, "Clear material group");
			common.findElement(materialGroup).sendKeys("mechanics");
			common.waitForElementToBeClickable(materialGrpValueMechanics,40);
			common.jsClick(materialGrpValueMechanics);

			//Volume Unit
			common.waitForElementToBeClickable(volumeUnitField,40);
			common.jsClick(volumeUnitField);
			common.fieldClear(volumeUnitField, "Clear Volume Unit");
			common.findElement(volumeUnitField).sendKeys("Liter");
			common.waitForElementToBeClickable(volumeUnitLiter, 40);
			common.jsClick(volumeUnitLiter);

			// Add Plant
			common.waitForElementToBeClickable(plantDataTreeIcon,40);
			common.findElementBy(plantDataTreeIcon, "Click on Select plant option").click();
			common.waitForElementToBeClickable(plant0001Plus,40);
			common.findElement(plant0001Plus).click();

			common.waitForElementToBeClickable(mrpTypeInputField,40);
			common.findElement(mrpTypeInputField).sendKeys("ND");
			common.waitForElementToBeClickable(noPlanningMrpType,40);
			common.jsClick(noPlanningMrpType);

			common.waitForElementToBeClickable(saveScoreButton, 100);
			common.log("Click on save button.");
			common.jsClick(saveScoreButton);

		}

		public void approve_Record_reviewer(String recordNumber) {
			common.waitUntilElementToBeVisible(homeTab);
			common.findElementBy(homeTab, "Click on Home tab").click();
			common.pause(10);
			common.waitUntilElementToBeVisible(inboxMenu);
			common.findElementBy(inboxMenu, "Click on Inbox menu").click();
			common.pause(10);
			common.waitUntilElementToBeVisible(searchBoxInboxMenu);
			common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
			common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);
			common.pause(25);
			common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
			common.jsClick(actionIconForFirstValueReviewer);
			common.log("Click on first value action icon");
			common.findElementBy(approveBtn, "Approve option available").click();
			common.waitUntilElementToBeVisible(headerData);
			common.findElementBy(headerData, "Verify Header data appear");
			common.waitForElementToBeClickable(approveButtonReviewer,40);
			common.log("Click on Approve Button");
			common.jsClick(approveButtonReviewer);

		}


	public void navigateToFlow(String flowName){

		common.log("Navigate to Flow Tab");
		common.waitForElementToBeClickable(flowTab, 10).click();

		common.log("Search Flow Name");
		common.waitForElementToBeClickable(searchFlows, 5).sendKeys(flowName);

		common.waitForElementToBeVisible(Automate_REST_Adaptor,10);

		common.log("Click on The Searched Flow:" + flowName + "to Open Flow Settings");
		common.waitForElementToBeClickable(Automate_REST_Adaptor, 20).click();


	}

	public void createNewRulesSection() {
		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.pause(5);
		common.jsClick(dataTab);

		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(5);

		common.type(search, "Material Master");
		common.waitUntilElementToBeClickable(materialMaster).click();

		common.waitForElementToBeClickable(formsAndRulesButton,20).click();


		common.waitForElementToBeClickable(businessRulesList,10).click();
		common.log("businnes rules");


		common.log("Create new business rules");
		common.waitForElementToBeClickable(newBusinessRule,10).click();
	}

	public void selectRuleTypeAndVerifyInterface(String typeOfRule){
		// Select Rule Type

		common.waitForElementToBeVisible(ruleType, 15).sendKeys(typeOfRule);


		common.waitForElementToBeClickable("//div[@role='listbox']//span[contains(text(),\""+typeOfRule+"\")]",10).click();



		if (typeOfRule.equals("External validation")) {
			String fieldLabel = common.getText(InterfaceFieldLabel);


			softAssert.assertEquals(fieldLabel, "Interface");

			common.log("Select External Validation Rule as Rule Type.");

		}
		else {

			String fieldLabel2 = common.getText(InterfaceFieldLabel2);

			softAssert.assertEquals(fieldLabel2, "Fields");
			common.log("Select "+typeOfRule + "as Rule Type.");
		}

		common.log("This cases got Completed Successfully");

	}

	public void clearRuleTypeSelection(){

		common.waitForElementToBeVisible(ruleType, 15).clear();
	}

	public void assertInterfaceAtFlow(){

		// add interface Enrichemnt interface to Flow in REST Adapt.

		common.waitForElementToBeClickable(restAdaptorStep, 10).click();

		common.log("Click on REST Adapter step.");

		common.waitForElementToBeClickable(flowPlusIcon, 5);
		common.jsClick(flowPlusIcon);
		common.log("Click on Plus icon to add interface");
		common.waitForElementToBeClickable(addInterface, 5);
		common.jsClick(addInterface);
		common.log("Click on Interface.");

		String datasetName = common.getText(verifyDatasetNameinInterface);

		softAssert.assertEquals(datasetName,"Material Master    ");

		String nameofInterface = common.getText(verifyInterfaceNameinInterface);

		softAssert.assertEquals(nameofInterface, interfaceName1);

		common.waitForElementToBeClickable(closeIntefacePage, 5).click();

	}

}
