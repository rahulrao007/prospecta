package Page;

import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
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


public class TaskFolderVerificationPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	CreationOfParentWithChild creationOfParentWithChild;

	public TaskFolderVerificationPage(WebDriver driver) {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
	}

	public void verifyEmptyStateWithNoPrivilege(SoftAssert softAssert) {
		boolean isEmptyStateMessageVisible = common.findElementBy(nothingToSeeHereMessage, "Check if Nothing to see here message is visible").isDisplayed();
		softAssert.assertTrue(isEmptyStateMessageVisible, "Nothing to see here message should be visible");
	}


	public void verifyFirstWorkspaceWithDisplayDashboardPrivilegeEnabled(SoftAssert softAssert) {
		boolean isFirstWorkspaceVisible = common.findElementBy(firstWorkspace, "Check if First Workspace is visible").isDisplayed();
		softAssert.assertTrue(isFirstWorkspaceVisible, "First Workspace should be visible");
	}

	public void isTaskFolderIsVisible(boolean taskFolderVisibility, SoftAssert softAssert) {

		if (taskFolderVisibility) {
			boolean isElementPresent;
			isElementPresent = common.checkIfElementPresentWithWait(tasksFolder, 10);
			softAssert.assertTrue(isElementPresent, "Element should be present, but it was not found.");
			common.log("Tasks Folder is present");
		} else {
			boolean isElementPresent;
			isElementPresent = common.checkIfElementPresentWithWait(tasksFolder, 10);
			softAssert.assertFalse(isElementPresent, "Element should not be present, but it was found.");
			common.log("Tasks Folder is not present");
		}
	}

	public void verifyDifferentTasksAreVisible(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(tasksFolder).click();
		common.log("Click on the Task Folder");
		common.waitUntilElementToBeClickable(myTasks).click();
		boolean isMyTasksVisible = common.findElement(myTasks).isDisplayed();
		softAssert.assertTrue(isMyTasksVisible, "My Tasks should be visible but is not");
		common.log("Click on My Tasks");
		common.waitUntilElementToBeClickable(inProgressTask).click();
		boolean isInProgressVisible = common.findElement(inProgressTask).isDisplayed();
		softAssert.assertTrue(isInProgressVisible, "In Progress should be visible but is not");
		common.log("Click on In Progress");
		common.waitUntilElementToBeClickable(completedTask).click();
		boolean isCompletedVisible = common.findElement(completedTask).isDisplayed();
		softAssert.assertTrue(isCompletedVisible, "Completed should be visible but is not");
		common.log("Click on Completed");
		common.waitUntilElementToBeClickable(allTasks).click();
		boolean isAllTasksVisible = common.findElement(allTasks).isDisplayed();
		softAssert.assertTrue(isAllTasksVisible, "All Tasks should be visible but is not");
		common.log("Click on All Tasks");
		common.waitUntilElementToBeClickable(inboxTask).click();
		boolean isInboxVisible = common.findElement(inboxTask).isDisplayed();
		softAssert.assertTrue(isInboxVisible, "Inbox should be visible but is not");
		common.log("Click on My Tasks");
	}

	public void verifyDraftedRecord(SoftAssert softAssert) {
		common.waitForElementToBeClickable(draftFilterButton,30).click();
		common.waitForElementToBeVisible(draftRecordInMyTask, 30);
		if (draftRecordInMyTask.isDisplayed()) {
			common.log("DRAFT record is visible in My Tasks.");
		} else {
			common.log("DRAFT record is not visible in My Tasks.");
		}
		softAssert.assertTrue(draftRecordInMyTask.isDisplayed(), "The DRAFT record is not visible in My Tasks.");
	}

	public void verifyClaimRecordsInInbox() {
		common.waitForElementToBeClickable(claim, 30).click();
		common.waitForElementToBeInvisible(ClaimedRecordpopup, 30);
		common.log("User is claim the record");
	}

	public void verifyCancelRecords() {
		common.waitForElementToBeVisible(cancelBtn, 30);
		common.waitForElementToBeClickable(cancelBtn, 30).click();
		common.waitForElementToBeVisible(cancelReasonBox, 30);
		common.waitForElementToBeClickable(cancelReasonBox, 30);
		common.jsClick(cancelReasonBox);
		WebElement reasonBox = common.findElement(cancelReasonBox);

		if (reasonBox.isDisplayed() && reasonBox.isEnabled()) {
			reasonBox.sendKeys("Cancel this record");
			common.log("Record is cancelled");
		} else {
			common.log("Cancel reason box is not interactable");
		}
		common.waitForElementToBeClickable(confirmCancelPopup, 30).click();
		common.waitForElementToBeInvisible(cancelPopup, 30);

	}

	public void clearAllSelectedRecords(SoftAssert softAssert) {
		common.waitForElementToBeVisible(inboxCheckboxForMultiple, 30);
		common.waitForElementToBeClickable(inboxCheckboxForMultiple, 30);
		common.jsClick(inboxCheckboxForMultiple);
		common.log("select all checkbox");
        common.waitForElementToBeClickable(ClearSelectionBttn, 30).click();
		common.log("clear all selected records");
	}

	public void unclaimRecordsfromMyTasks() {
		common.waitForElementToBeClickable(unclaimButtonMyTasks, 30).click();
		common.waitForElementToBeClickable(confirmCancelPopup, 30).click();
		common.waitForElementToBeInvisible(unclaimPopup, 30);
		common.refreshPage();
		common.pause(10);
		common.log("user is unclaimed the record");
	}

	public void delegateRecordsFromMyTasks() {
		common.waitForElementToBeClickable(delegateOption, 30).click();
		common.waitForElementToBeClickable(selectUserDropdown, 30).click();
		common.waitForElementToBeClickable(AT85UserDelegate, 30).click();
		common.waitForElementToBeClickable(rejectionCommentBox, 30).click();
		common.findElement(rejectionCommentBox).sendKeys("delegate this record");
		common.waitForElementToBeClickable(confirmButtonDelegatePopup, 30).click();
		common.waitForElementToBeInvisible(recordDelegatedSuccessfully, 30);
		common.refreshPage();
		common.log("user is delegate the record");


	}
}

