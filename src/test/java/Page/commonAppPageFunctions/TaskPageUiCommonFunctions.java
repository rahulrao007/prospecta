package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class TaskPageUiCommonFunctions extends Locators {

	Common common;

	public TaskPageUiCommonFunctions(WebDriver driver) {

		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
	}

	public void homeTab() {
		common.waitForElementToBeVisible(homeTab, 100);
		common.waitForElementToBeClickable(homeTab, 60).click();
	}

	public void taskOptions() {
		common.pause(30);
		common.waitForElementToBeVisible(taskoption, 100);
		common.waitForElementToBeClickable(taskoption, 60).click();

	}

	public void inboxTab() {
		common.waitForElementToBeVisible(inboxtab, 100);
		common.waitForElementToBeClickable(inboxtab, 60).click();
	}
//    public void taskSearch() {
//    	common.waitForElementToBeVisible(inboxsearch, 100);
//    	common.findElementBy(inboxsearch, "Searching created record in Inbox: "+creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
//    	common.pause(20);
//    }

	public void inboxThreedot(String recordNumber) {
//    	common.waitForElementToBeVisible(actionIconForFirstValueReviewer, 100);
//    	common.waitForElementToBeClickable(actionIconForFirstValueReviewer, 15).click();

		String dynamicXpathForEllipcisIconOfRecordNum = "//*[text()=' " + recordNumber + " ']/ancestor::td/preceding-sibling::td//*[contains(@icon,'ellipsis')]";
		common.waitForElementToBeVisible(dynamicXpathForEllipcisIconOfRecordNum, 100);
		try {
			common.waitForElementToBeClickable(dynamicXpathForEllipcisIconOfRecordNum, 20).click();
		}
		catch (Exception e) {
			common.jsClick(dynamicXpathForEllipcisIconOfRecordNum);
		}
		

	}

	public void approve() {
		common.pause(30);
		common.waitUntilElementToBeVisible(approveBtn);
		common.log("Approve option available");
		try {
			common.waitForElementToBeClickable(approveBtn, 20).click();
		}
		catch (Exception e) {
			common.jsClick(approveBtn);
		}
		//common.jsClick(Approvebutton);
	}

	public void approveDropdown() {
		common.pause(30);
		common.waitForElementToBeVisible(approveDropDownIcon, 100);
		common.waitForElementToBeClickable(approveDropDownIcon, 15).click();
	}

	public void groupByFilterClick() {
		common.waitForElementToBeVisible(groupBy, 30);
		common.waitForElementToBeClickable(groupBy, 20);
		common.jsClick(groupBy);
	}

	public void dataSetFilterClick() {
		common.waitForElementToBeVisible(groupByFlowDataset, 30);
		common.waitForElementToBeClickable(groupByFlowDataset, 20);
		common.jsClick(groupByFlowDataset);
//    	common.keyPressUsingActionClass(Keys.ESCAPE);
	}

	public void flowFilterClick() {
		common.waitForElementToBeClickable(groupByFlowFilter, 30);
		common.jsClick(groupByFlowFilter);
	}

	public void expandIconOfGroupedRecords(String groupedField) {
		common.waitForElementToBeClickable("//table//*[contains(text(),'" + groupedField + "')]/ancestor::tr//lib-button[contains(@icon,'square')]", 30);
		WebElement dynamicGroupedByFeildExpansionBtn = driver.findElement(By.xpath("//table//*[contains(text(),'" + groupedField + "')]/ancestor::tr//lib-button[contains(@icon,'square')]"));
		common.jsClick(dynamicGroupedByFeildExpansionBtn);
	}

	public void clickOnMyTask() {
		common.waitForElementToBeVisible(clickMyTask, 30);
		common.waitForElementToBeClickable(clickMyTask, 20);
		common.jsClick(clickMyTask);

	}
	

	
	public void selectAllRecordsAfterGroupByFlowOnExpansionWindow() {
		common.waitForElementToBeVisible(selectAllGroupByFlowRecords, 30);
		common.waitForElementToBeClickable(selectAllGroupByFlowRecords, 20);
		common.jsClick(selectAllGroupByFlowRecords);
	}

	public void downloadRecordsOnExpansionWindowForExcel() {
		common.waitForElementToBeVisible(downloadAllRecordsGroupByFlow, 30);
		common.waitForElementToBeClickable(downloadAllRecordsGroupByFlow, 20);
		common.jsClick(downloadAllRecordsGroupByFlow);
	}

	public void approveGroupByFlow() {
		common.waitForElementToBeVisible(approveButtonGroupByFlow, 30);
		common.waitForElementToBeClickable(approveButtonGroupByFlow, 20);
		common.jsClick(approveButtonGroupByFlow);

	}

	public void clickFirstRecordsElipisesIcon() {
		common.waitForElementToBeClickable(ellipsisIconMyTask, 30).click();
	}

	public void clickOptionFromElipisesMenuOfRecord(String optionName) {
		common.waitForElementToBeClickable("//span[normalize-space()='" + optionName + "'] | //button[normalize-space()='" + optionName + "']", 30).click();
	}

	public void saveRecord() {

		common.waitForElementToBeClickable(uSaveBtn, 30).click();
	}

	public void goToDifferentTasksTab(String differentTasksName) {
		common.waitForElementToBeClickable(tasksFolder, 30).click();
		String dynamicTasksTabElement = "//div[(contains(text(),'" + differentTasksName + "'))]";
		WebElement taskTabElement = driver.findElement(By.xpath(dynamicTasksTabElement));
		common.waitForElementToBeClickable(taskTabElement, 40);
		common.jsClick(taskTabElement);
		common.waitForElementToBeClickable(taskTabElement, 40);
		common.jsClick(taskTabElement);
		common.waitForElementToBeClickable(taskTabElement, 40);
		common.jsClick(taskTabElement);
		common.waitForElementToBeInvisible(searchPlaceHolder, 20);
		common.log("Click on " + taskTabElement);
	}

	public void searchCreatedRecordInCurrentTasksTabOnHomePage(String createdRecordNumber) {
		common.waitUntilElementToBeClickable(searchBoxInboxMenu);
		common.jsClick(searchBoxInboxMenu);
		common.findElement(searchBoxInboxMenu).sendKeys(createdRecordNumber);
		common.log("Click on Search and eneter record number: "+createdRecordNumber);



	}

	public void actionInMyTasks(String actionButton) {
		common.waitUntilElementToBeClickable(elipsisIconForBulkActions).click();
		for(int retryCounter=0;retryCounter<15;retryCounter++)
		{
			common.log("retrying clicking on elipisses icon as it did not open it at "+retryCounter+" times.");
			if(common.isDisplayed(menuForElipssisIconOnHomePageRecord)){
				break;
				
			}
			common.pause(10);
			common.waitUntilElementToBeClickable(elipsisIconForBulkActions).click();
		}
		common.log("Click on the elipsis icon");
		String dynamicActionButtonXpath = "//button[contains(normalize-space(),'" + actionButton + "')]";
		common.waitForElementToBeClickable(dynamicActionButtonXpath, 30).click();
		common.log("Click on the " + actionButton);
	}

	public void claimBulkAction(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(claimBulkAction).click();
		common.log("Click on the Claim button");
		common.waitUntilElementToBeVisible(claimBulkActionToastMessage);
		softAssert.assertEquals(claimBulkActionToastMessage.isDisplayed(), true, "The bulk request is not claimed");
		common.log("The bulk request is being claimed");
	}

	public void confirmUnclaimBulkRequest(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(confirmCancelPopup).click();
		common.log("Click on the Confirm");
		common.waitUntilElementToBeVisible(unclaimActionToastMessage);
		softAssert.assertEquals(unclaimActionToastMessage.isDisplayed(), true, "The bulk request is not Unclaimed");
		common.log("The Bulk request have been Unclaimed");
	}

	public void clearParticularFilterOnHomePage(String filterName) {
		//Group by:, Dataset:, Due, Requested On:, Requested By:

		WebElement dynamicFilter = common.waitForElementToBeVisible("//span[normalize-space()='" + filterName + "']", 30);
		common.log("Created Dynamic filter icon " + "//span[normalize-space()='" + filterName + "']");

//    	common.pause(20);
		common.moveToElement(dynamicFilter);
//    	common.pause(10);

		WebElement dynamicFilterCrossButton = common.waitForElementToBeClickable("//span[normalize-space()='" + filterName + "']/ancestor::button/mat-icon", 30);
		common.log("Created Dynamic Filter cross button: " + "//span[normalize-space()='" + filterName + "']/ancestor::button/mat-icon");


		common.waitUntilElementToBeClickable(dynamicFilterCrossButton).click();
		common.log("Move to " + dynamicFilter + " and click on Cross icon");
	}

	public void verifyCanceledBulkRequestInCompletedTab(SoftAssert softAssert, String bulkProcessIdRecievedByInitiator, String differentTasksName) throws InterruptedException {
	    String bulkProcessId = "//div[normalize-space()='" + bulkProcessIdRecievedByInitiator + "']";
	    String hundredTotalCount = "//div[normalize-space()='" + bulkProcessIdRecievedByInitiator + "']/../..//div[normalize-space()='100']";

	    int maxRetries = 20;
	    boolean isVisible = false;

	    for (int i = 0; i < maxRetries; i++) {
	            if (common.isElementDisplayed(bulkProcessId) && common.isElementDisplayed(hundredTotalCount)) {
	                isVisible = true;
	                break; 
	            }
	        common.log("Elements not visible. Refreshing the page...");
	        common.waitUntilElementToBeClickable(completedTaskTab).click();
	        common.pause(10);
	    }

	    softAssert.assertTrue(isVisible, "The Canceled bulk request or total count is not visible");
	    if (isVisible) {
	        common.log("The Canceled Bulk request and total count are visible");
	    } else {
	        common.log("Validation failed after refreshing multiple times");
	    }
	}

	public void selecTopTwoCheckboxFromHomePage() {
		common.waitForElementToBeVisible(inboxCheckbox, 30);
		common.waitForElementToBeClickable(inboxCheckbox, 30);
		common.jsClick(inboxCheckbox);
		common.log("select first checkbox");
		common.waitForElementToBeVisible(inboxCheckbox2, 30);
		common.waitForElementToBeClickable(inboxCheckbox2, 30);
		common.jsClick(inboxCheckbox2);
		common.log("select second checkbox");

	}

	public void verifyLoaderValidationOnHomePage() {
		common.waitForElementToBeVisible(loader, 30);
		common.moveToElement(loader);
		common.waitForElementToBeVisible(loaderVadiationMessage, 30);
		common.jsClick(loader);
		common.refreshPage();
		common.pause(10);
		common.log("user hover on loader so validation is visible");
	}



	public String getValueFromFirstRow(String columnName) {
		WebElement dynamicXPathFirstRecordNumberValue = common.waitForElementToBeClickable("//table//tr[1]//td[count(//th[normalize-space()='" + columnName + "']/preceding-sibling::th) + 1]", 30);
		String firstRecordNumber = common.waitUntilElementToBeVisible(dynamicXPathFirstRecordNumberValue).getText();
		common.log("The first value is " + firstRecordNumber);
		return firstRecordNumber;
	}

	public String getValueFromSecondRow(String columnName) {
		WebElement dynamicXPathSecondRecordNumberValue = common.waitForElementToBeClickable("//table//tr[2]//td[count(//th[normalize-space()='" + columnName + "']/preceding-sibling::th) + 1]", 30);
		String secondRecordNumber = common.waitUntilElementToBeVisible(dynamicXPathSecondRecordNumberValue).getText();
		common.log("The second value is " + secondRecordNumber);
		return secondRecordNumber;
	}

	public void downloadButtonForGroupByFlowWithIdentifiers(String email, String validationText) {
		String dynamicXpath = "//p[contains(normalize-space(text()),'"+email+"')]/ancestor::div//div[contains(normalize-space(text()),'"+validationText+"')]/../..//mat-icon[@data-mat-icon-name='fa-download']";
		common.waitForElementToBeClickable(dynamicXpath, 20);
		common.jsClick(dynamicXpath);
	}


	public void verifyNothingToSeeHereMessage(SoftAssert softAssert){
		WebElement messageElement = common.waitForElementToBeVisible(nothingToSeeMsg, 30);
		String messageText = messageElement.getText().trim();
		common.log("Actual message text: '" + messageText + "'");
		softAssert.assertTrue(messageText.equalsIgnoreCase("Nothing to see here"),
				"The 'Nothing to see here' message is not visible or doesn't match the expected content. Actual: '" + messageText + "'");
	}

	public void verifyRecordPresence(String recordNumber, SoftAssert softAssert) {
		softAssert.assertEquals(common.waitForElementToBeClickable("//*[contains(text(),'" + recordNumber + "')]/ancestor::tr//*[contains(@icon,'ellipsis')]", 30).isDisplayed(),true,"The record is not present : "+recordNumber);
		}

	public void clickOnClearAllFilter() {
		common.waitForElementToBeClickable(ellipsisIconForClearFilter,30).click();
		common.waitForElementToBeClickable(clearAllFilters,30).click();
		common.pause(10);
	}

	public void verifyCreationTypeEventFilter() {
		common.pause(10);
		common.waitForElementToBeVisible(eventFilterButton, 25);
		common.waitForElementToBeClickable(eventFilterButton, 25).click();
		common.waitForElementToBeClickable(eventFilterCreate, 25).click();
	}
	public void verifyChangetypeEventFilter(){
		common.pause(10);
		common.waitForElementToBeVisible(eventFilterButton, 50);
		common.waitForElementToBeClickable(eventFilterButton, 25).click();
		common.waitForElementToBeClickable(eventFilterChange, 25).click();
	}


	public void operationOnRecordFromElipicesIconMenu(String recordNumber,String operationName) {
		for (int counter = 0; counter < 10; counter++) {
			try {
				common.pause(20);

				WebElement ellipsisIconForDynamicRecordNumber=driver.findElement(By.xpath("//*[contains(text(),'"+recordNumber+"')]/ancestor::tr//*[contains(@icon,'ellipsis')]"));
				common.jsClick(ellipsisIconForDynamicRecordNumber);


				//common.waitForElementToBeClickable(edit, 40).click();
				common.waitForElementToBeClickable("//button[contains(text(),'"+operationName+"')]", 40).click();
				break;
			} catch (Exception e) {
				common.log("Attempt " + (counter + 1) + " failed: " + e.getMessage());
			}
		}

	}
		
}



