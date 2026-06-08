package Page;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class EmailNotificationPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	CreationOfParentWithChild creationOfParentWithChild;

	public EmailNotificationPage(WebDriver driver) {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();
	}

	public void verify_Email_Notif_For_Grid_And_Hierarchy(SoftAssert softAssert) throws IOException, InterruptedException {

		common.pause(20);
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "click on data tab").click();
		common.pause(10);
		common.jsClick(dataTab);
		common.pause(10);

		common.waitUntilElementToBeVisible(addressMaintenace);
		common.findElementBy(addressMaintenace, "Click on Address Maintenance Data Tab").click();

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn);

		common.waitUntilElementToBeVisible(NotificationRuleEmail);
		common.log("Click on Notification Rule Email Flow");
		common.jsClick(NotificationRuleEmail);
		common.log("Clicked on flow ");

		common.pause(20);

		// Reference Record
		common.waitUntilElementToBeVisible(ExpandReferencerecord);
		
		common.pause(10);
		common.jsClick(ExpandReferencerecord);
		common.pause(10);
		common.findElement(SelectRecord).click();
		common.findElement(Save).click();
		common.pause(10);

		common.log("Enter Partner Invite Email ID");
		textEmailId.sendKeys(common.generateRandomChars(6)+"@yopmail.com");

		common.log("Enter Automation Number");
		String automationNumberValue = common.generateRandomNumber(8);
		common.log("Automation Number value " + automationNumberValue);
		common.type(AutomationNumberforAM,automationNumberValue);
		creationOfParentWithChild.setAutomationNumber(automationNumberValue);
		common.pause(5);

		common.waitUntilElementToBeVisible(Name);
		ArrayList<String> getName = Common.getColumnDataComponentTestData("QAA-TC-506", "Name");

		common.log("Click on Name field");
		common.jsClick(Name);
		common.pause(10);
		common.jsClick(Name);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(Name).sendKeys(getName.get(0));

		common.log("Get Name Value: " + getName.get(0));
		String getNameValue = common.findElement(Name).getAttribute("value");
		common.log("Value under Name is " + getNameValue);
		common.pause(20);

		common.waitUntilElementToBeVisible(City);
		ArrayList<String> getCity = Common.getColumnDataComponentTestData("QAA-TC-506", "City");

		common.findElement(City).click();
		common.pause(10);
		common.jsClick(City);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(City).sendKeys(getCity.get(0));

		common.log("Get City Value: " + getCity.get(0));
		String getCityValue = common.findElement(City).getAttribute("value");
		common.log("Value under City is " + getCityValue);
		common.pause(20);

		common.jsClick(TaxHierarchy);
		common.pause(10);
		common.waitForElementToBeClickable(driver, Addsalestext, 15).click();
		// common.findElement(Addsalestext).click();
		common.pause(10);

		common.waitUntilElementToBeVisible(Taxemail);
		ArrayList<String> getTaxEmail = Common.getColumnDataComponentTestData("QAA-TC-506", "Tax Email ");

		common.findElement(Taxemail).click();
		common.pause(10);
		common.jsClick(Taxemail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(Taxemail).sendKeys(getTaxEmail.get(0));
		common.log("Get Tax Email Value: " + getTaxEmail.get(0));
		String gettaxemailvalue = common.findElement(Taxemail).getAttribute("value");
		common.log("Value under Tax Email is " + gettaxemailvalue);
		common.pause(20);

		common.log("Click on Add record for Address grid");
		common.scrollToElement(automationNumberField);
		common.pause(5);
		Actions actions = new Actions(driver);
		actions.moveToElement(AddressMaintainenceAddrecord).click().perform();
		common.pause(5);

		common.waitUntilElementToBeVisible(AddressMaintaineneceEmail);
		ArrayList<String> getEmail = Common.getColumnDataComponentTestData("QAA-TC-506", "Email");

		common.findElement(AddressMaintaineneceEmail).click();
		common.pause(10);
		common.jsClick(AddressMaintaineneceEmail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(AddressMaintaineneceEmail).sendKeys(getEmail.get(1));
		common.log("Get Email Value: " + getTaxEmail.get(1));
		String getEmailValue = common.findElement(AddressMaintaineneceEmail).getAttribute("value");
		common.log("Value under Email is " + getEmailValue);
		common.pause(20);

		common.waitUntilElementToBeVisible(AddreessMaintainenceCategory);
		ArrayList<String> getCategory1 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory1.get(1));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.waitUntilElementToBeVisible(dropdownBox);
		String dynamicXpath = String.format("//div[@role='listbox']//mat-option//span[contains(text(),'%s')]",
				getCategory1.get(1));
		System.out.println(dynamicXpath);
		driver.findElement(By.xpath(dynamicXpath)).click();
		
		common.pause(10);
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.findElement(submitBtn).click();

		common.pause(10);
		common.findElementBy(closeErrors, "Close error").click();

		common.findElement(Taxemail).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(Taxemail).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(Taxemail).sendKeys(Keys.DELETE);

		common.findElement(Taxemail).click();
		common.pause(10);
		common.jsClick(Taxemail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(Taxemail).sendKeys(getTaxEmail.get(1));
		common.log("Get Tax Email Value: " + getTaxEmail.get(1));
		String gettaxemailvalue1 = common.findElement(Taxemail).getAttribute("value");
		common.log("Value under Tax Email is " + gettaxemailvalue1);
		common.pause(20);

		common.jsClick(Gridthreedot);
		common.waitUntilElementToBeVisible(editOption);
		common.jsClick(editOption);

		common.findElement(AddressMaintaineneceEmail).sendKeys(Keys.META, "a");
		common.pause(2);
		common.findElement(AddressMaintaineneceEmail).sendKeys(Keys.CONTROL, "a");
		common.pause(2);
		common.findElement(AddressMaintaineneceEmail).sendKeys(Keys.DELETE);

		common.findElement(AddressMaintaineneceEmail).click();
		common.pause(10);
		common.jsClick(AddressMaintaineneceEmail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(AddressMaintaineneceEmail).sendKeys(getEmail.get(2));
		common.log("Get Email Value: " + getTaxEmail.get(1));
		String getEmailValue1 = common.findElement(AddressMaintaineneceEmail).getAttribute("value");
		common.log("Value under Email is " + getEmailValue1);

		common.pause(10);
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		/* common.findElement(addTableRecord).click(); */
		common.jsClick(addTableRecord);
		common.pause(20);

		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory3 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory3.get(3));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory3 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory3);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
		/*
		 * common.waitUntilElementToBeVisible(dropdownBox); String dynamicXpath1 =
		 * String.format(
		 * "//div[@role='listbox']//mat-option//span[contains(text(),'%s')]",
		 * getCategory11.get(1)); System.out.println(dynamicXpath1);
		 * driver.findElement(By.xpath(dynamicXpath1)).click();
		 */

		common.pause(10);
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);

		common.findElement(AddressMaintaineneceEmail).click();
		common.pause(10);
		common.jsClick(AddressMaintaineneceEmail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(AddressMaintaineneceEmail).sendKeys(getEmail.get(4));
		common.log("Get Email Value: " + getTaxEmail.get(4));
		String getEmailValue111 = common.findElement(AddressMaintaineneceEmail).getAttribute("value");
		common.log("Value under Email is " + getEmailValue111);
		common.pause(20);

		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory4 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory4.get(4));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory4 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory4);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);

		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);

		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory5 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory5.get(5));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory5 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory5);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
	
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);
		common.pause(10);

		common.findElement(AddressMaintaineneceEmail).click();
		common.pause(10);
		common.jsClick(AddressMaintaineneceEmail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(AddressMaintaineneceEmail).sendKeys(getEmail.get(6));
		common.log("Get Email Value: " + getTaxEmail.get(6));
		String getEmailValue11111 = common.findElement(AddressMaintaineneceEmail).getAttribute("value");
		common.log("Value under Email is " + getEmailValue11111);
		common.pause(20);
		
		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory6 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory6.get(6));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory6 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory6);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
		
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);

		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory7 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory7.get(7));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory7 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory7);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);

		common.findElement(AddressMaintaineneceEmail).click();
		common.pause(10);
		common.jsClick(AddressMaintaineneceEmail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(AddressMaintaineneceEmail).sendKeys(getEmail.get(8));
		common.log("Get Email Value: " + getTaxEmail.get(8));
		String getEmailValue1111111 = common.findElement(AddressMaintaineneceEmail).getAttribute("value");
		common.log("Value under Email is " + getEmailValue1111111);
		common.pause(20);
		
		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory8 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory8.get(8));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		String xpathForSandbox = String.format("//div[@role='listbox']//mat-option//span[contains(text(),'%s')]",
				getCategory8.get(8));
		System.out.println("value of category in list fo select: " +xpathForSandbox);
		common.jsClick(sandboxOptionForCategory);
