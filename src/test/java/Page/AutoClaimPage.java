package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class AutoClaimPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	LoginPage loginPage;
	CreationOfParentWithChild creationOfParentWithChild;
	private String string;

	public AutoClaimPage(WebDriver driver) throws Exception {
		super(driver);
		common = new Common(driver);
		loginPage = new LoginPage(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
		// TODO Auto-generated constructor stub
	}

	public String generateRecord(SoftAssert softAssert) throws Exception {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		
		common.waitUntilElementToBeVisible(materialMaster);
		common.log("Click on Material Master Data Tab");
		common.jsClick(materialMaster);

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn);

		common.pause(30);
		common.waitUntilElementToBeVisible(twoStepFlow);
		common.log("Click on Two_stepFlow");
		common.jsClick(twoStepFlow);

		common.waitUntilElementToBeVisible(automationNumber);
		common.findElement(automationNumber).sendKeys(common.getUniqueNumber_HHmmssddMMyyyy());
		
		String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
		creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
		common.log("Value under Automation Number: " + getValueOfAutomationNumber);
		

		common.waitUntilElementToBeVisible(submitButton);
		common.log("Click on Submit Button");
		common.jsClick(submitButton);
	
		return getValueOfAutomationNumber;

	}
	

	public void verifyTaskFolderAndAutoClaimPopup(String recordNumber, SoftAssert softAssert) throws Exception {

		common.waitUntilElementToBeVisible(homeTab);
		common.jsClick(homeTab);

		common.waitUntilElementToBeVisible(tasksFolder);
		common.jsClick(tasksFolder);

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
		common.pause(20);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);

		common.log("Click on action menu for first row");
		common.jsClick(firstActionIconForInbox);
		common.log("Click on approve");
		common.waitUntilElementToBeVisible(approveBtn);
		
		common.jsClick(approveBtn);
		
		common.waitUntilElementToBeVisible(crossIconForClaimPopup);
		common.jsClick(crossIconForClaimPopup);
		common.waitUntilElementToBeVisible(confirmCancelPopup);
		common.jsClick(confirmCancelPopup);
		common.waitUntilElementToBeVisible(recordAutoClaimedSuccessfully);
		common.log("Record has been auto claimed successfully");

	}

	public void goToMyTaskFolder(String recordNumber, SoftAssert softAssert) throws Exception {

		common.waitUntilElementToBeVisible(myTasks);
		common.jsClick(myTasks);

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
		common.pause(20);

		common.waitUntilElementToBeVisible(threeDotsForMyTasks);

		common.log("Click on action menu for first row");
		common.jsClick(threeDotsForMyTasks);
		common.log("Click on approve");
		common.waitUntilElementToBeVisible(approveBtn);
		
		common.jsClick(approveBtn);
	}

	public String viewProcessLog(SoftAssert softAssert) throws Exception {
		waitForListPageLoad();
		common.waitUntilElementToBeVisible(searchButton);

		common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.waitUntilElementToBeVisible(getRecordNumber);

		String getUserRecord = getRecordNumber.getText();
		creationOfParentWithChild.setGetRecordNumber(getUserRecord);
		common.log("<b>User record id is: " + getUserRecord + "</b>");

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.jsClick(actionIconForFirstValue);
		common.log("Click on first value action icon");

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.jsClick(processLogTitle);

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
	
		}
		return getUserRecord;

	}

	public void waitForListPageLoad() throws Exception {
		common.pause(25);
		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.log("Click on Data tab");

		if (!common.isElementDisplayed(defaultView)) {

			common.waitUntilElementToBeVisible(viewDropDownIcon);
			common.jsClick(viewDropDownIcon);
			common.log("Click on view drop down Icon");

			common.waitUntilElementToBeVisible(defaultViewOption);
			common.jsClick(defaultViewOption);
			common.log("Click on Default view option");
		}
	}
}
