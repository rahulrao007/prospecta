package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.StaticClassExcelFlow;

public class BulkRequestGroupViewVerificationTestCases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyBulkRequestGroupView(String env) throws Exception {
		log("Testcase:AT85-272: Bulk Request Group view verification test case(AT85-TC-57, AT85-TC-58, AT85-TC-59, AT85-TC-60, AT85-TC-61, AT85-TC-62, AT85-TC-63, AT85-TC-66, AT85-TC-71, AT85-TC-72, AT85-TC-73, AT85-TC-74, AT85-TC-75, AT85-TC-76, AT85-TC-77, AT85-TC-78, AT85-TC-83)");
		SoftAssert softAssert = new  SoftAssert();
		//open excel connect
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("AT85", "Automate_AT85_Initiator@yopmail.com", "Welcome#123", "QAR Tenant", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Static Class Excel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForBulkRequest_1_625(), softAssert);
		objectService().onlineExcelConnectPage().validateContent(softAssert);
		objectService().onlineExcelConnectPage().submitContent(softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
				.writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionForBulkRequest(), softAssert);
		String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		System.out.println(recordNumberGenerated);
		String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
		System.out.println(bulkProcessIdRecievedByInitiator);
		
		//open qar
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR,"AT85","QAR Tenant");
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(recordNumberGenerated);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Show bulk request");
		objectService().homePageBulkGroupOperationsPage().verifyBulkIdInShowBulkRequest(bulkProcessIdRecievedByInitiator,softAssert);
		objectService().homePageBulkGroupOperationsPage().verifyCustomViewInGroupBy(softAssert);
		objectService().homePageBulkGroupOperationsPage().clearAllFilters();
		objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
		objectService().homePageBulkGroupOperationsPage().addDatasetStaticFilter("Material Master");
		objectService().homePageBulkGroupOperationsPage().addFlowStaticFilter("Static Class Excel");
		objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
		objectService().homePageBulkGroupOperationsPage().downloadBulkRequestToExcel(softAssert);
		objectService().homePageBulkGroupOperationsPage().verifyHelpTextInBulkRequest(softAssert);
		objectService().homePageBulkGroupOperationsPage().clearAllFilters();
		objectService().onlineExcelConnectPage().deleteCookie("authorization");
		
		//open excel connect
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		//objectService().onlineExcelConnectPage().signInOnMdoAddIn("AT85", UserLoginRole.AT85_INITIATOR, softAssert);
	
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
		.writeAndRunScript(StaticClassExcelFlow.validateObjectNumberColumnInExcel(), softAssert);
		objectService().homePageBulkGroupOperationsPage().verifyValidationInDownloadBukRequest();
		
		//open qar
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR,"AT85","QAR Tenant");
		objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
		objectService().homePageBulkGroupOperationsPage().addDatasetStaticFilter("Material Master");
		objectService().homePageBulkGroupOperationsPage().addFlowStaticFilter("Static Class Excel");
		objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
		objectService().homePageBulkGroupOperationsPage().createNewFilters();
		objectService().homePageBulkGroupOperationsPage().addFieldsInCustomFilters();
		objectService().homePageBulkGroupOperationsPage().downloadBulkRequestToExcel(softAssert);
		objectService().customFilterPage().customFilterDeleted(softAssert);
		objectService().homePageBulkGroupOperationsPage().clearAllFilters();
		
		//open excel connect
		objectService().loginPage().goToURL(exlUrl);
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().uploadDownloadedFile();
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().onlineExcelConnectPage().jumpToLastWindow();
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
			
		objectService().onlineExcelConnectPage().waitForRecordImport();
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage()
			.writeAndRunScript(StaticClassExcelFlow.validateObjectNumberAndMaterialTypeInExcel(), softAssert);
		objectService().homePageBulkGroupOperationsPage().verifyValidationsInDownloadFilterBulkRequest();
		softAssert.assertAll();
				
		
	}
}
