package Test;

import Utils.ResourcesForExcelConnect.ExternalValidationExcel;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class GroupByFlowExcelTestCases extends BasePage {

	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyGroupByFlowExcel(String env) throws Exception {
		log("Testcase: AT85-TC-93");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");

		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");

		String automationNumber = "";
		for (int numberOfRecords = 0; numberOfRecords < 3; numberOfRecords++) {
			objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("BulkFlowQAR");

			automationNumber = objectService().groupflowclaimpage().materialDesc();
			objectService().groupflowclaimpage().materialTypeField();
			objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
			objectService().dataPageUiCommonFunctions().waitForSubmitTostMessage();

		}
		String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
		objectService().homePageUiCommonFunctions().clickOnHomeTab();
		objectService().homePageUiCommonFunctions().tasksButtonOnHome_AT85();
		objectService().taskPageUiCommonFunctions().inboxTab();
		objectService().taskPageUiCommonFunctions().groupByFilterClick();
		objectService().groupflowclaimpage().groupByFlow();

		objectService().taskPageUiCommonFunctions().dataSetFilterClick();
		objectService().groupflowclaimpage().groupByFlowDataSetSearch();
		objectService().groupflowclaimpage().groupByFlowDataSetCheckBox();

		objectService().taskPageUiCommonFunctions().flowFilterClick();
		objectService().groupflowclaimpage().groupByFlowFilterSearch();
		objectService().groupflowclaimpage().groupByFlowCheckBox();
		objectService().taskPageUiCommonFunctions().expandIconOfGroupedRecords("Material Master");
		objectService().taskPageUiCommonFunctions().selectAllRecordsAfterGroupByFlowOnExpansionWindow();
		objectService().taskPageUiCommonFunctions().downloadRecordsOnExpansionWindowForExcel();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("AT85", "automate_at85_admin@yopmail.com",
				"Welcome$123","QAR Tenant", softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);

		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().clickOnOkButton();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");

		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().searchRecordInListPage(recordNumber);
		objectService().dataPageUiCommonFunctions().openProcessLog(recordNumber);

		objectService().processLogsPageCommonFunctions().openProcessLogsDropDownForLatestChange();

		objectService().processLogsPageCommonFunctions().verifyProcessLogsForLatestEntry("AT85 Admin", "Task 2",
				"COMPLETED", softAssert);
		objectService().processLogsPageCommonFunctions().closeProcessLogs();

		softAssert.assertAll();

	}

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyValidationUsingGroupByFlow(String env) throws Exception {
		log("Testcase: AT85-TC-142");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().homePageUiCommonFunctions().clickOnHomeTab();
		objectService().homePageUiCommonFunctions(). tasksButtonOnHome_AT85();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
		objectService().taskPageUiCommonFunctions().groupByFilterClick();
		objectService().groupflowclaimpage().groupByFlow();
		objectService().taskPageUiCommonFunctions().downloadButtonForGroupByFlowWithIdentifiers("garima.pruthi@prospecta.com","ValidationFlowForAutomation");
		String exlURL = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlURL);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("AT85", "automate_at85_admin@yopmail.com",
				"Welcome$123", softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ExternalValidationExcel.getStatusMessage("Validationformforautoamtion","Status"),softAssert);
		objectService().onlineExcelConnectPage().verifyOutputMessageContains("ERROR",softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		softAssert.assertAll();
	}


	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyDaxeValidationUsingGroupByFlow(String env) throws Exception {
		log("Testcase: AT85-TC-146");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().homePageUiCommonFunctions().clickOnHomeTab();
		objectService().homePageUiCommonFunctions(). tasksButtonOnHome_AT85();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
		objectService().taskPageUiCommonFunctions().groupByFilterClick();
		objectService().groupflowclaimpage().groupByFlow();
		objectService().taskPageUiCommonFunctions().downloadButtonForGroupByFlowWithIdentifiers("Garima Pruthi","Daxevalidation");
		String exlURL = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlURL);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("AT85", "automate_at85_admin@yopmail.com",
				"Welcome#123", softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ExternalValidationExcel.getStatusMessage("Copy OfMaterialCreationFormINI","Status"),softAssert);
		objectService().onlineExcelConnectPage().verifyOutputMessageContains("ERROR",softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		softAssert.assertAll();
	}
	


	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyDuplicateRuleValidationUsingGroupByFlow(String env) throws Exception {
		log("Testcase: AT85-TC-145");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().homePageUiCommonFunctions().clickOnHomeTab();
		objectService().homePageUiCommonFunctions(). tasksButtonOnHome_AT85();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
		objectService().taskPageUiCommonFunctions().groupByFilterClick();
		objectService().groupflowclaimpage().groupByFlow();
		objectService().taskPageUiCommonFunctions().downloadButtonForGroupByFlowWithIdentifiers("dushyant.parashar@prospecta.com","Duplicatevalidationflowautomation");
		String exlURL = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlURL);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("AT85", "automate_at85_admin@yopmail.com",
				"Welcome@123", softAssert);
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ExternalValidationExcel.getStatusMessage("DuplicatevalidationAutomation","Message"),softAssert);
		objectService().onlineExcelConnectPage().verifyOutputMessageContains("Record identified as duplicate",softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		softAssert.assertAll();
	}


}

