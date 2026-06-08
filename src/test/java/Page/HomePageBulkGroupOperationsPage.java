package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class HomePageBulkGroupOperationsPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	CreationOfParentWithChild creationOfParentWithChild;

	public HomePageBulkGroupOperationsPage(WebDriver driver) {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
	}

	public void groupByBulkRequest() {
		common.waitUntilElementToBeClickable(groupByButton).click();
		common.log("Click on Group By");
		common.waitUntilElementToBeClickable(bulkRequestButton);
		common.jsClick(bulkRequestButton);
		common.log("Click on Bulk Request");
	}

	public void searchBulkId(String bulkRequestId) {
		common.waitUntilElementToBeClickable(searchBoxBulkId).click();
		common.findElement(searchBoxBulkId).sendKeys(bulkRequestId);
		common.log("Click on Search and entered Bulk request ID:" + bulkRequestId);
		common.pause(30);
	}

	public void addDatasetStaticFilter(String searchDataset) {
		common.waitUntilElementToBeClickable(datasetStaticFilter).click();
		common.log("Click on Datatset filter");
		common.waitUntilElementToBeClickable(searchInFilter).click();
		common.findElement(searchInFilter).sendKeys(searchDataset);
		common.log("Click on Search and entered: "+searchDataset);
		common.pause(10);
		WebElement datasetCheckboxXpath = common.waitForElementToBeClickable("//span[contains(text(),'" +searchDataset+ "')]/..//span[@class='mat-checkbox-frame']", 30);
		common.jsClick(datasetCheckboxXpath);
		common.log("Click on " + searchDataset + " Checkbox");
		common.keyPressUsingActionClass(Keys.ESCAPE);
		common.log("Pressed escape");
	}

	public void addFlowStaticFilter(String searchFlow) {
		common.waitUntilElementToBeClickable(flowStaticFilter).click();
		common.log("Click on Flow filter");
		common.waitUntilElementToBeClickable(searchInFilter).click();
		common.findElement(searchInFilter).sendKeys(searchFlow);
		common.log("Click on Search and entered:" + searchFlow);
		common.pause(10);
		String dynamicFlowCheckboxXpath = "//span[contains(text(),'" + searchFlow + "')]/..//span[@class='mat-checkbox-frame']";
		WebElement flowCheckboxXpath = driver.findElement(By.xpath(dynamicFlowCheckboxXpath));
		common.waitUntilElementToBeClickable(flowCheckboxXpath);
		common.jsClick(flowCheckboxXpath);
		common.log("Click on " + searchFlow + " Checkbox");
		common.keyPressUsingActionClass(Keys.ESCAPE);
	}

	public void downloadBulkRequestToExcel(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(downloadBulkRequest).click();
		common.log("Click on Download");
		softAssert.assertEquals(downloadFileToast.isDisplayed(), true, "File downloaded");
		common.log("Downloaded excel file.");
	}

	public void verifyHelpTextInBulkRequest(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(groupByWithBulkAndCustomIcon).click();
		common.log("Click on Group by icon");
		common.moveToElement(bulkRequestButton);
		common.moveToElement(bulkRquestHelpIcon);
		common.log("Move on to the Bulk request and then to the Help text icon");
		boolean isHelpTextVisible = common.findElement(helpTextBulkRequest).isDisplayed();
		softAssert.assertTrue(isHelpTextVisible, "Help text should be visible");
		common.log("Help text is visible");
		common.keyPressUsingActionClass(Keys.ESCAPE);
		common.waitUntilElementToBeClickable(noneButton).click();
		common.log("Click on the None button");
	}

	public void verifyBulkIdInShowBulkRequest(String generatedBulkIdFromExcel, SoftAssert softAssert) {
		String dynamicXpathForbulkIdPresence = "//*[contains(text(),'" + generatedBulkIdFromExcel + "')]";
		boolean isBulkIdVisible = common.waitForElementToBeVisible(dynamicXpathForbulkIdPresence, 50).isDisplayed();
		softAssert.assertTrue(isBulkIdVisible, generatedBulkIdFromExcel + " value should be visible");
		common.log(generatedBulkIdFromExcel + " bulk request is visible");
	}

	public void verifyCustomViewInGroupBy(SoftAssert softAssert) {
		boolean isCustomViewVisible = common.waitForElementToBeVisible(customGroupBy, 30).isDisplayed();
		softAssert.assertTrue(isCustomViewVisible, "Custom view should be visible, but it was not found");
		common.log("Verified Custom view is visible");
	}

	public void clearAllFilters() {
		common.waitUntilElementToBeClickable(threeDotIconCustomFilter).click();
		common.log("Click on Three dot icon");
		common.waitUntilElementToBeClickable(clearAllFilters).click();
		common.log("Click on Clear All");
	}

	public void createNewFilters() {
		common.waitUntilElementToBeClickable(threeDotIconCustomFilter);
		common.jsClick(threeDotIconCustomFilter);
		common.log("Click on Three dot icon");
		common.waitUntilElementToBeClickable(createNewFilterbutton).click();
		common.log("Click on New Filter");
	}

	public void addFieldsInCustomFilters() {
		common.waitUntilElementToBeClickable(searchFieldOrStructure).click();
		common.findElement(searchFieldOrStructure).sendKeys("Material Type");
		common.log("Click on Search and enter Material Type");
		common.waitUntilElementToBeClickable(materialTypeFieldInFilter);
		common.jsClick(materialTypeFieldInFilter);
		common.log("select Material type");
		common.waitUntilElementToBeClickable(changeRequestStatusFilterSearch);
		common.waitForElementToBeClickable(changeRequestStatusFilterSearch, 20).click();
		common.waitForElementToBeClickable(changeRequestStatusFilterSearch, 20).sendKeys("ERSA");
		common.waitUntilElementToBeClickable(selectErsa);
		common.jsClick(selectErsa);
		common.log("select ersa");
		common.findElementBy(customFilterSave, "Click on save").click();
		common.waitUntilElementToBeInvisible(createFilterPopupMessage);
	}
	
	public void verifyGridAndHierarchySearchInCustomFilters(Map<String, List<String>> structureToFieldsMap, SoftAssert softAssert) {
	    for (Map.Entry<String, List<String>> entry : structureToFieldsMap.entrySet()) {
	        String structure = entry.getKey();
	        List<String> fields = entry.getValue();

	        common.waitUntilElementToBeClickable(searchFieldOrStructure).click();
	        common.findElement(searchFieldOrStructure).sendKeys(structure);
	        WebElement dynamicStructureXpath = common.waitForElementToBeVisible("//span[contains(@class, 'mat-expansion-indicator')]/preceding-sibling::span//p[normalize-space()='" + structure + "']", 20);
	        common.waitUntilElementToBeVisible(dynamicStructureXpath);
	        softAssert.assertTrue(dynamicStructureXpath.isDisplayed(), structure + " is not visible");
	        common.log(structure + " is visible");

	        for (String field : fields) {
	            WebElement dynamicFieldsXpath = common.waitForElementToBeVisible("//p[normalize-space()='" + field + "']", 20);
	            softAssert.assertTrue(dynamicFieldsXpath.isDisplayed(), field + " is not visible in " + structure);
	            common.log(field + " is visible in " + structure);
	        }
	        common.waitUntilElementToBeClickable(searchFieldOrStructure).click();
	        common.fieldClear(searchFieldOrStructure, "Cleared the previous searched value");
	    }
	}


	public void verifyValidationInDownloadBukRequest() {
		common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
		String consoleOutputLine0 = outputAreaLines.get(0).getText();
		common.log("Console Output Line 0: " + consoleOutputLine0);
		String validationPassedMessage = "Validation passed: Records are present in all rows with data";
		String validationFailedMessage = "Validation failed: Some rows are missing records in the ObjectNumber column";

		if (consoleOutputLine0.contains(validationPassedMessage)) {
			common.log("Success: Validation passed for all records.");
		} else if (consoleOutputLine0.contains(validationFailedMessage)) {
			String[] parts = consoleOutputLine0.split("Error: Missing data in row ");
			if (parts.length > 1) {
				String missingRows = parts[1].replace(" column", "");
				common.log("Error: Missing data in rows: " + missingRows);
			} else {
				common.log("Error: Validation failed with no specific row information.");
			}
		} else {
			common.log("Warning: Console output did not match expected validation messages.");
		}
	}

	    public void verifyClaimedRequestInAllTasks(String columnName, SoftAssert softAssert) {
	    	WebElement dynamicXPathClaimedByValue = common.waitForElementToBeClickable("//table//tr[2]//td[count(//th[normalize-space()='" + columnName + "']/preceding-sibling::th) + 1]", 30);
	    	String claimedByValue = common.waitUntilElementToBeVisible(dynamicXPathClaimedByValue).getText();
	    	boolean isTextVisible = claimedByValue.contains("AT85 Admin");
	    	System.out.println("isTextVisible " + isTextVisible);
	    	softAssert.assertTrue(isTextVisible, "'AT85 Admin' value should be visible");
	    	common.log("Verified that the Bulk request is claimed and contains 'AT85 Admin'");
	    }

	    public void verifyUnclaimOptionInvisibleInUnclaimedBulkRequest(String columnName, SoftAssert softAssert) {
	    	String dynamicXPathEllipsisicon ="//table//tr[1]//td[count(//th[normalize-space()='"+columnName+"']/preceding-sibling::th) + 1]/ancestor::tr//mat-icon[@fonticon='fa-ellipsis-h']";
	    	common.waitForElementToBeClickable(dynamicXPathEllipsisicon,30);
	    	common.jsClick(dynamicXPathEllipsisicon);
	    	boolean isUnclaimBtnVisible = common.isElementDisplayed(unClaimBulkRequestBtn);  // Custom method to check invisibility
	        softAssert.assertFalse(isUnclaimBtnVisible, "The Unclaim icon should not be visible, but it is.");
	        if (!isUnclaimBtnVisible) {
	            common.log("The Unclaim icon is not visible as expected.");
	        } else {
	            common.log("The Unclaim icon is visible when it should not be.");
	        }
	        common.keyPressUsingActionClass(Keys.ESCAPE);
	    }

	    public void verifyUnclaimOptionVisibleInClaimedBulkRequest(String columnName, SoftAssert softAssert) {
	    	String dynamicXPathEllipsisicon ="//table//tr[2]//td[count(//th[normalize-space()='"+columnName+"']/preceding-sibling::th) + 1]/ancestor::tr//mat-icon[@fonticon='fa-ellipsis-h']";
	    	common.waitForElementToBeClickable(dynamicXPathEllipsisicon,30);
	    	common.jsClick(dynamicXPathEllipsisicon);
	    	boolean isUnclaimBtnVisible = common.isElementDisplayed(unClaimBulkRequestBtn);  // Custom method to check invisibility
	        softAssert.assertTrue(isUnclaimBtnVisible, "The Unclaim icon is not visible");
	        common.log("The Unclaim icon is visible");
	        common.keyPressUsingActionClass(Keys.ESCAPE);
	    }

	public void verifyValidationsInDownloadFilterBulkRequest() {
		common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
		String consoleOutputLine0 = outputAreaLines.get(0).getText();
		String consoleOutputLine1 = outputAreaLines.get(1).getText();
		common.log("Console Output Line 0: " + consoleOutputLine0);
		common.log("Console Output Line 1: " + consoleOutputLine1);
		String validationPassedMessageObjectNumber = "Validation passed: Records are present in all rows of the 'Object Number' column.";
		String validationPassedMessageMaterialType = "Validation passed: Rows have 'ERSA' values in the 'Material Type' column.";
		String validationFailedMessageObjectNumber = "Validation failed: Missing data for the column 'Object Number' in the following rows:";
		String validationFailedMessageMaterialType = "Validation failed: Missing 'ERSA' values for the column 'Material Type' in the following rows are :";

		boolean validationPassed = consoleOutputLine0.contains(validationPassedMessageObjectNumber) &&
				consoleOutputLine1.contains(validationPassedMessageMaterialType);

		boolean validationFailedObjectNumber = consoleOutputLine0.contains(validationFailedMessageObjectNumber) ||
				consoleOutputLine1.contains(validationFailedMessageObjectNumber);
		boolean validationFailedMaterialType = consoleOutputLine0.contains(validationFailedMessageMaterialType) ||
				consoleOutputLine1.contains(validationFailedMessageMaterialType);

		if (validationPassed) {
			common.log("Success: All validation checks passed.");
		} else {
			if (validationFailedObjectNumber) {
				common.log("Error: Missing data for the column 'Object Number'.");
			}
			if (validationFailedMaterialType) {
				common.log("Error: Missing 'ERSA' values for the column 'Material Type'.");
			}
		}
	}

	public void verifyLoaderStateIcon(SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(loadingStateIcon);
		try {
			common.moveToElement(loadingStateIcon);
		} catch (StaleElementReferenceException e) {
			common.log("Stale element caught in element: loadingStateIcon");
			common.moveToElement(loadingStateIcon);
		}
		common.log("Move to the Loading state icon");
		common.waitUntilElementToBeVisible(loadingStateIcon);
		try {
			softAssert.assertEquals(loadingStateIcon.isDisplayed(), true, " Loading State Icon is not visible ");
			common.log(" Loading State Icon is visible ");
		} catch (StaleElementReferenceException e) {
			common.log("Stale element caught in element: loadingStateIcon");
			softAssert.assertEquals(loadingStateIcon.isDisplayed(), true, " Loading State Icon is not visible ");
			common.log(" Loading State Icon is visible ");
		}
	}

	public void enterUserForDelegate(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(selectUserDropdown).sendKeys("automate_at85_admin@yopmail.com");
		common.log("Click on the Select User and entered automate_at85_admin@yopmail.com");
		common.waitUntilElementToBeClickable(AT85AdminDelegate).click();
		common.log("Click on the AT85 Admin");
		common.waitUntilElementToBeClickable(confirmCancelPopup).click();
		common.log("Click on the confirm icon");
		common.waitUntilElementToBeVisible(recordDelegatedSuccessfully);
		softAssert.assertEquals(recordDelegatedSuccessfully.isDisplayed(), true, "The bulk request is not delegated");
		common.log("Bulk request have been sucessfully delegated");
	}

	public void goToTaskFolder() {
		common.waitUntilElementToBeClickable(tasksFolder);
		common.jsClick(tasksFolder);
		common.log("Click on the Task Folder");
	}

	public void confirmCancelBulkRequest(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(cancelTextInput).sendKeys("For Automation Test Scripts");
		common.log("Click on the Text area and enter For Automation Test Scripts");
		try {
			common.waitUntilElementToBeClickable(confirmCancelPopup).click();
			common.log("Click on the Confirm");
		} catch (StaleElementReferenceException e) {
			common.log("Stale Element caught in Cancel button");
			common.pause(10);
			common.waitUntilElementToBeClickable(confirmCancelPopup).click();
			common.log("Click on the Confirm");
		}
		common.waitUntilElementToBeVisible(cancelActionToastMessage);
		softAssert.assertEquals(cancelActionToastMessage.isDisplayed(), true, "The bulk request is not canceled");
		common.log("The Bulk request have been Canceled");
	}

	public void verifyColumnAfterUserFirstLoginInInbox(String[] columnNames, SoftAssert softAssert) {
		for (String columnName : columnNames) {
			WebElement dynamicColumnXpath = common.waitForElementToBeVisible("//div[normalize-space()='" + columnName + "']", 40);
			softAssert.assertEquals(dynamicColumnXpath.isDisplayed(), true, "The " + columnName + " column is not displayed");
			common.log("The " + columnName + " column is displayed");
		}
	}

	public void verifyDueFilter() {
		common.waitUntilElementToBeClickable(dueStaticFilter).click();
		common.log("Clicked on Due");
		common.pause(20);
	}

	public void verifyRequestedBy() {
		common.waitUntilElementToBeClickable(requestedByStaticFilter).click();
		common.log("Clicked on Requested By");
		common.waitUntilElementToBeClickable(searchFilterRequestedBy).sendKeys("AT85 initiator");
		common.log("Clicked on Search filter and enter AT85 Initiator");
		common.waitUntilElementToBeClickable(AT85InitiatorCheckbox).click();
		common.log("Clicked on AT85 Initiator checkbox");
		common.keyPressUsingActionClass(Keys.ESCAPE);
	}

	public void verifyStaticFiltersInInbox(String[] filterNames, SoftAssert softAssert) {
		softAssert.assertEquals(searchBoxInboxMenu.isDisplayed(), true, "The Search box is not displayed");
		common.log("The Search box is displayed");

		for (String filterName : filterNames) {
			WebElement dynamicFilter = common.waitForElementToBeVisible("//span[normalize-space()='" + filterName + "']", 30);
			softAssert.assertEquals(dynamicFilter.isDisplayed(), true, "The " + filterName + " column is not displayed");
			common.log("The " + filterName + " column is displayed");
		}
	}

	public void clickOnSortIcon(String columnName) {
		WebElement dynamicXpathColumnIcon = common.waitForElementToBeVisible("//div[normalize-space()='" + columnName + "']", 30);
		common.moveToElement(dynamicXpathColumnIcon);
		WebElement dynamicXpathSortIcon = common.waitForElementToBeClickable("//div[normalize-space()='" + columnName + "']//div/following-sibling::div/div", 30);
		common.waitUntilElementToBeClickable(dynamicXpathSortIcon);
		common.jsClick(dynamicXpathSortIcon);
	}

	public void verifySortingInAscendingOrderInRecordNumber(SoftAssert softAssert, String firstRecordNumber, String secondRecordNumber) {
		int firstRecordNumeric = Integer.parseInt(firstRecordNumber.replaceAll("\\D", ""));
		int secondRecordNumeric = Integer.parseInt(secondRecordNumber.replaceAll("\\D", ""));
		softAssert.assertTrue(firstRecordNumeric < secondRecordNumeric, "The first record number (" + firstRecordNumber + ") is not smaller than the second record number (" + secondRecordNumber + ")");
		common.log("The first record number:" + firstRecordNumber + " is smaller than the second record number:" + secondRecordNumber);
		common.log("Verified that sorting is working in Ascending order on Record Number column");
	}

	public void verifySortingInDescendingOrderInRecordNumber(SoftAssert softAssert, String firstRecordNumber, String secondRecordNumber) {
		int firstRecordNumeric = Integer.parseInt(firstRecordNumber.replaceAll("\\D", ""));
		int secondRecordNumeric = Integer.parseInt(secondRecordNumber.replaceAll("\\D", ""));
		softAssert.assertTrue(firstRecordNumeric > secondRecordNumeric, "The first record number (" + firstRecordNumber + ") is not bigger than the second record number (" + secondRecordNumber + ")");
		common.log("The first record number:" + firstRecordNumber + " is bigger than the second record number:" + secondRecordNumber);
		common.log("Verified that sorting is working in Descending order on Record Number column");
	}

	public void verifyDatesInAscendingOrder(SoftAssert softAssert, String dateTime1, String dateTime2) {
		LocalDateTime firstDate = parseDateTime(dateTime1);
		LocalDateTime secondDate = parseDateTime(dateTime2);
		softAssert.assertTrue(firstDate.isBefore(secondDate) || firstDate.isEqual(secondDate), "DateTime " + firstDate + " is not before " + secondDate);
		common.log("Verified that " + firstDate + " is before " + secondDate);
		common.log("Verified that sorting is working in Ascending order on Requested On column");
	}

	public void verifyDatesInDescendingOrder(SoftAssert softAssert, String dateTime1, String dateTime2) {
		LocalDateTime firstDate = parseDateTime(dateTime1);
		LocalDateTime secondDate = parseDateTime(dateTime2);
		softAssert.assertTrue(firstDate.isAfter(secondDate) || firstDate.isEqual(secondDate), "DateTime " + firstDate + " is not after " + secondDate);
		common.log("Verified that " + firstDate + " is after " + secondDate);
		common.log("Verified that sorting is working in Descending order on Requested On column");
	}

	private LocalDateTime parseDateTime(String dateTime) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy h:mm:ss a");
		return LocalDateTime.parse(dateTime, formatter);
	}

	public void verifySortingInAscendingOrderInBulkRequestId(SoftAssert softAssert, String firstBulkRequestId, String secondBulkRequestId) {
		long firstBulkReqIdNumeric = Long.parseLong(firstBulkRequestId);
		long secondBulkReqIdNumeric = Long.parseLong(secondBulkRequestId);
		softAssert.assertTrue(firstBulkReqIdNumeric <= secondBulkReqIdNumeric, "The first Bulk Request Id (" + firstBulkRequestId + ") is not smaller than the second Bulk Request Id (" + secondBulkRequestId + ")");
		common.log("The Bulk Request Id:" + firstBulkRequestId + " is smaller than the second Bulk Request Id:" + secondBulkRequestId);
		common.log("Verified that sorting is working in Ascending order on Bulk Request Id column");
	}

	public void verifySortingInDescendingOrderInBulkRequestId(SoftAssert softAssert, String firstBulkRequestId, String secondBulkRequestId) {
		long firstBulkReqIdNumeric = Long.parseLong(firstBulkRequestId);
		long secondBulkReqIdNumeric = Long.parseLong(secondBulkRequestId);
		softAssert.assertTrue(firstBulkReqIdNumeric >= secondBulkReqIdNumeric, "The first Bulk Request Id (" + firstBulkRequestId + ") is not bigger than the second Bulk Request Id (" + secondBulkRequestId + ")");
		common.log("The Bulk Request Id:" + firstBulkRequestId + " is bigger than the second Bulk Request Id:" + secondBulkRequestId);
		common.log("Verified that sorting is working in Descending order on Bulk Request Id column");
	}

	public void verifySortingInAscendingOrderInTotalCount(SoftAssert softAssert, String firstTotalCount, String secondTotalCount) {
		long firstTotalCountNumeric = Long.parseLong(firstTotalCount);
		long secondTotalCountNumeric = Long.parseLong(secondTotalCount);
		softAssert.assertTrue(firstTotalCountNumeric <= secondTotalCountNumeric, "The first Total count (" + firstTotalCount + ") is not smaller than the second Total count (" + secondTotalCount + ")");
		common.log("The Total count:" + firstTotalCount + " is smaller or equal to the Total count:" + secondTotalCount);
		common.log("Verified that sorting is working in Ascending order on Total Count column");
	}

	public void verifySortingInDescendingOrderInTotalCount(SoftAssert softAssert, String firstTotalCount, String secondTotalCount) {
		long firstTotalCountNumeric = Long.parseLong(firstTotalCount);
		long secondTotalCountNumeric = Long.parseLong(secondTotalCount);
		softAssert.assertTrue(firstTotalCountNumeric >= secondTotalCountNumeric, "The Total count (" + firstTotalCount + ") is not bigger than the second Total count (" + secondTotalCount + ")");
		common.log("The Total count:" + firstTotalCount + " is bigger or equal to the second Total count:" + secondTotalCount);
		common.log("Verified that sorting is working in Descending order on Total Count column");
	}

	public void enterUserForReassign(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(searchRolesAndPermission).sendKeys("automate_at85_admin");
		common.log("Click on the AT85 Admin and entered automate_at85_admin");
		common.waitUntilElementToBeClickable(at85AdminForReassign).click();
		common.log("Click on the AT85 Admin");
		common.waitUntilElementToBeClickable(confirmCancelPopup).click();
		common.log("Click on the confirm icon");
		common.waitUntilElementToBeVisible(recordReassignedSuccessfully);
		softAssert.assertEquals(recordReassignedSuccessfully.isDisplayed(), true, "The bulk request is not reassigned");
		common.log("Bulk request have been sucessfully reassigned");
	}

	public void verifyUnclaimedRequestInAllTasks(String columnName, SoftAssert softAssert) {
		WebElement dynamicXPathClaimedByValue = common.waitForElementToBeClickable("//table//tr[1]//td[count(//th[normalize-space()='" + columnName + "']/preceding-sibling::th) + 1]", 30);
		String claimedByValue = common.waitUntilElementToBeVisible(dynamicXPathClaimedByValue).getText();
		boolean isTextVisible = claimedByValue.contains("-");
		System.out.println("isTextVisible " + isTextVisible);
		softAssert.assertTrue(isTextVisible, "'-' value should be visible");
		common.log("Verified that the Bulk request is unclaimed and contains '-'");
	}


	public Map<String, String> verifyRedColorForDueRecords(SoftAssert softAssert, String... columnNames) {
		// Adding pause due to SLA in the flow
		common.pause(600);
		common.refreshPage();
		Map<String, String> columnColors = new HashMap<>();
		for (String columnName : columnNames) {
			try {
				String dynamicColumnXpath = "//table//tr[1]//td[count(//th[normalize-space()='" + columnName + "']/preceding-sibling::th) + 1]";
				WebElement cell = common.waitForElementToBeVisible(dynamicColumnXpath, 25);
				String cellClass = cell.getAttribute("class");
				common.log("Class Attribute for column '" + columnName + "': " + cellClass);

				if (cellClass != null && cellClass.contains("overdue")) {
					common.log("The cell in column '" + columnName + "' is displayed in red.");
					columnColors.put(columnName, "red");
					softAssert.assertTrue(cellClass.contains("overdue"),
							"Expected red color for column '" + columnName + "' but found otherwise.");
				} else {
					common.log("The cell in column '" + columnName + "' is displayed in black.");
					columnColors.put(columnName, "black");
					softAssert.assertTrue(false,
							"Expected black color for column '" + columnName + "' but found otherwise.");
				}
			} catch (Exception e) {
				common.log("An error occurred for column '" + columnName + "': " + e.getMessage());
				columnColors.put(columnName, "unknown");
				softAssert.assertTrue(false,
						"The colour is neither black nor Red '" + columnName + "' due to an exception: " + e.getMessage());
			}
		}
		return columnColors;
	}
}