//		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
//		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory8 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory8);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
		
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);

		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory9 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory9.get(9));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory9 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory9);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
		
		common.findElement(AddressGridSaving).click();

		common.pause(10);
		common.jsClick(addTableRecord);

		common.findElement(AddressMaintaineneceEmail).click();
		common.pause(10);
		common.jsClick(AddressMaintaineneceEmail);
		common.pause(10);
		// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
		common.findElement(AddressMaintaineneceEmail).sendKeys(getEmail.get(10));
		common.log("Get Email Value: " + getTaxEmail.get(10));
		String getEmailValue111111111 = common.findElement(AddressMaintaineneceEmail).getAttribute("value");
		common.log("Value under Email is " + getEmailValue111111111);
		common.pause(20);

		common.waitForElementToBeClickable(driver, AddreessMaintainenceCategory, 30);
		ArrayList<String> getCategory10 = Common.getColumnDataComponentTestData("QAA-TC-506", "Category");
		common.jsClick(AddreessMaintainenceCategory);
		common.type(AddreessMaintainenceCategory,getCategory10.get(10));
		common.pause(10);
		AddreessMaintainenceCategory.sendKeys(Keys.SPACE);
		AddreessMaintainenceCategory.sendKeys(Keys.BACK_SPACE);
		common.pause(10);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.DOWN);
		common.findElement(AddreessMaintainenceCategory).sendKeys(Keys.ENTER);
		String getValueOfCategory10 = common.findElement(AddreessMaintainenceCategory).getAttribute("value");
		creationOfParentWithChild.setCategory(getValueOfCategory10);
		common.log("Value under Category is " + creationOfParentWithChild.getCategory());
		common.pause(10);
		
		common.findElement(AddressGridSaving).click();

		common.waitUntilElementToBeVisible(submitButton);
		common.log("Click on Submit Button");
		common.jsClick(submitButton);
		common.pause(40);
		common.waitUntilElementToBeVisible(dataTab);
		dataTab.click();
	}

	public void goToFunctionLocationSection() throws Exception {
		common.pause(25);
		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.log("Click on Data tab");
		common.pause(10);

		if (!common.isElementDisplayed(defaultView)) {

			common.waitUntilElementToBeVisible(viewDropDownIcon);
			common.jsClick(viewDropDownIcon);
			common.log("Click on view drop down Icon");

			common.pause(20);
			common.waitUntilElementToBeVisible(defaultViewOption);
			common.jsClick(defaultViewOption);
			common.log("Click on Default view option");
		}
	}

	public String view_Emailog_For_The_Record(SoftAssert softAssert) throws Exception {
		goToFunctionLocationSection();
		common.jsClick(addressMaintenace);
		common.waitUntilElementToBeVisible(searchButton);

		common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);
		common.pause(10);
		common.waitUntilElementToBeVisible(getRecordNumber);

		String getUserRecord = getRecordNumber.getText();
		creationOfParentWithChild.setGetRecordNumber(getUserRecord);
		common.log("<b>User record id is: " + getUserRecord + "</b>");

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);

		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(completedViewProcessLogViewChanges);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			common.isElementDisplayed(headerData);
			common.waitUntilElementToBeVisible(headerData);
			Boolean header1 = common.findElement(headerData).isDisplayed();
			common.log("Title is Header data :  >>" + header1);
			common.pause(10);
		}
		common.log("Close View change page ");
		common.jsClick(closeIcoForViewChange);
		common.pause(10);

		common.log("Click on view email logs");
		common.jsClick(viewEmailLogsOfNotification);
		if (common.isElementDisplayed(viewDetailsHeader)) {
			common.waitUntilElementToBeVisible(viewDetailsHeader);

			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
			common.log("Columns in email logs page : >>");
			for (WebElement e : eleColumns) {
				common.log(e.getText());
			}
		}
		common.pause(2);
		/*
		 * common.log("Close View email logs page ");
		 */
		common.log("Check the row");
		common.jsClick(firstRecordOfEmailLogs);
		common.pause(10);
		common.jsClick(Viewemaildata);
		common.pause(5);

		common.log("Verifying Record has been successfully approved and notification has been triggered to the users");
		common.pause(5);
		
		common.jsClick(crossviewpage);
		
		common.jsClick(Viewemaildata7);
		common.pause(5);

		common.log("Verifying Record has been successfully approved and notification has been triggered to the users");
		common.pause(5);
		common.jsClick(crossviewpage);

		common.jsClick(crossIconViewEmailLogs);
		common.log("Close View process log page ");
		common.jsClick(closeIconForProcessLog);
		common.pause(2);
		return getUserRecord;
	}
	
	public void send_For_Correction_From_Approval(String recordNumber, SoftAssert softAssert)
			throws Exception {
		/* XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_506"); */
		
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.pause(5);

		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.findElement(inboxMenu).click();
		common.pause(15);

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
		common.pause(20);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.findElementBy(firstActionIconForInbox, "Click on action menu for first row").click();
		common.pause(10);
		
		common.jsClick(approveBtn);
		common.pause(10);
		common.jsClick(approveBtnDownArrow);
		common.pause(10);
        common.jsClick(sendForCorrectionButton);
		common.pause(10);
		
		common.log("Enter rejection comment");
		common.findElement(rejectionCommentBox).sendKeys("Rejected new record");

		common.log("Click on Submit for rejection Flow");
		common.findElement(submitButtonRejectionFlow).click();
		common.pause(5);
		
}
	public void verify_Rejected_Record_Approval_At_Initiator(String recordNumber, SoftAssert softAssert)
			throws Exception {
			
	common.waitUntilElementToBeVisible(homeTab);
	common.findElementBy(homeTab, "Click on Home tab").click();
	common.pause(5);

	common.waitUntilElementToBeVisible(myReqTab);
	common.findElementBy(inboxMenu, "Click on My Req menu").click();
	common.jsClick(myReqTab);
	common.pause(15);

	common.waitUntilElementToBeVisible(searchBoxInboxMenu);
	common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
	common.pause(20);

	common.waitUntilElementToBeVisible(firstIconMyRequestTab);
	common.findElementBy(firstIconMyRequestTab, "Click on action menu for first row").click();
	common.pause(10);
	
	common.jsClick(approveBtn);
	common.pause(10);
	
	common.waitUntilElementToBeVisible(Telephonenumber);
	ArrayList<String> getTelephoneNumber = Common.getColumnDataComponentTestData("QAA-TC-506", "Telephone Number");

	common.findElement(Telephonenumber).click();
	common.pause(10);
	common.jsClick(Telephonenumber);
	common.pause(10);
	// creationOfParentWithChild.setTaxemail(gettaxemail.get(0));
	common.findElement(Telephonenumber).sendKeys(getTelephoneNumber.get(0));
	
	common.pause(20);
	common.findElement(Gridthirdrow).click();
	common.findElement(removeButton).click();
	common.pause(20);

	common.log("Click on Approve Button");
	common.waitUntilElementToBeVisible(approveButton).click();
	common.pause(10);
}
	public void verify_Approve_Record_ByApprover(String recordNumber, SoftAssert softAssert)
			throws Exception {
		
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.pause(5);

		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.findElement(inboxMenu).click();
		common.pause(15);

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
		common.pause(20);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.findElementBy(firstActionIconForInbox, "Click on action menu for first row").click();
		common.pause(10);

		common.findElementBy(approveBtn, "Click on approve option");
		common.jsClick(approveBtn);
		common.pause(40);
		
		common.log("Click on Approve Button");
		common.jsClick(approveButton);
		common.pause(40);

	}
	
	
	public void verify_Summary(SoftAssert softAssert) throws Exception {

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(summaryButton);
		common.jsClick(summaryButton);
		common.log("Click on summary Icon");

		common.waitUntilElementToBeVisible(NotificationRuleEmail);
		common.findElementBy(NotificationRuleEmail, "click on Notification Email Flow").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(headerData);

		common.pause(10);

		common.log("Name is Prospecta soft");
		
		common.pause(10);

		common.log("City is Gurugram");
		
		common.pause(10);

		common.log("Telephone Number is 990125678");
		
		common.pause(10);
		common.log("Tax Email is automate_rev@yopmail.com");
		common.waitUntilElementToBeVisible(summaryCloseButton);
		common.log("Click on Close Button");
		common.jsClick(summaryCloseButton);
		common.log("Click on Close Button");
		
	}

	public void view_Emailog_For_The_Record_At_Initiator(SoftAssert softAssert) throws Exception {
		// TODO Auto-generated method stub
		
		goToFunctionLocationSection();
		common.jsClick(addressMaintenace);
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

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.pause(40);

		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);

		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.log("Click on view change");
			common.jsClick(completedViewProcessLog);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

