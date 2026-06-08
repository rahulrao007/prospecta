package Test;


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
import Utils.ResourcesForExcelConnect.HierarchyRestrictionValidation;
import Utils.ResourcesForExcelConnect.MultilingualDescriptionRule;
import Utils.ResourcesForExcelConnect.StaticClassExcelFlow;
import Utils.ResourcesForExcelConnect.UDRExcelConnect;

public class ExcelConnectTestCases extends BasePage {
	@Test(groups = {"smoke", "core_regression"})
	@Parameters("env")
	public void verifyStaticClassInExcel_TC_625(String env) throws Exception {
		log("Testcase:Workflow 1 [QAA-TC-625] Test cases");
		SoftAssert softAssert = new SoftAssert();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		// Initiator Step
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);

		objectService().onlineExcelConnectPage().selectFlow("Static Class Excel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getScriptForStaticClassExcelFlowInitiater_1_625(), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesInMessageBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInMessage(1, softAssert);
		softAssert.assertAll();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getScriptForStaticClassExcelFlowInitiater_2_625(), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesInMessageBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInMessage(2, softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getScriptForStaticClassExcelFlowInitiater_3_625(), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionByIni(), softAssert);
		String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		System.out.println(recordNumberGenerated);
		String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
		System.out.println(bulkProcessIdRecievedByInitiator);
		softAssert.assertAll();

		// Reviewer Step
		String fuseInbox = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator), "7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_625(softAssert, "1");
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
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUserInStaticClassExcelFlow("Requester", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getScriptForStaticClassExcelFlowInReveiwer_1_625(), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionByIni(), softAssert);
		softAssert.assertAll();

