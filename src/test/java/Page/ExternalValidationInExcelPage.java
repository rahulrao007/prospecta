package Page;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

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

public class ExternalValidationInExcelPage extends Locators{

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	Properties prop = new Properties();
	CreationOfParentWithChild creationOfParentWithChild;


	public ExternalValidationInExcelPage(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();

	}

	
	public void verifyErrorMessage_632( SoftAssert softAssert) {
		List<String> defaultList = new ArrayList<>();
		List<String> validationList1 = Arrays.asList("Plant Data is having one or more data issues.",
				"Material Type: Material Type is not ERSA",
	            "Base Unit of Measure: Base Unit of Measure field under Basic Data 1 section in Material Master dataset for the record MT00170957 - Field value not present");

		for (WebElement element : outputAreaLines) {
			defaultList.add(element.getText());
		}

		Collections.sort(validationList1);
		Collections.sort(defaultList);
		common.log(defaultList.toString());
		common.log(validationList1.toString());
		softAssert.assertEquals(defaultList, validationList1);

	}
	
	  public void verifyProcessLogsForEXternalValidationRecord(String recordNumber, SoftAssert softAssert, String role) {

			common.log("Verify process logs.");
			common.pause(20);
			common.waitUntilElementToBeClickable(dataTab);
			common.pause(10);
			common.waitUntilElementToBeClickable(dataTab).click();
			common.pause(10);
			common.waitUntilElementToBeVisible(search).click();
			common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
			common.waitUntilElementToBeVisible(materialMasterOption).click();
			common.waitUntilElementToBeVisible(materialMasterHeader);
			common.refreshPage();
			common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
			common.waitUntilElementToBeVisible(clickID).click();
			common.waitUntilElementToBeVisible(apply).click();
			// improve locator
			common.pause(10);
			common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
			// improve locator
			common.waitUntilElementToBeVisible(viewPLog).click();
			common.waitUntilElementToBeVisible(processLogTitle).click();
			common.pause(20);
			String pLogString = common.waitForElementToBeClickable(processLogTitle, 10).getText();
			softAssert.assertEquals(pLogString.contains(recordNumber), true, "Fetching Record number from Process logs failed due to: " + pLogString + "");

			if (role == "Requestor") {
				String roleNameInitiator = common.waitUntilElementToBeVisible(initiatorRoleInProcessLogs).getText();
				softAssert.assertEquals(roleNameInitiator.contains("Requestor") || roleNameInitiator.contains("Initiator"), true, "Initiator Role Process Logs after submission from Initiator, because I found "+ roleNameInitiator+"");
				String roleStatusInitiator = common.waitUntilElementToBeVisible(completedStatus).getText();
				softAssert.assertEquals(roleStatusInitiator, "COMPLETED");
				String roleNameReviewer = common.waitUntilElementToBeVisible(reviewerRoleInProcessLogs).getText();
				softAssert.assertTrue(roleNameReviewer.contains("Reviewer"), "Reviewer role after submission from Initiator, because I found " + roleNameReviewer);
				String roleStatusReviewer = common.waitUntilElementToBeVisible(readyStatus).getText();
				softAssert.assertEquals(roleStatusReviewer, "READY");
			} else if (role == "Reviewer") {
				String roleNameReviewer = common.waitUntilElementToBeVisible(reviewerRoleInProcessLogs).getText();

				softAssert.assertTrue(roleNameReviewer.contains("Reviewer"), "Reviewer role after submission from Reviewer, because I found " + roleNameReviewer);
				String roleStatusReviewer = common.waitUntilElementToBeVisible(completedStatus).getText();
				softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
				String roleNameApprover = common.waitUntilElementToBeVisible(validateRuleStep).getText();
				softAssert.assertTrue(roleNameApprover.contains("Validate Rule"), "Approver role after submission from Reviewer, because I found " + roleNameApprover);
				String roleStatusApprover = common.waitUntilElementToBeVisible(readyStatus).getText();
				softAssert.assertEquals(roleStatusApprover, "READY");
			} else if (role == "Approver1") {
				String roleNameReviewer = common.waitUntilElementToBeVisible(approver1InProcessLogs).getText();

				softAssert.assertTrue(roleNameReviewer.contains("Approver1"), "Approver role after submission from Approver, because I found " + roleNameReviewer);

				String roleStatusReviewer = common.waitUntilElementToBeVisible(completedStatus).getText();
				softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
			}
			else if(role=="Approver2") {
				String roleNameReviewer = common.waitUntilElementToBeVisible(approver2InProcessLogs).getText();

				softAssert.assertTrue(roleNameReviewer.contains("Approver2"), "Approver role after submission from Approver, because I found " + roleNameReviewer);

				String roleStatusReviewer = common.waitUntilElementToBeVisible(completedStatus).getText();
				softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
				
			}
			common.log("Verified process logs.");
		}
	  
	  public void verifyErrorMessageAtApprover1(SoftAssert softAssert) {
		  
		  common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
			List<String> defaultList = new ArrayList<>();
			List<String> validationList1 = Arrays.asList("Plant Data is having one or more data issues.",
		            "Base Unit of Measure: Base Unit of Measure field under Basic Data 1 section in Material Master dataset for the record",
		            "Volume unit: Volume unit field under Basic Data 1 section in Material Master dataset for the record");

			for (WebElement element : outputAreaLines) {
				defaultList.add(element.getText());
			}

			Collections.sort(validationList1);
			Collections.sort(defaultList);
			common.log(defaultList.toString());
			common.log(validationList1.toString());
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(0)));
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(1)));
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(2)));

		}
	  
	  public void verifyErrorMessageAtApprover2(SoftAssert softAssert) {
		  common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
			List<String> defaultList = new ArrayList<>();
			List<String> validationList1 = Arrays.asList("Plant Data is having one or more data issues.",
		            "Base Unit of Measure: Base Unit of Measure field under Basic Data 1 section in Material Master dataset for the record",
		            "Volume unit: Volume unit field under Basic Data 1 section in Material Master dataset for the record",
		            "Material Type: Material Type is not ERSA");

			for (WebElement element : outputAreaLines) {
				defaultList.add(element.getText());
			}

			Collections.sort(validationList1);
			Collections.sort(defaultList);
			common.log(defaultList.toString());
			common.log(validationList1.toString());
			
			
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(0)));
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(1)));
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(2)));
			softAssert.assertEquals(true,defaultList.get(0).contains(validationList1.get(3)));

		}
	  
	  public void verifyStatusMessageatInitiator(SoftAssert softAssert) {
		  common.waitUntilElementToBeVisible(outputAreaLines.get(0));
			List<String> defaultValuesFromUi_Actual = new ArrayList<>();
			List<String> messageToVerify = Arrays.asList("Plant Data is having one or more data issues.",
		            "Base Unit of Measure: Base Unit of Measure field under Basic Data 1 section in Material Master dataset for the record",
		            "Material Type: Material Type is not ERSA");

			for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
				defaultValuesFromUi_Actual.add(defaultValuesFromOnlineFileExcel_Actual.getText());
			}
			Collections.sort(defaultValuesFromUi_Actual);
			common.log("Output is : " + defaultValuesFromUi_Actual.get(0));
			softAssert.assertEquals(true,defaultValuesFromUi_Actual.get(0).contains(messageToVerify.get(0)));
			softAssert.assertEquals(true,defaultValuesFromUi_Actual.get(0).contains(messageToVerify.get(1)));
			softAssert.assertEquals(true,defaultValuesFromUi_Actual.get(0).contains(messageToVerify.get(2)));
			common.log("Verified status message text.");

		}
	  
	
	

}

