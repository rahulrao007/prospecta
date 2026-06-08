package Page;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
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

public class ExcelConnectCRPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	LoginPage loginPage;
	CreationOfParentWithChild creationOfParentWithChild;
	private String string;

	public ExcelConnectCRPage(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		loginPage = new LoginPage(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
		// TODO Auto-generated constructor stub
	}

	public String generateRecordWithOneStep(SoftAssert softAssert) throws Exception {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();

		common.waitUntilElementToBeVisible(materialMaster);
		common.log("Click on Material Master Data Tab");
		common.jsClick(materialMaster);

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn);

		common.waitUntilElementToBeVisible(oneViewFlow1);
		common.log("Click on One View Flow");
		common.jsClick(oneViewFlow1);

		common.waitUntilElementToBeVisible(automationNumber);
		common.findElement(automationNumber).sendKeys(common.getUniqueNumber_HHmmssddMMyyyy());

		String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
		creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
		common.log("Value under Automation Number: " + getValueOfAutomationNumber);

		common.waitForElementToBeClickable(classField, 10);
		ArrayList<String> getclassField = Common.getColumnDataComponentTestData("QAA-TC-560", "Class");
		common.jsClick(classField);
		common.type(classField, getclassField.get(0));
		common.waitUntilElementToBeVisible(classValueSelect);
		common.jsClick(classValueSelect);

		common.waitForElementToBeClickable(classbrand, 10);
		ArrayList<String> getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
		common.jsClick(classbrand);
		common.findElement(classbrand).sendKeys(getclassbrand.get(0));

		common.waitForElementToBeClickable(classmodel, 10);
		ArrayList<String> getclassmode = Common.getColumnDataComponentTestData("QAA-TC-560", "Model");
		common.findElement(classmodel).sendKeys(getclassmode.get(0));
		common.pause(20);

		common.waitUntilElementToBeVisible(submitButton);
		common.log("Click on Submit Button");
		common.jsClick(submitButton);

		return getValueOfAutomationNumber;

	}

	public String editNewlyCreatedRecord() throws Exception {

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
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(edit);
		common.jsClick(edit);
		common.log("Click on Edit Button");

		common.log("Click on Two step Flow");
		common.waitUntilElementToBeVisible(twoStepFlow);
		common.jsClick(twoStepFlow);

		common.waitUntilElementToBeVisible(headerData);

		common.waitUntilElementToBeVisible(sapNumberField);

		String getValueOfSAPNumber = common.findElement(sapNumberField).getAttribute("value");
		common.log("Value under SAP Number: " + getValueOfSAPNumber);

		common.waitUntilElementToBeVisible(uSaveBtn);
		common.log("Click on Save Button");
		common.jsClick(uSaveBtn);

		return getValueOfSAPNumber;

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

	public void verifyStatusMessageatInitiator(SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		List<String> defaultValuesFromUi_Actual = new ArrayList<>();
		List<String> messageToVerify = Arrays.asList("An active change request exists for the record");

		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
			defaultValuesFromUi_Actual.add(defaultValuesFromOnlineFileExcel_Actual.getText());
		}
		Collections.sort(defaultValuesFromUi_Actual);
		common.log("Output is : " + defaultValuesFromUi_Actual.get(0));
		softAssert.assertEquals(true, defaultValuesFromUi_Actual.get(0).contains(messageToVerify.get(0)),
				"message verified");
		common.log("Verified status message text.");
	}

	}