		// Approver Step
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator), "7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_625(softAssert, "2");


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
				.writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesFilledByReviewer(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUserInStaticClassExcelFlow("Reviewer", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getScriptForStaticClassExcelFlowInApprover_1(), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionByIni(), softAssert);

		//	objectService().loginPage().goToURL(env);
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_625(softAssert, "3");
//		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
//		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyApprovedRecord_QAA454(recordNumberGenerated, "625", softAssert);
		softAssert.assertAll();


	}

	@Test(groups = {"smoke", "core_regression"})
	@Parameters("env")
	public void verifyDynamicClassInExcel_TC_632(String env) throws Exception {
		log("Testcase:Workflow 1 [QAA-TC-632] Test cases");
		SoftAssert softAssert = new SoftAssert();
		Assertion hardAssert = new Assertion();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("ClassTypeExcel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_1_632(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialClassCell(4),
				softAssert);
		objectService().onlineExcelConnectPage().goToDropDown();
		objectService().onlineExcelConnectPage().valuesReturnedFromDropdownForMulitipleDynamicClass(3);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_2_632(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);
		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValues_632("Requestor");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsInitiator_632("TT", "12345678911", "abc", "",
						"12", "", "'22.01.2024", "NN", "G", "", "NN", "KG", "", ""), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptToVerifyValuesInMessageBox("MATE1"), softAssert);
		objectService().onlineExcelConnectPage().verifyErrorMessage_632(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsInitiator_632(
				"TT", "123", "1", "", "12", "'01", "'22.01.2024", "MM", "G", "", "", "KG", "", ""), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);
		String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		System.out.println(recordNumberGenerated);
		String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
		System.out.println(bulkProcessIdRecievedByInitiator);

		// ReviewerFlow
		String fuseInbox = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator), "7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_632(softAssert, "1");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");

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
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByInitiator_632_610(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_632_610("Initiator", "632", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInNextUser_632_610(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForAttributeAtNextUser(recordNumberGenerated), softAssert);
		objectService().onlineExcelConnectPage().verifyAttributesFilledByUser("Initiator", "632", softAssert);

		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValues_632("Reviewer");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsReviewer_632(
				"456", "12", "'01", "TT", "1", "'22.01.2024", "G", "KG", "", "CM", "", ""), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsReviewer_2_632("'01", "AB"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7", hardAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator), "7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_632(softAssert, "2");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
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
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByInitiator_632_610(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_632_610("Reviewer", "632", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInNextUser_632_610(), softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForAttributeAtNextUser(recordNumberGenerated), softAssert);
		objectService().onlineExcelConnectPage().verifyAttributesFilledByUser("Reviewer", "632", softAssert);

		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValues_632("Approver");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		//	objectService().onlineExcelConnectPage()
		//			.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsApprover_632("123", "12", "'01", "'01", "TT",
		//					"1", "'22.01.2024", "AB", "G", "G", "", "", "M", "", "", ""), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsApprover_1_632(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsApprover_2_632("fuse"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7", softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);

		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_632(softAssert, "3");
		objectService().onlineExcelConnectPage().verifyApprovedRecord_QAA454(recordNumberGenerated, "632", softAssert);
		softAssert.assertAll();

	}

	@Test(groups = {"smoke", "core_regression"})
	@Parameters("env")
	public void verifyMultiDynamicClassInExcel_TC_610(String env) throws Exception {
		log("Testcase:Workflow 1 [QAA-TC-610] Test cases");
		SoftAssert softAssert = new SoftAssert();
		Assertion hardAssert = new Assertion();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn(" autoqa ", UserLoginRole.EXCELINITIATOR, softAssert);

		objectService().onlineExcelConnectPage().selectFlow("ClassTypeExcel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_1_632(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialClassCell(4),
				softAssert);
		objectService().onlineExcelConnectPage().goToDropDown();
		objectService().onlineExcelConnectPage().valuesReturnedFromDropdownForMulitipleDynamicClass(1);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialClassCell(5),
				softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialClassCell(4),
				softAssert);
		objectService().onlineExcelConnectPage().goToDropDown();
		objectService().onlineExcelConnectPage().valuesReturnedFromDropdownForMulitipleDynamicClass(0);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInInitiator_1_610(), softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);
		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValues("Requestor");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ClassTypeExcelFlow.fillValuesInCharacteristics("", "a", "TESTTESTTEST", "12", "13", "14"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptToVerifyValuesInMessageBox("MATE1"), softAssert);
		objectService().onlineExcelConnectPage().verifyErrorMessage_610(1, softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ClassTypeExcelFlow.fillValuesInCharacteristics("3", "12", "TEST", "12", "13", "14"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptToVerifyValuesInMessageBox("MATE1"), softAssert);
		objectService().onlineExcelConnectPage().verifyErrorMessage_610(2, softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ClassTypeExcelFlow.fillValuesInCharacteristics("1", "12", "TEST", "12", "13", "14"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);
		String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		System.out.println(recordNumberGenerated);
		String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
		System.out.println(bulkProcessIdRecievedByInitiator);
		// ReviewerFlow

		String fuseInbox = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator), "7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_610(softAssert, "1");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn(" autoqa ", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByInitiator_632_610(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_632_610("Initiator", "610", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInNextUser_632_610(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForAttributeAtNextUser(recordNumberGenerated), softAssert);
		objectService().onlineExcelConnectPage().verifyAttributesFilledByUser("Initiator", "610", softAssert);

		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValues("Reviewer");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsReviewer2("15", "23"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);

		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator), "7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_610(softAssert, "2");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn(" autoqa ", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByInitiator_632_610(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_632_610("Reviewer", "610", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInNextUser_632_610(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForAttributeAtNextUser(recordNumberGenerated), softAssert);
		objectService().onlineExcelConnectPage().verifyAttributesFilledByUser("Reviewer", "610", softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		softAssert.assertAll();
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ClassTypeExcelFlow.fillValuesInCharacteristicsApprover("26"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesInStatusBox(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);

		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_610(softAssert, "3");
		objectService().onlineExcelConnectPage().verifyApprovedRecord_QAA454(recordNumberGenerated, "610", softAssert);
		softAssert.assertAll();

	}
	
	
	 @Test(groups = {"smoke", "core_regression"})
	    @Parameters("env")
	    public void verifyStaticClassInExcel_TC_161(String env ) throws Exception {
		 log("Testcase:Workflow 1 [QAA-TC-161] Test cases");
		 SoftAssert softAssert = new SoftAssert();
		 String exlUrl = env + "_exl_cnt";
		 objectService().loginPage().goToURL(exlUrl);
		 objectService().loginPage().ofc365_Login();
		 objectService().onlineExcelConnectPage().openOnlineExcel();
		 objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		    objectService().onlineExcelConnectPage().selectFlow("ClassTypeExcel", softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_1_161(),softAssert);
			objectService().onlineExcelConnectPage().openAndFillDescGenWindow_1_165(7);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
		   objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Requester","1",softAssert);
		    objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_2_161(),softAssert);
			objectService().onlineExcelConnectPage().openAndFillDescGenWindow_1_161(7);
		 objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		 objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
		 objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Requester","1",softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert); 
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);   
	        String recordNumberGenerated=objectService().onlineExcelConnectPage().fetchLastCellNumber();
	        System.out.println(recordNumberGenerated);
	        String bulkProcessIdRecievedByInitiator=objectService().onlineExcelConnectPage().fetchBundleId();
	        System.out.println(bulkProcessIdRecievedByInitiator);

    	 String fuseInbox = exlUrl + "_nextLevelInbox";
	        objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);	
		     objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated,softAssert,"Requestor");
	        objectService().onlineExcelConnectPage().verifyChangeLog_TC_161(softAssert,"1");
            softAssert.assertAll();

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
			objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
			objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Requester","1",softAssert);
			objectService().onlineExcelConnectPage().openAndFillDescGenWindow_2_165(7);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert); 
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);  

		 objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		 objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
			  objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
		 objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Reviewer");
		 objectService().onlineExcelConnectPage().verifyChangeLog_TC_161(softAssert, "2");
        softAssert.assertAll();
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
		 objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(), softAssert);
		 objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Reviewer", "1", softAssert);
		 objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		 objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowApprover_161(), softAssert);
		 objectService().onlineExcelConnectPage().openAndFillDescGenWindow_2_161(7);
		 objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		 objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		 objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		 objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(), softAssert);
		 objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		 objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);

		 objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Approver");
		 objectService().onlineExcelConnectPage().verifyChangeLog_TC_161(softAssert, "3");
		 objectService().onlineExcelConnectPage().verifyApprovedRecord_QAA441(recordNumberGenerated, "161", softAssert);

		 softAssert.assertAll();

	 }


	    @Test(groups = {"smoke", "core_regression"})
	    @Parameters("env")
	    public void verifyStaticClassInExcel_TC_165(String env ) throws Exception {
	        log("Testcase:Workflow 1 [QAA-TC-165] Test cases");
	        SoftAssert softAssert = new SoftAssert();
	        String exlUrl = env + "_exl_cnt";
	        objectService().loginPage().goToURL(exlUrl);
	        objectService().loginPage().ofc365_Login();
	        objectService().onlineExcelConnectPage().openOnlineExcel();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
			objectService().onlineExcelConnectPage().selectFlow("ClassTypeExcel", softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_1_161(),softAssert);
	       // description generation
	       objectService().onlineExcelConnectPage().openAndFillDescGenWindow_1_165(7);

		   objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert); 
			objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7",softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);   
	        String recordNumberGenerated=objectService().onlineExcelConnectPage().fetchLastCellNumber();
	        System.out.println(recordNumberGenerated);
	        String bulkProcessIdRecievedByInitiator=objectService().onlineExcelConnectPage().fetchBundleId();
	        System.out.println(bulkProcessIdRecievedByInitiator);
            objectService().onlineExcelConnectPage().deleteAllCookies();
             softAssert.assertAll();

         String fuseInbox = exlUrl + "_nextLevelInbox";
	        objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
			objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
	        objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated,softAssert,"Requestor");
	        objectService().onlineExcelConnectPage().verifyChangeLog_TC_165(softAssert,"1");
			objectService().onlineExcelConnectPage().deleteAllCookies();
            softAssert.assertAll();
	
	        objectService().loginPage().goToURL(exlUrl);
	        objectService().onlineExcelConnectPage().openOnlineExcel();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().uploadDownloadedFile();
	        objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
	        objectService().onlineExcelConnectPage().waitForRecordImport();
			// verify values filled by initiator
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
	       objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Requester","1",softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowInitiater_2_161(),softAssert);
	        objectService().onlineExcelConnectPage().openAndFillDescGenWindow_2_165(7);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert); 
			objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7",softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
	       objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
			objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);

			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated,softAssert,"Reviewer");
	        objectService().onlineExcelConnectPage().verifyChangeLog_TC_165(softAssert,"2");
			softAssert.assertAll();
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().loginPage().goToURL(exlUrl);
	        objectService().onlineExcelConnectPage().openOnlineExcel();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().uploadDownloadedFile();
	        objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
	        objectService().onlineExcelConnectPage().waitForRecordImport();
			// verify values filled by reviewer
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	       objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
	        objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Reviewer","1",softAssert);
	       objectService().onlineExcelConnectPage().sendForCorrection(7,"initiator",softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();

	        objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		    objectService().onlineExcelConnectPage().goToMyRequest();
			objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
	        objectService().onlineExcelConnectPage().verifyProcessLogsWithRejection(recordNumberGenerated,softAssert,"Approver");
           softAssert.assertAll();
	     //  No change log for rejection step
			objectService().onlineExcelConnectPage().deleteAllCookies();
	       objectService().loginPage().goToURL(exlUrl);
	       objectService().onlineExcelConnectPage().openOnlineExcel();
	       objectService().onlineExcelConnectPage().jumpToLastWindow();
	       objectService().onlineExcelConnectPage().uploadDownloadedFile();
	       objectService().onlineExcelConnectPage().deleteAllCookies();
	       objectService().onlineExcelConnectPage().jumpToLastWindow();
	       objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
	       objectService().onlineExcelConnectPage().waitForRecordImport();
		   objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		   objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
		   objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Approver","1",softAssert);
	       objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	       objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForClassTypeExelFlowIni2_165(), softAssert);
	        objectService().onlineExcelConnectPage().openAndFillDescGenWindow_3_165(7);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7",softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);
	        String bulkProcessIdRecievedByInitiator2 =objectService().onlineExcelConnectPage().fetchBundleId();
			System.out.println(bulkProcessIdRecievedByInitiator2);
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
	        objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated,softAssert,"Requestor");
	        objectService().onlineExcelConnectPage().verifyChangeLog_TC_165(softAssert,"4");
              softAssert.assertAll();
			objectService().onlineExcelConnectPage().deleteAllCookies();
			objectService().loginPage().goToURL(exlUrl);
	        objectService().onlineExcelConnectPage().openOnlineExcel();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().uploadDownloadedFile();
	        objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
	        objectService().onlineExcelConnectPage().waitForRecordImport();
	       // verigy values filled by initiator
	       objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
           objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Requester","2",softAssert);
		   objectService().onlineExcelConnectPage().openAndFillDescGenWindow_4_165(7);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7",softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
			objectService().onlineExcelConnectPage()
					.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);

			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated,softAssert,"Reviewer");
		    objectService().onlineExcelConnectPage().verifyChangeLog_TC_165(softAssert,"5");
			softAssert.assertAll();
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().loginPage().goToURL(exlUrl);
	        objectService().onlineExcelConnectPage().openOnlineExcel();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().uploadDownloadedFile();
	        objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
	        objectService().onlineExcelConnectPage().waitForRecordImport();
	       // verify values filled by reviewer
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForVerifyingValuesFilledByUser_165(),softAssert);
			objectService().onlineExcelConnectPage().verifyValuesFilledByUser_165("Reviewer","2",softAssert);
	        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
			objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("7",softAssert);
	        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
	        objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().goToURL(fuseInbox);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);	       
			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated,softAssert,"Approver");
			softAssert.assertAll();    
	        objectService().onlineExcelConnectPage().verifyApprovedRecord_QAA441(recordNumberGenerated,"165", softAssert);
	      
			softAssert.assertAll();
	        
	      
	        
	    }
		
	    
	    @Test
	    @Parameters("env")
	    public void to_Verify_DAXE(String env) throws ParseException, InterruptedException, IOException{
	    	log("Testcase:Verify Daxe Validations [QAA-TC-604] Test cases");
	    	SoftAssert softAssert = new SoftAssert();
			String exlUrl = env + "_exl_cnt";
			objectService().loginPage().goToURL(exlUrl);
			objectService().loginPage().ofc365_Login();
			objectService().onlineExcelConnectPage().openOnlineExcel();
			objectService().onlineExcelConnectPage().jumpToWindow(1);
			objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELINITIATOR,
					softAssert);
			objectService().onlineExcelConnectPage().selectFlow("Daxe Validation Excel", softAssert);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(DaxeExcelConnect.getScriptForDaxeValidationExcelFlow(), softAssert);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(DaxeExcelConnect.setScriptForSettingWrongValuesInOnlineExcel(), softAssert);
			objectService().onlineExcelConnectPage().daxe_Validation_Initiator_Level(softAssert);
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(DaxeExcelConnect.getBundleIdAfterSubmissionByIni(), softAssert);
			String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