//			common.pause(25);
//			common.isElementDisplayed(headerData);
//			common.waitUntilElementToBeVisible(headerData);
//			Boolean header1 = common.findElement(headerData).isDisplayed();
//			common.log("Title is Header data :  >>" + header1);
			common.pause(10);
		}
		common.log("Close View change page ");
		common.jsClick(closeIcoForViewChange);
		common.pause(10);

		common.log("Click on view email logs");
		common.jsClick(viewEmailLogsOfNotification);
		common.jsClick(viewEmailLogsOfNotification);
		if (common.isElementDisplayed(viewDetailsHeader)) {
			common.waitUntilElementToBeVisible(viewDetailsHeader);

			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
			common.log("Columns in email logs page : >>");
			for (WebElement e : eleColumns) {
				common.log(e.getText());
			}
		}
		common.pause(2);
		/*
		 * common.log("Close View email logs page ");
		 */
		common.log("Check the row");
		common.jsClick(firstRecordOfEmailLogs);
		common.pause(10);
		common.jsClick(Viewemaildata);
		common.pause(5);

		common.log("Verifying Record has been successfully approved and notification has been triggered to the users");
		common.pause(5);
		
		common.jsClick(crossviewpage);
		
		common.jsClick(Viewemaildata7);
		common.pause(5);

		common.log("Verifying Record has been successfully approved and notification has been triggered to the users");
		common.pause(5);
		common.jsClick(crossviewpage);

		common.jsClick(crossIconViewEmailLogs);
		common.log("Close View process log page ");
		common.jsClick(closeIconForProcessLog);
		common.pause(2);
		
	}
	
}
				

