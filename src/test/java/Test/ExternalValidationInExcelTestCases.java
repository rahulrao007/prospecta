package Test;

import java.text.ParseException;
import java.util.List;

import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Common;
import Utils.Enums.UserLoginRole;

import java.io.IOException;
import java.text.ParseException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.ClassTypeExcelFlow;
import Utils.ResourcesForExcelConnect.DaxeExcelConnect;
import Utils.ResourcesForExcelConnect.DescriptionRuleIntegrationExcel;
import Utils.ResourcesForExcelConnect.DynamicClassExcel;
import Utils.ResourcesForExcelConnect.ExternalValidationExcel;
import Utils.ResourcesForExcelConnect.HierarchyRestrictionValidation;
import Utils.ResourcesForExcelConnect.MultilingualDescriptionRule;
import Utils.ResourcesForExcelConnect.StaticClassExcelFlow;

public class ExternalValidationInExcelTestCases extends BasePage {
	
	@Test(groups = {"smoke", "core_regression"})
	@Parameters("env")
	public void verifyExternalValidationRuleInExcel(String env) throws Exception {
		log("Testcase:RecordValidateThroughExternalValidationRule [QAA-TC-777] Test cases");
		SoftAssert softAssert = new SoftAssert();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		// Initiator Step
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("External Validation Excel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		
		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.getScriptForObjectNumberExternalValidationRule(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		
		objectService().onlineExcelConnectPage()
		.writeAndRunScript(ExternalValidationExcel.getScriptForExternalValidationInExcelAtInitiator(), softAssert);
		
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().clickOnOkButton();
		
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ExternalValidationExcel.getStatusMessage("External Validation Form 1", "Message"), softAssert);
		objectService().externalValidationInExcelPage().verifyStatusMessageatInitiator(softAssert);
		
		
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
		.writeAndRunScript(ExternalValidationExcel.enterCorrectValuesAtFirstStep(), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
		.writeAndRunScript(ExternalValidationExcel.getProcessIdAndRecordNoFromSheet("External Validation Form 1"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("Bulk Id of submitted batch: " + bulkId);
		String fuseURL = exlUrl + "_nextLevelInbox";

		
		
 // Reviewer Step
		
		String fuseInbox = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkId), "6", softAssert);

     	objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.getScriptForExternalValidationInExcelAtReviewerStep(), softAssert);
		
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.enterInCorrectValuesAtSecondStep(), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().clickOnOkButton();
		
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.getProcessIdAndRecordNoFromSheet("External Validation Form 2"), softAssert); 

		
			//approver1 step
	
			objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER,softAssert);
			objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkId), "3", softAssert);

	     	objectService().loginPage().goToURL(exlUrl);
			objectService().onlineExcelConnectPage().openOnlineExcel();
			objectService().onlineExcelConnectPage().jumpToLastWindow();
			objectService().onlineExcelConnectPage().uploadDownloadedFile();
			objectService().onlineExcelConnectPage().deleteAllCookies();
			objectService().onlineExcelConnectPage().jumpToLastWindow();
			objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
			objectService().onlineExcelConnectPage().waitForRecordImport();
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.enterClassValueAtApproverSteps(), softAssert);
			objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			objectService().onlineExcelConnectPage().clickOnOkButton();
		
			
			
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(
					ExternalValidationExcel.getStatusMessage("External Validation Form 1", "Message"), softAssert);
			objectService().externalValidationInExcelPage().verifyErrorMessageAtApprover1(softAssert);
			
			
		//	objectService().externalValidationInExcelPage().verifyErrorMessageAtApprover1(softAssert);
			
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.getScriptForExternalValidationInExcelAtApproverStep(), softAssert);
			objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			
			
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.getProcessIdAndRecordNoFromSheet("External Validation Form 1"), softAssert);
			String recordNumber1 = objectService().onlineExcelConnectPage().fetchLastCellNumber();
			log("Record Number: " + recordNumber1);
			
			objectService().onlineExcelConnectPage().goToURL(fuseURL);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER,softAssert);
			objectService().externalValidationInExcelPage().verifyProcessLogsForEXternalValidationRecord(recordNumber1, softAssert, "Approver1"); 
			
			
			//approver 2
		
			objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuseWithTenant("AutoQA", UserLoginRole.EXCELADMIN, "Tenant 01", softAssert);
			objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkId), "3", softAssert);
			//objectService().externalValidationInExcelPage().verifyProcessLogsForEXternalValidationRecord(recordNumber, softAssert, "Approver");
		   // objectService().onlineExcelConnectPage().verifyChangeLog_TC_777(softAssert, "Reviewer");
	     	objectService().loginPage().goToURL(exlUrl); 
			objectService().onlineExcelConnectPage().openOnlineExcel();
			objectService().onlineExcelConnectPage().jumpToLastWindow();
			objectService().onlineExcelConnectPage().uploadDownloadedFile();
			objectService().onlineExcelConnectPage().deleteAllCookies();
			objectService().onlineExcelConnectPage().jumpToLastWindow();
			objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoqa", "nikhil.prospect@yopmail.com", "Welcome#1234", "Tenant 01", softAssert);
			objectService().onlineExcelConnectPage().waitForRecordImport();
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.enterClassValueAtApproverSteps(), softAssert);
			objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			objectService().onlineExcelConnectPage().clickOnOkButton();
		
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(
					ExternalValidationExcel.getStatusMessage("External Validation Form 1", "Message"), softAssert);
			objectService().externalValidationInExcelPage().verifyErrorMessageAtApprover2(softAssert);		
			
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.getScriptForExternalValidationInExcelAtApproverStep(), softAssert);
			objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage()
			.writeAndRunScript(ExternalValidationExcel.getProcessIdAndRecordNoFromSheet("External Validation Form 1"), softAssert);
			
			String recordNumber2 = objectService().onlineExcelConnectPage().fetchLastCellNumber();
			log("Record Number: " + recordNumber2);
	
            objectService().onlineExcelConnectPage().goToURL(fuseURL);
			objectService().onlineExcelConnectPage().SignInOnFuseWithTenant("autoqa", UserLoginRole.EXCELADMIN, "Tenant 01", softAssert);
			objectService().externalValidationInExcelPage().verifyProcessLogsForEXternalValidationRecord(recordNumber2, softAssert, "Approver2");
			softAssert.assertAll();
		
	}

	
}