//			String recordNumber = "MM00045889";
			log("Record Number: " + recordNumber);
			String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
//			String bulkId = "83118454";
			log("Bulk Id of submitted batch: " + bulkId);
			String fuseURL = exlUrl + "_nextLevelInbox";
			objectService().onlineExcelConnectPage().goToURL(fuseURL);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Requestor");
			objectService().onlineExcelConnectPage().verify_Initiator_Changes_TC_604(softAssert);
			objectService().onlineExcelConnectPage().deleteCookie("authorization");
			objectService().onlineExcelConnectPage().deleteAllCookies();
			objectService().loginPage().goToURL(fuseURL);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
			objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_604(bulkId, softAssert);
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
			objectService().onlineExcelConnectPage().writeAndRunScript(DaxeExcelConnect.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
			objectService().onlineExcelConnectPage().daxe_Validation_Validate_Data_Filled_By_Initiator(softAssert);
			objectService().onlineExcelConnectPage().daxe_Validation_Reviwer_Step(softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
			objectService().onlineExcelConnectPage().goToURL(fuseURL);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Reviewer");
			objectService().onlineExcelConnectPage().verify_Reviewer_Changes_TC_604(softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().goToURL(fuseURL);
	        objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
	        objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_604(String.valueOf(bulkId),softAssert);
	        objectService().loginPage().goToURL(exlUrl);
	        objectService().onlineExcelConnectPage().openOnlineExcel();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().uploadDownloadedFile();
	        objectService().onlineExcelConnectPage().jumpToLastWindow();
	        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
			objectService().onlineExcelConnectPage().waitForRecordImport();
			objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
			objectService().onlineExcelConnectPage().writeAndRunScript(DaxeExcelConnect.getScriptForVerifyingValuesFilledByReviewer(), softAssert);
			objectService().onlineExcelConnectPage().daxe_Validation_Validate_Data_Filled_By_Reviewer(true,softAssert);
			objectService().onlineExcelConnectPage().daxe_Validation_Approver_Step(softAssert);
			objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("10", softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
			objectService().onlineExcelConnectPage().goToURL(fuseURL);
			objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
			objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Approver");
			objectService().onlineExcelConnectPage().verify_Approver_Changes_TC_604(softAssert);
			objectService().onlineExcelConnectPage().deleteAllCookies();
	        objectService().onlineExcelConnectPage().goToURL(fuseURL);
	        objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
	        objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Daxe Validation Excel");
	        objectService().onlineExcelConnectPage().daxe_Validation_Verify_System_Record(recordNumber, softAssert);
	        objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Daxe Validation Excel");
	        softAssert.assertAll();
	    }
	    

	@Test
	@Parameters("env")
	public void to_Verify_UDR(String env) throws InterruptedException, ParseException, IOException {
		log("Testcase:Workflow 1 [QAA-TC-591] Test cases");
		SoftAssert softAssert = new SoftAssert();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Sequential flow Excel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(UDRExcelConnect.getScriptForSequentialFlow(),
				softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(UDRExcelConnect.setScriptForSettingWrongValuesInOnlineExcel(), softAssert);
		objectService().onlineExcelConnectPage().udr_Validation_Initiator_Level_TC_605(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(UDRExcelConnect.getBundleIdAfterSubmissionByIni(),
				softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
//			String recordNumber = "MM00045491";
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
//			String bulkId = "33463289";
		log("Bulk Id of submitted batch: " + bulkId);
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_ChangeLog_Initiator_TC_605(softAssert);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_605(bulkId, softAssert);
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
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(UDRExcelConnect.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Reviewer_TC_605(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().update_And_Add_Data_At_Reviewer_Step_TC_605(softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_ChangeLog_Reviewer_TC_605(softAssert);
		log("Bundle Id after submission on Reviewer : " + bulkId);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_605(String.valueOf(bulkId),
				softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(UDRExcelConnect.getScriptForVerifyingValuesFilledByReviewer(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Approver_TC_605(false, softAssert);
//			Rejection Process begin
		objectService().onlineExcelConnectPage().sendForCorrection(10, "Reviewer", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().goToMyRequestsAndDownloadRejectedRecord();
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_605(bulkId, softAssert);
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
//			Checking No Data Loss after Rejection - Currently at Reviewer
		objectService().onlineExcelConnectPage().writeAndRunScript(
				UDRExcelConnect.getScriptForVerifyingValuesFilledByReviewerAfterRejection(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Reviewer_After_Rejection_TC_605(softAssert);
		objectService().onlineExcelConnectPage().change_And_Submit_Rejected_Records_TC_605(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_Change_Logs_For_Approved_Rejected_Records_TC_605(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_605(bulkId, softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(UDRExcelConnect.getScriptForVerifyingValuesFilledByReviewer(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Approver_TC_605(true, softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().update_And_Add_Data_At_Approver_TC_605(softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("10", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_ChangeLog_Approver_TC_605(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Sequential flow Excel");
		objectService().onlineExcelConnectPage().verify_UDR_Approved_Record_TC_605(recordNumber, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Sequential flow Excel");
		softAssert.assertAll();
	}

	@Test(groups = {"smoke", "core_regression"})
	@Parameters("env")
	public void verifyCopyWithRejectionInDynamicClassInExcel_771(String env ) throws Exception {
		log("Testcase:QAA-TC-771");
		SoftAssert softAssert = new SoftAssert();

		//Go to online excel
		log("Go to online excel");
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Dynamic Class Excel", softAssert);
//////		objectService().onlineExcelConnectPage().clickImportData(softAssert);
//////		objectService().onlineExcelConnectPage().applyExcelAutomationFilter(softAssert);
		objectService().onlineExcelConnectPage().importExistingRecordsUsingDownloadAsCopy();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getScriptToVerifyValuesFilledByUser(),softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.switchToMaterialclassSheet(),softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getScriptForAttributeAtNextUser("CLAS00084"),softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getAttributesValues(),softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		String recordNumber = "CLAS00084";
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptToVerifyValuesInMessageBox(recordNumber),softAssert);
		objectService().onlineExcelConnectPage().verifyErrorMessage_771(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getAttributesValues_1(),softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getBundleIdAfterSubmissionByIni(),
				softAssert);
		String recordNumberGenerated1 = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		String recordNumberGenerated = recordNumberGenerated1.replace(" ","");
		log("Generated bulk process record id: "+recordNumberGenerated);
		String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
		log("Bulk Process ID received by reviewer: "+bulkProcessIdRecievedByInitiator);
////
//////		//Go to reviewer side on UI
		log("Go to reviewer side on UI");
		String fuseInbox = exlUrl + "_nextLevelInbox";
//		String recordNumberGenerated = "MM00055195";
//		String bulkProcessIdRecievedByInitiator = "61323304";
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_771(softAssert, "1");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
////
//////		//Go to online Excel
		log("Go to online Excel ");
		objectService().loginPage().goToURL(exlUrl);
//////		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(DynamicClassExcel.getScriptToVerifyValuesFilledByUser(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_771("Initiator","771",softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),
				softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.getScriptForAttributeAtNextUser(recordNumberGenerated), softAssert);
////////		objectService().onlineExcelConnectPage().verifyAttributesFilledByUser_771("Initiator", "771",softAssert);

		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValues_771("Reviewer");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getAttributesValues_2(),softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledInStatus(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);

		//Go to the approver side on UI
		log("Go to the approver side on UI");
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_771(softAssert, "2");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");

		//Go to the online excel
		log("Go to the online excel");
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
				.writeAndRunScript(DynamicClassExcel.getScriptToVerifyValuesFilledByUser(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_771("Initiator","771",softAssert);
			objectService().onlineExcelConnectPage().sendForCorrection(7,"initiator",softAssert);

		//Go to the Initiator side on UI
		log("Go to the Initiator side on UI");
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().goToMyRequest();
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(bulkProcessIdRecievedByInitiator,"7", softAssert);
		objectService().onlineExcelConnectPage().approveFromMyRequest(recordNumberGenerated);
		objectService().onlineExcelConnectPage().verifyProcessLogs( recordNumberGenerated, softAssert,"Approver");

		//Go to online excel
		log("Go to online excel");
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);

		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(DynamicClassExcel.getScriptToVerifyValuesFilledByUser(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_771("Initiator","771",softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialClassCell(4),
				softAssert);
		objectService().onlineExcelConnectPage().goToDropDown();
		objectService().onlineExcelConnectPage().valuesReturnedFromDropdownForMulitipleDynamicClass_771(1);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getScriptForMaterialClass(),softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),softAssert);
		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValuesRejection_771("Requestor");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getAttributesValues_3(),softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		//Go to the reviewer side on UI
		log("Go to the reviewer side on UI");
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_771(softAssert, "1");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");

//		//Go to online excel
		log("Go to online excel");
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
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(DynamicClassExcel.getScriptToVerifyValuesFilledByUser(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_771("Initiator","771",softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.switchToMaterialclassSheet(),softAssert);
////		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValuesRejection_771("Reviewer");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getAttributesValues_4(),softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().approveRecordFromReviewer(recordNumberGenerated, softAssert, "Reviewer");

//		//Go to the Approver side on UI
		log("Go to the Approver side on UI");
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdRecievedByInitiator),"7", softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_771(softAssert, "1");
		objectService().onlineExcelConnectPage().deleteCookie("authorization");

//		//Go to online excel
		log("Go to online excel");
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
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(DynamicClassExcel.getScriptToVerifyValuesFilledByUser(), softAssert);
		objectService().onlineExcelConnectPage().verifyValuesFilledByUser_771("Initiator","771",softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.switchToMaterialclassSheet(),softAssert);
//		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValuesRejection_771("Reviewer");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getScriptForDynamicExelFlowHeaderFields_771(),softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ClassTypeExcelFlow.switchToMaterialclassSheet(),softAssert);
//		objectService().onlineExcelConnectPage().goToMaterialSheetAndFillValuesRejection_771("Reviewer");
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DynamicClassExcel.getAttributesValues_5(),softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().approveRecordFromReviewer(recordNumberGenerated, softAssert, "Approver");

		//Go to initiator side on UI
		log("Go to initiator side on UI");
		objectService().onlineExcelConnectPage().goToURL(fuseInbox);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumberGenerated, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verifyChangeLog_TC_771(softAssert, "1");
		objectService().onlineExcelConnectPage().verifyApprovedRecord_QAA508(recordNumberGenerated,"771",softAssert);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");

	}
	
	@Test
    @Parameters("env")
    public void toVerifyDescriptionRuleWithIntegration(String env) throws ParseException, InterruptedException {
    	log("Testcase:Business Rule in Excel [QAA-TC-162] Test cases");
		SoftAssert softAssert = new SoftAssert();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELINITIATOR,
				softAssert);
		objectService().onlineExcelConnectPage().selectFlow("DescriptionRuleIntegration Excel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(DescriptionRuleIntegrationExcel.getScriptForDescriptionRuleIntegrationExcel(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DescriptionRuleIntegrationExcel.setScriptForSettingMandatoryValuesInOnlineExcel(), softAssert);
		objectService().onlineExcelConnectPage().switchToMDOFrame();
		String[] valuesToBeFilled = {"ICONIC", "FIZZ"};
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow_TC_162(3, valuesToBeFilled);
		objectService().onlineExcelConnectPage().justValidateAndSubmit();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(DescriptionRuleIntegrationExcel.getBundleIdAfterSubmissionByIni(), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
//		String recordNumber = "MM00049337";
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
//		String bulkId = "48703592";
		log("Bulk Id of submitted batch: " + bulkId);
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogsWithIntegration(recordNumber, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_Changes_Initiator_TC_162(softAssert);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_162(bulkId, softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().verify_Data_From_Previous_Step_TC_162(1, softAssert);
		objectService().onlineExcelConnectPage().switchToMDOFrame();
		String[] valuesToBeFilled2 = {"TEST", "BUZZ"};
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow_TC_162(3, valuesToBeFilled2);
		objectService().onlineExcelConnectPage().justValidateAndSubmit();
		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogsWithIntegration(recordNumber, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_Changes_Reviewer_TC_162(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
        objectService().onlineExcelConnectPage().goToURL(fuseURL);
        objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
        objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_162(String.valueOf(bulkId),softAssert);
        objectService().loginPage().goToURL(exlUrl);
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().uploadDownloadedFile();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().verify_Data_From_Previous_Step_TC_162(2, softAssert);
		objectService().onlineExcelConnectPage().switchToMDOFrame();
		String[] valuesToBeFilled3 = {"LIST", "RING"};
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow_TC_162(3, valuesToBeFilled3);
		objectService().onlineExcelConnectPage().justValidateAndSubmit();
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("3", softAssert);
		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogsWithIntegration(recordNumber, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_Changes_Approver_TC_162(softAssert);
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("DescriptionRuleIntegration Excel");
		objectService().onlineExcelConnectPage().verify_Record_Summary_TC_162(recordNumber, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("DescriptionRuleIntegration Excel");
		softAssert.assertAll();
    }
	
	@Test
    @Parameters("env")
    public void to_Verify_Multilingual_Description_Rule_With_Excel(String env) throws ParseException, InterruptedException, IOException {
    	log("Testcase:Multilingual Description Rule with Excel [QAA-TC-166] Test cases");
		SoftAssert softAssert = new SoftAssert();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELINITIATOR,
				softAssert);
		objectService().onlineExcelConnectPage().selectFlow("ClassTypeExcel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(MultilingualDescriptionRule.getScriptForClassTypeExcel(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(MultilingualDescriptionRule.setScriptForSettingWrongValuesInOnlineExcel(), softAssert);
		objectService().onlineExcelConnectPage().switchToMdo();
		String[] valuesToBeFilled = {"TEST", "12"};
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow2_TC_166(10, valuesToBeFilled);
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow5_TC_166(10, valuesToBeFilled);
		objectService().onlineExcelConnectPage().switchToMdo();
		objectService().onlineExcelConnectPage().justValidateAndSubmit();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(MultilingualDescriptionRule.getBundleIdAfterSubmissionByIni(), softAssert);
//		String recordNumber = "MM00044958";
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
//		String bulkId = "63878034";
		log("Bulk Id of submitted batch: " + bulkId);
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().validate_After_Initiator_TC_166(softAssert);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_166(bulkId, softAssert);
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
		objectService().onlineExcelConnectPage().writeAndRunScript(MultilingualDescriptionRule.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_Filled_TC_166(softAssert);
		objectService().onlineExcelConnectPage().switchToMdo();
		String[] valueToBeFilledRev = {"TEST2", "14"};
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow2_TC_166(10, valueToBeFilledRev);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().validate_After_Reviewer_TC_166(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
        objectService().onlineExcelConnectPage().goToURL(fuseURL);
        objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
        objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel_TC_166(String.valueOf(bulkId),softAssert);
        objectService().loginPage().goToURL(exlUrl);
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().uploadDownloadedFile();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(MultilingualDescriptionRule.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_Filled_TC_166(softAssert);
		objectService().onlineExcelConnectPage().switchToMdo();
		String[] valueToBeFilledApp = {"TEST3", "15"};
		objectService().onlineExcelConnectPage().openAndFillDescGenWindow2_TC_166(10, valueToBeFilledApp);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumber, softAssert, "Approver");
		objectService().onlineExcelConnectPage().validate_After_Approver_TC_166(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
        objectService().onlineExcelConnectPage().goToURL(fuseURL);
        objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
        objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Class type excel");
        objectService().onlineExcelConnectPage().verify_Approved_Record_TC_166(recordNumber, softAssert);
        objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Class type excel");
		softAssert.assertAll();
    }
	
	@Test
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Least_One_Initiator_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-728] Hirarchy8 _ InitiatorStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		String automationNumber = objectService().onlineExcelConnectPage()
				.copy_Record_From_Existing_Record("MM00048680", softAssert);
		objectService().onlineExcelConnectPage().loop_For_Copy_Records(automationNumber, 5);

		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Hierarchy8 Excel", softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applyFiltering_On_Import(softAssert, automationNumber);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_Validations_For_Plant_Valuation_Storage_For_TC728(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForSettingWrongValuesInOnlineExcel("11"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage()
				.verify_Validations_After_The_Updating_Values_In_Existing_Hiearchies_TC728(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForSettingWrongValuesInOnlineExcel(""), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation.setScriptForExtendingHirarchies_For_Differ_Plants(5, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation
						.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(5),
						softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Next_Five_Records_Selecting_PlantA002(5),
				softAssert);

		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : UPDATED", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getBundleIdAfterSubmissionByIni("Creation INI Hvys", "4"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("bulkId: " + bulkId);

		objectService().onlineExcelConnectPage().setValueInExcelSheet(bulkId, "Component_Testdata.xlsx", "QAA_TC_728",
				"bulkId", 1);
		objectService().onlineExcelConnectPage().setValueInExcelSheet(recordNumber, "Component_Testdata.xlsx",
				"QAA_TC_728", "recordNumber", 1);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
		softAssert.assertAll();

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Least_One_Initiator_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Least_One_Reviewer_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-728] Hirarchy8 _ ReviewerStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";

		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_728", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_728", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);

		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);

		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel(bulkProcessIdFetechedFromExcel,
				"5", softAssert);

		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_ChangeLog_Initiator_TC_728(softAssert);

		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Reviewer_TC_728(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForReviewer_TC_728_fillAllExtendedHirarchies(10), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
		softAssert.assertAll();

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Least_One_Reviewer_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Least_One_Approver_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-728] Hirarchy8 _ ApproverStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_728", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_728", "recordNumber", 1);
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_ChangeLog_Reviewer_TC_728(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdFetechedFromExcel), "5", softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.setScriptForInitiatior_fillAllExtendedHirarchies_Records_Selecting_PlantA004(5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "M4:M8", "'00100"), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_Approver_ChangeLog_On_Initiator_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy8 Excel");
		objectService().onlineExcelConnectPage().verify_Data_At_Summary_Steps_TC_728(recordNumFetechedFromExcel,
				softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy8 Excel");
		softAssert.assertAll();

	}
	
	@Test
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Most_One_Initiator_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-729] Hirarchy9 _ InitiatorStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		String automationNumber = objectService().onlineExcelConnectPage()
				.copy_Record_From_Existing_Record("MM00048680", softAssert);
		objectService().onlineExcelConnectPage().loop_For_Copy_Records(automationNumber, 5);

		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Hierarchy9 Excel", softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applyFiltering_On_Import(softAssert, automationNumber);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation.setScriptForExtendingHirarchies_For_Differ_Plants(5, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation
						.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(5),
						softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Next_Five_Records_Selecting_PlantA002(5),
				softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_Validations_For_Plant_Valuation_Storage_For_TC729(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		// deleted script put it here
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : UPDATED", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getBundleIdAfterSubmissionByIni("Creation INI Hvys", "4"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("bulkId: " + bulkId);

		objectService().onlineExcelConnectPage().setValueInExcelSheet(bulkId, "Component_Testdata.xlsx", "QAA_TC_729",
				"bulkId", 1);
		objectService().onlineExcelConnectPage().setValueInExcelSheet(recordNumber, "Component_Testdata.xlsx",
				"QAA_TC_729", "recordNumber", 1);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Most_One_Initiator_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Most_One_Reviewer_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-729] Hirarchy9 _ ReviewerStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_729", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_729", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);

		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel(bulkProcessIdFetechedFromExcel,
				"5", softAssert);

		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_Initiator_Changelog_On_Reviewer_Step(softAssert);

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
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Reviewer_TC_729(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForReviewer_TC_729_fillAllExtendedHirarchiesOnReviewer(5), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Most_One_Reviewer_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_At_Most_One_Approver_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-729] Hirarchy9 _ ApproverStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_729", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_729", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_Reviewer_ChangeLog_On_Approver_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdFetechedFromExcel), "5", softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "M4:M8", "'00100"), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_Approver_ChangeLog_On_Initiator_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy9 Excel");
		objectService().onlineExcelConnectPage().verify_FinalData_At_Summary_Step_TC729(recordNumFetechedFromExcel,
				softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy9 Excel");
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_Exactly_One_Initiator_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-724] Hirarchy7 _ InitiatorStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		String automationNumber = objectService().onlineExcelConnectPage()
				.copy_Record_From_Existing_Record("MM00048680", softAssert);
		objectService().onlineExcelConnectPage().loop_For_Copy_Records(automationNumber, 5);

		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Hierarchy7 Excel", softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applyFiltering_On_Import(softAssert, automationNumber);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation.setScriptForExtendingHirarchies_For_Differ_Plants(5, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation
						.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(5),
						softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Next_Five_Records_Selecting_PlantA002(5),
				softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_AtMost_Validations_For_Plant_Valuation_Storage_TC724(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.deletingRowsWithIndexandNoOfRows_from_Hirarchies(13, 5), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : UPDATED", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getBundleIdAfterSubmissionByIni("Creation INI Hvys", "4"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("bulkId: " + bulkId);

		objectService().onlineExcelConnectPage().setValueInExcelSheet(bulkId, "Component_Testdata.xlsx", "QAA_TC_724",
				"bulkId", 1);
		objectService().onlineExcelConnectPage().setValueInExcelSheet(recordNumber, "Component_Testdata.xlsx",
				"QAA_TC_724", "recordNumber", 1);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_New_Orglevels_Exactly_One_Initiator_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_Exactly_One_Reviewer_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-724] Hirarchy7 _ ReviewerStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_724", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_724", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);

		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel(bulkProcessIdFetechedFromExcel,
				"5", softAssert);

		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_Initiator_Changelog_On_Reviewer_Step(softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		objectService().onlineExcelConnectPage().verify_Data_At_Reviewer_TC_724(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForReviewer_TC_729_fillAllExtendedHirarchiesOnReviewer(5), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

	}

	@Test
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_New_Orglevels_Exactly_One_Approver_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-724] Hirarchy7 _ ApproverStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_724", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_724", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_Reviewer_ChangeLog_On_Approver_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdFetechedFromExcel), "5", softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "M4:M8", "'00100"), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_Approver_ChangeLog_On_Initiator_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy7 Excel");
		objectService().onlineExcelConnectPage().verify_FinalData_At_Summary_Step_TC724(recordNumFetechedFromExcel,
				softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy7 Excel");
		softAssert.assertAll();
	}
	
	
	@Test
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Update_For_Existing_OrgLevel_Exactly_One_Initiator_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-639] Hirarchy1 _ InitiatorStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		String automationNumber = objectService().onlineExcelConnectPage()
				.copy_Record_From_Existing_Record("MM00048680", softAssert);
		objectService().onlineExcelConnectPage().loop_For_Copy_Records(automationNumber, 5);

		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Hierarchy1 Excel", softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applyFiltering_On_Import(softAssert, automationNumber);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_AtMost_Validations_For_Plant_Valuation_Storage_639(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Plant Data", "L4:L8", "11"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Valuation Data", "E4:E8", "11"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Storage Data", "E4:E8", "11"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "P4:P8", "KG"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "Y4:Y8", "'01"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : SUCCESS", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation.setScriptForExtendingHirarchies_Only_Five_Record(5, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation
						.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(5),
						softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_Validations_After_The_Copies_Record_For_Only_Allow_Update_For_Existing_OrgLevel_TC639(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.deletingRowsWithIndexandNoOfRows_from_Hirarchies(8,5),
				softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : UPDATED", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getBundleIdAfterSubmissionByIni("Creation INI Hvys", "4"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("bulkId: " + bulkId);

		objectService().onlineExcelConnectPage().setValueInExcelSheet(bulkId, "Component_Testdata.xlsx", "QAA_TC_639",
				"bulkId", 1);
		objectService().onlineExcelConnectPage().setValueInExcelSheet(recordNumber, "Component_Testdata.xlsx",
				"QAA_TC_639", "recordNumber", 1);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Update_For_Existing_OrgLevel_Exactly_One_Initiator_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Update_For_Existing_OrgLevel_Exactly_One_Reviewer_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-639] Hirarchy1 _ ReviewerStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_639", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_639", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);

		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel(bulkProcessIdFetechedFromExcel,
				"5", softAssert);

		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_Initiator_Changelog_On_Reviewer_Step(softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForReviewer_TC_729_fillAllExtendedHirarchiesOnReviewer(5), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

	}

	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Update_For_Existing_OrgLevel_Exactly_One_Reviewer_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Update_For_Existing_OrgLevel_Exactly_One_Approver_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-639] Hirarchy1 _ ApproverStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_639", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_639", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_Reviewer_ChangeLog_On_Approver_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdFetechedFromExcel), "5", softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation.setScriptForExtendingHirarchies_Only_Five_Record(5, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation
						.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(5),
						softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_Validations_After_The_Copies_Record_For_Only_Allow_Update_For_Existing_OrgLevel_TC639(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.deletingRowsWithIndexandNoOfRows_from_Hirarchies(8,5),
				softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_Approver_ChangeLog_On_Initiator_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy1 Excel");
		objectService().onlineExcelConnectPage().verify_FinalData_At_Summary_Step_TC639(recordNumFetechedFromExcel,
				softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy1 Excel");
		softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_Or_Updates_For_OrgLevel_Initiator_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-712] Hirarchy4 _ InitiatorStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		String automationNumber = objectService().onlineExcelConnectPage()
				.copy_Record_From_Existing_Record("MM00048680", softAssert);
		objectService().onlineExcelConnectPage().loop_For_Copy_Records(automationNumber, 5);

		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Hierarchy4 Excel", softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applyFiltering_On_Import(softAssert, automationNumber);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().verify_Validations_For_Plant_Valuation_Storage_712(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Plant Data", "P4:P8", "11"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Valuation Data", "E4:E8", "11"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Storage Data", "E4:E8", "11"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "P4:P8", "KG"), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "Y4:Y8", "'01"), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : SUCCESS", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForExtendingHirarchies_For_Differ_Plants(5, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(HierarchyRestrictionValidation
						.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Five_Records_Selecting_Plant0002(5),
						softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.setScriptForInitiatior_fillAllExtendedHirarchies_For_Only_Next_Five_Records_Selecting_PlantA002(5),
				softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage()
				.verify_AtMost_Validations_For_Plant_Valuation_Storage_TC712(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.deletingRowsWithIndexandNoOfRows_from_Hirarchies(13, 5), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Plant Data", "P4:P8", ""), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Valuation Data", "E4:E8", ""), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Storage Data", "E4:E8", ""), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getStatusMessage("Creation INI Hvys", "Status"), softAssert);
		objectService().onlineExcelConnectPage().verifyStatusMessage("Creation INI Hvys_Status : UPDATED", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.getBundleIdAfterSubmissionByIni("Creation INI Hvys", "4"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("bulkId: " + bulkId);

		objectService().onlineExcelConnectPage().setValueInExcelSheet(bulkId, "Component_Testdata.xlsx", "QAA_TC_712",
				"bulkId", 1);
		objectService().onlineExcelConnectPage().setValueInExcelSheet(recordNumber, "Component_Testdata.xlsx",
				"QAA_TC_712", "recordNumber", 1);
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		objectService().onlineExcelConnectPage().deleteAllCookies();
	}
		
	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_Or_Updates_For_OrgLevel_Initiator_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_Or_Updates_For_OrgLevel_Reviewer_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-712] Hirarchy4 _ ReviewerStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_712", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_712", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);

		objectService().loginPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().navigeteToGroupViewAndDownloadExcel(bulkProcessIdFetechedFromExcel,
				"5", softAssert);

		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Requestor");
		objectService().onlineExcelConnectPage().verify_Initiator_Changelog_On_Reviewer_Step(softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				HierarchyRestrictionValidation.setScriptForReviewer_TC_729_fillAllExtendedHirarchiesOnReviewer(5), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

	}
	
	@Test(dependsOnMethods = "verifyData_Restriction_Only_Allow_Extension_Or_Updates_For_OrgLevel_Reviewer_Step")
	@Parameters("env")
	public void verifyData_Restriction_Only_Allow_Extension_Or_Updates_For_OrgLevel_Approver_Step(String env)
			throws Exception {
		log("Testcase:Hirarchy and Restrictions [QAA-TC-712] Hirarchy4 _ ApproverStep");
		SoftAssert softAssert = new SoftAssert();

		String exlUrl = env + "_exl_cnt";
		String fuseURL = exlUrl + "_nextLevelInbox";
		String bulkProcessIdFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_712", "bulkId", 1);
		String recordNumFetechedFromExcel = objectService().onlineExcelConnectPage()
				.getValueFromExcel("Component_Testdata.xlsx", "QAA_TC_712", "recordNumber", 1);

		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELREVIEWER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Reviewer");
		objectService().onlineExcelConnectPage().verify_Reviewer_ChangeLog_On_Approver_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage()
				.navigeteToGroupViewAndDownloadExcel(String.valueOf(bulkProcessIdFetechedFromExcel), "5", softAssert);
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
				.fillValuesInParticularSheetInParticularRange("Creation INI Hvys", "M4:M8", "'00100"), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().verifyNumberOfRecordsSubmitted("5", softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELAPPROVER, softAssert);
		objectService().onlineExcelConnectPage().verifyProcessLogs(recordNumFetechedFromExcel, softAssert, "Approver");
		objectService().onlineExcelConnectPage().verify_Approver_ChangeLog_On_Initiator_Step(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().goToURL(fuseURL);
		objectService().onlineExcelConnectPage().SignInOnFuse("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy4 Excel");
		objectService().onlineExcelConnectPage().verify_FinalData_At_Summary_Step_TC724(recordNumFetechedFromExcel,
				softAssert);
		objectService().onlineExcelConnectPage().makeFlowOnlyForExcel_Toogle("Hierarchy4 Excel");
		softAssert.assertAll();
	}


}
	