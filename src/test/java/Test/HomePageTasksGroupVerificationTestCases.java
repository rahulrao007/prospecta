package Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.StaticClassExcelFlow;

public class HomePageTasksGroupVerificationTestCases extends BasePage {

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyGroupFlowClaim(String env) throws Exception {
        log("Testcase: AT85-94 cases  ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);

        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");

        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");


        for (int numberOfRecords = 0; numberOfRecords < 3; numberOfRecords++) {
            objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("BulkFlowQAR");


            objectService().groupflowclaimpage().materialDesc();
            objectService().groupflowclaimpage().materialTypeField();
            objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
            objectService().dataPageUiCommonFunctions().waitForSubmitTostMessage();


        }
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
        objectService().groupflowclaimpage().selectRecordForClaim();
        objectService().groupflowclaimpage().claimButton();
        objectService().groupflowclaimpage().claimMessageToster();
        objectService().groupflowclaimpage().closeSideSheet();
        objectService().taskPageUiCommonFunctions().clickOnMyTask();
        objectService().groupflowclaimpage().groupBy();
        objectService().groupflowclaimpage().groupByFlow();

        objectService().taskPageUiCommonFunctions().dataSetFilterClick();
        objectService().groupflowclaimpage().groupByFlowDataSetSearch();
        objectService().groupflowclaimpage().groupByFlowDataSetCheckBox();

        objectService().taskPageUiCommonFunctions().flowFilterClick();
        objectService().groupflowclaimpage().groupByFlowFilterSearch();
        objectService().groupflowclaimpage().groupByFlowCheckBox();
        objectService().taskPageUiCommonFunctions().expandIconOfGroupedRecords("Material Master");
        objectService().groupflowclaimpage().selectRecordForClaim();
        objectService().groupflowclaimpage().clickOnUnclaim();
        objectService().groupflowclaimpage().unclaimMessageToster();
        objectService().groupflowclaimpage().closeSideSheet();

        log("Verify claim unclaimfunctionality");

        softAssert.assertAll();


    }


    @Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyGroupByFlowApproveTestCases(String env) throws Exception {
		log("Testcase: AT85-TC-118");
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
			objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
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
		 objectService().groupflowclaimpage().selectRecordForClaim();
		 objectService().taskPageUiCommonFunctions().approveGroupByFlow();
		 objectService().cyclicSendForCorrection().approveButtonTwo();	 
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
    public void verifyBulkActionsInBulkRequest(String env) throws Exception {
        log("Testcase:AT85-352: Bulk Actions in Bulk request verification test case(AT85-TC-97, AT85-TC-98, AT85-TC-99, AT85-TC-100, AT85-TC-107, AT85-TC-108, AT85-TC-109, AT85-TC-110, AT85-TC-111, AT85-TC-112, AT85-TC-113, AT85-TC-114, AT85-TC-115)");
        SoftAssert softAssert = new SoftAssert();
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
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForBulkRequestErsaAndAbf(), softAssert);
        objectService().onlineExcelConnectPage().validateContent(softAssert);
        objectService().onlineExcelConnectPage().submitContent(softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage()
                .writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionForBulkRequest(), softAssert);
        String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
        log(recordNumberGenerated);
        String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
        log(bulkProcessIdRecievedByInitiator);

        //open qar
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().claimBulkAction(softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyLoaderStateIcon(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Delegate");
        objectService().homePageBulkGroupOperationsPage().enterUserForDelegate(softAssert);
        objectService().loginPage().userSignOut();

        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Un-claim bulk request");
        objectService().taskPageUiCommonFunctions().confirmUnclaimBulkRequest(softAssert);
        objectService().taskPageUiCommonFunctions().clearParticularFilterOnHomePage("Group by:");
        objectService().homePageBulkGroupOperationsPage().verifyLoaderStateIcon(softAssert);

        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().homePageBulkGroupOperationsPage().createNewFilters();
        objectService().homePageBulkGroupOperationsPage().addFieldsInCustomFilters();
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Cancel");
        objectService().homePageBulkGroupOperationsPage().confirmCancelBulkRequest(softAssert);
        objectService().customFilterPage().customFilterDeleted(softAssert);
        objectService().homePageUiCommonFunctions().refreshPage();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Completed");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().verifyCanceledBulkRequestInCompletedTab(softAssert, bulkProcessIdRecievedByInitiator, "Completed");
        softAssert.assertAll();
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyColumnManagement(String env) throws Exception {
        log("Testcase:AT85-354: Task folder usability with better column management verification test case(AT85-TC-103, AT85-TC-105)");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        String[] columnNamesInInbox = {"Record Number", "Dataset", "Flow", "Task Description", "Requested By", "Requested On", "Due By"};
        objectService().homePageBulkGroupOperationsPage().verifyColumnAfterUserFirstLoginInInbox(columnNamesInInbox, softAssert);
        String[] filterNamesInInbox = {"Group by", "Dataset", "Flow", "Due", "Requested On", "Requested By"};
        objectService().homePageBulkGroupOperationsPage().verifyStaticFiltersInInbox(filterNamesInInbox, softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyDueFilter();
        objectService().homePageBulkGroupOperationsPage().verifyRequestedBy();
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        String[] columnNamesInInboxBulkRequest = {"Bulk Request Id", "Dataset", "Flow", "Requested By", "Requested On", "Total Count", "Due By"};
        objectService().homePageBulkGroupOperationsPage().verifyColumnAfterUserFirstLoginInInbox(columnNamesInInboxBulkRequest, softAssert);

        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        String[] columnNamesInMyTasks = {"Record Number", "Dataset", "Flow", "Task Description", "Requested By", "Requested On", "Due By", "Claimed On"};
        objectService().homePageBulkGroupOperationsPage().verifyColumnAfterUserFirstLoginInInbox(columnNamesInMyTasks, softAssert);
        String[] filterNamesInMyTasks = {"Group by", "Draft", "Dataset", "Flow", "Due", "Requested On", "Requested By"};
        objectService().homePageBulkGroupOperationsPage().verifyStaticFiltersInInbox(filterNamesInMyTasks, softAssert);

        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("In progress");
        String[] columnNamesInInProgress = {"Record Number", "Dataset", "Flow", "Task Description", "Requested By", "Requested On"};
        objectService().homePageBulkGroupOperationsPage().verifyColumnAfterUserFirstLoginInInbox(columnNamesInInProgress, softAssert);
        String[] filterNamesInInProgress = {"Group by", "Dataset", "Flow", "Requested On", "Requested By"};
        objectService().homePageBulkGroupOperationsPage().verifyStaticFiltersInInbox(filterNamesInInProgress, softAssert);

        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Completed");
        String[] columnNamesInCompleted = {"Record Number", "Dataset", "Flow", "Task Description", "Requested By", "Requested On"};
        objectService().homePageBulkGroupOperationsPage().verifyColumnAfterUserFirstLoginInInbox(columnNamesInCompleted, softAssert);
        String[] filterNamesInCompleted = {"Group by", "Dataset", "Flow", "Requested On", "Requested By"};
        objectService().homePageBulkGroupOperationsPage().verifyStaticFiltersInInbox(filterNamesInCompleted, softAssert);
        softAssert.assertAll();
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifySortingInTaskFolder(String env) throws Exception {
        log("Testcase:AT85-TC-102: Verify the sorting functionality for both existing and new columns[AT85-408:(AT85-TC-102)]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        //Inbox
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInRecordNumber(softAssert, firstRecordNumberInAscendingOrderSortInbox, secondRecordNumberInAscendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInRecordNumber(softAssert, firstRecordNumberInDescendingOrderSortInbox, secondRecordNumberInDescendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        String firstRequestedOnDateTimeInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
        String secondRequestedOnDateTimeAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
        objectService().homePageBulkGroupOperationsPage().verifyDatesInAscendingOrder(softAssert, firstRequestedOnDateTimeInAscendingOrderSortInbox, secondRequestedOnDateTimeAscendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        String firstRequestedOnDateTimeInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
        String secondRequestedOnDateTimeDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
        objectService().homePageBulkGroupOperationsPage().verifyDatesInDescendingOrder(softAssert, firstRequestedOnDateTimeInDescendingOrderSortInbox, secondRequestedOnDateTimeDescendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInAscendingOrderSortInbox, secondBulkRequestIdInAscendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInDescendingOrderSortInbox, secondBulkRequestIdInDescendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInAscendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInTotalCount(softAssert, firstCountInAscendingOrderSortInbox, secondCountInAscendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInDescendingOrderSortInbox = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInTotalCount(softAssert, firstCountInDescendingOrderSortInbox, secondCountInDescendingOrderSortInbox);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");

        //My Tasks
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInRecordNumber(softAssert, firstRecordNumberInAscendingOrderSortMyTasks, secondRecordNumberInAscendingOrderSortMyTasks);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInRecordNumber(softAssert, firstRecordNumberInDescendingOrderSortMyTasks, secondRecordNumberInDescendingOrderSortMyTasks);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");

//		Below statements are commented due to the bug: https://prospectasoftware.atlassian.net/browse/AT85-411 and will be implemented after the fix
//		objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
//		String firstRequestedOnDateTimeInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
//		String secondRequestedOnDateTimeAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
//		objectService().homePageBulkGroupOperationsPage().verifyDatesInAscendingOrder(softAssert, firstRequestedOnDateTimeInAscendingOrderSortMyTasks, secondRequestedOnDateTimeAscendingOrderSortMyTasks );
//		objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
//		String firstRequestedOnDateTimeInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
//		String secondRequestedOnDateTimeDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
//		objectService().homePageBulkGroupOperationsPage().verifyDatesInDescendingOrder(softAssert, firstRequestedOnDateTimeInDescendingOrderSortMyTasks, secondRequestedOnDateTimeDescendingOrderSortMyTasks );
//		objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");

        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInAscendingOrderSortMyTasks, secondBulkRequestIdInAscendingOrderSortMyTasks);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInDescendingOrderSortMyTasks, secondBulkRequestIdInDescendingOrderSortMyTasks);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInAscendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInTotalCount(softAssert, firstCountInAscendingOrderSortMyTasks, secondCountInAscendingOrderSortMyTasks);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInDescendingOrderSortMyTasks = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInTotalCount(softAssert, firstCountInDescendingOrderSortMyTasks, secondCountInDescendingOrderSortMyTasks);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");

        //In Progress
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("In progress");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInRecordNumber(softAssert, firstRecordNumberInAscendingOrderSortInProgress, secondRecordNumberInAscendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInRecordNumber(softAssert, firstRecordNumberInDescendingOrderSortInProgress, secondRecordNumberInDescendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        String firstRequestedOnDateTimeInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
        String secondRequestedOnDateTimeAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
        objectService().homePageBulkGroupOperationsPage().verifyDatesInAscendingOrder(softAssert, firstRequestedOnDateTimeInAscendingOrderSortInProgress, secondRequestedOnDateTimeAscendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        String firstRequestedOnDateTimeInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
        String secondRequestedOnDateTimeDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
        objectService().homePageBulkGroupOperationsPage().verifyDatesInDescendingOrder(softAssert, firstRequestedOnDateTimeInDescendingOrderSortInProgress, secondRequestedOnDateTimeDescendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInAscendingOrderSortInProgress, secondBulkRequestIdInAscendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInDescendingOrderSortInProgress, secondBulkRequestIdInDescendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInAscendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInTotalCount(softAssert, firstCountInAscendingOrderSortInProgress, secondCountInAscendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInDescendingOrderSortInProgress = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInTotalCount(softAssert, firstCountInDescendingOrderSortInProgress, secondCountInDescendingOrderSortInProgress);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");

        //Completed
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Completed");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInRecordNumber(softAssert, firstRecordNumberInAscendingOrderSortCompleted, secondRecordNumberInAscendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        String firstRecordNumberInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Record Number");
        String secondRecordNumberInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Record Number");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInRecordNumber(softAssert, firstRecordNumberInDescendingOrderSortCompleted, secondRecordNumberInDescendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Record Number");
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        String firstRequestedOnDateTimeInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
        String secondRequestedOnDateTimeAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
        objectService().homePageBulkGroupOperationsPage().verifyDatesInAscendingOrder(softAssert, firstRequestedOnDateTimeInAscendingOrderSortCompleted, secondRequestedOnDateTimeAscendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        String firstRequestedOnDateTimeInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Requested On");
        String secondRequestedOnDateTimeDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Requested On");
        objectService().homePageBulkGroupOperationsPage().verifyDatesInDescendingOrder(softAssert, firstRequestedOnDateTimeInDescendingOrderSortCompleted, secondRequestedOnDateTimeDescendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Requested On");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();

//      Below statements are commented due to the bug:(https://prospectasoftware.atlassian.net/browse/AT85-416, https://prospectasoftware.atlassian.net/browse/AT85-414,https://prospectasoftware.atlassian.net/browse/AT85-415)
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInAscendingOrderSortCompleted, secondBulkRequestIdInAscendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");
        String firstBulkRequestIdInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Bulk Request Id");
        String secondBulkRequestIdInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Bulk Request Id");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInBulkRequestId(softAssert, firstBulkRequestIdInDescendingOrderSortCompleted, secondBulkRequestIdInDescendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Bulk Request Id");

        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInAscendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInAscendingOrderInTotalCount(softAssert, firstCountInAscendingOrderSortCompleted, secondCountInAscendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        String firstCountInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromFirstRow("Total Count");
        String secondCountInDescendingOrderSortCompleted = objectService().taskPageUiCommonFunctions().getValueFromSecondRow("Total Count");
        objectService().homePageBulkGroupOperationsPage().verifySortingInDescendingOrderInTotalCount(softAssert, firstCountInDescendingOrderSortCompleted, secondCountInDescendingOrderSortCompleted);
        objectService().homePageBulkGroupOperationsPage().clickOnSortIcon("Total Count");
        softAssert.assertAll();
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyBulkActionsInAllTasks(String env) throws Exception {
        log("Testcase:AT85-433: Bulk Actions in Bulk request for All Tasks test case(AT85-TC-125, AT85-TC-126, AT85-TC-127, AT85-TC-128, AT85-TC-129)");
        SoftAssert softAssert = new SoftAssert();
        //open excel connect and push 100 records
        String exlUrl = env + "_exl_cnt";
        objectService().loginPage().goToURL(exlUrl);
        objectService().loginPage().ofc365_Login();
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
        objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("AT85", "Automate_AT85_Initiator@yopmail.com", "Welcome#123", "QAR Tenant", softAssert);
        objectService().onlineExcelConnectPage().selectFlow("Static Class Excel", softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForBulkRequestErsaAndAbf(), softAssert);
        objectService().onlineExcelConnectPage().validateContent(softAssert);
        objectService().onlineExcelConnectPage().submitContent(softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage()
                .writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionForBulkRequest(), softAssert);
        String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
        log(recordNumberGenerated);
        String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
        log(bulkProcessIdRecievedByInitiator);

        //open qar
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().homePageBulkGroupOperationsPage().downloadBulkRequestToExcel(softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().onlineExcelConnectPage().deleteCookie("authorization");

        //open excel connect and verify 100 records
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
                .writeAndRunScript(StaticClassExcelFlow.validateObjectNumberColumnFor100RecordsInExcel(), softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyValidationInDownloadBukRequest();

        //open qar
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().homePageBulkGroupOperationsPage().createNewFilters();
        objectService().homePageBulkGroupOperationsPage().addFieldsInCustomFilters();
        objectService().homePageBulkGroupOperationsPage().downloadBulkRequestToExcel(softAssert);
        objectService().customFilterPage().customFilterDeleted(softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().onlineExcelConnectPage().deleteCookie("authorization");

        //open excel connect and verify 50 ersa records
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
                .writeAndRunScript(StaticClassExcelFlow.validateObjectNumberAndMaterialTypeInExcelForERSARecords(), softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyValidationsInDownloadFilterBulkRequest();

        //open qar
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Re-assign");
        objectService().homePageBulkGroupOperationsPage().enterUserForReassign(softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().loginPage().userSignOut();

        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().homePageBulkGroupOperationsPage().verifyBulkIdInShowBulkRequest(bulkProcessIdRecievedByInitiator, softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Un-claim bulk request");
        objectService().taskPageUiCommonFunctions().confirmUnclaimBulkRequest(softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().loginPage().userSignOut();

        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().homePageBulkGroupOperationsPage().verifyUnclaimedRequestInAllTasks("Claimed By", softAssert);
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Cancel");
        objectService().homePageBulkGroupOperationsPage().confirmCancelBulkRequest(softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Completed");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().taskPageUiCommonFunctions().verifyCanceledBulkRequestInCompletedTab(softAssert, bulkProcessIdRecievedByInitiator, "Completed");
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();
        softAssert.assertAll();
    }


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDueFilterInInboxAndMyTasks(String env) throws Exception {
        log("Testcase:AT85-TC-175: Verify due filter in inbox,mytasks and alltasks[AT85-TC_175)]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("SladueflowAutomation");
        String generateAutomatedNumber = objectService().countUpdateTaskFolderVerificationPage().enterDataInRecord();
        String createdRecordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(generateAutomatedNumber);
        objectService().countUpdateTaskFolderVerificationPage().goToHomeTab();
        // This is for due record in inbox
        objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("Inbox");
        objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
        objectService().homePageBulkGroupOperationsPage().verifyRedColorForDueRecords(softAssert, "Dataset", "Flow", "Task Description", "Requested By", "Requested On", "Due By");
        // This is for due record in AllTasks
        objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("All Tasks");
        objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
        objectService().homePageBulkGroupOperationsPage().verifyRedColorForDueRecords(softAssert, "Record Number", "Dataset", "Flow", "Task Description", "Requested By", "Requested On", "Due By");
        //Claim the record
        objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("Inbox");
        objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
        objectService().groupflowclaimpage().claimButton();
        // This is for due record in Mytasks
        objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks");
        objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
        objectService().homePageBulkGroupOperationsPage().verifyRedColorForDueRecords(softAssert, "Dataset", "Flow", "Task Description", "Requested By", "Requested On", "Due By");
        //approve the record
        objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks");
        objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().approve();
        objectService().recCreationTransactionUiCommonFunctions().approveSucessfullyTheRecord();
        softAssert.assertAll();


    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDifferentEntriesForBulkRequestInAllTasks(String env) throws Exception {
        log("Testcase:AT85-TC-176: To verify that different entries are visible for bulk requests when requests are assigned to different users");
        SoftAssert softAssert = new SoftAssert();
        //open excel connect and push 100 records
        String exlUrl = env + "_exl_cnt";
        objectService().loginPage().goToURL(exlUrl);
        objectService().loginPage().ofc365_Login();
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
        objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("AT85", "Automate_AT85_Initiator@yopmail.com", "Welcome#123", "QAR Tenant", softAssert);
        objectService().onlineExcelConnectPage().selectFlow("Static Class Excel", softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.getScriptForBulkRequestErsaAndAbf(), softAssert);
        objectService().onlineExcelConnectPage().validateContent(softAssert);
        objectService().onlineExcelConnectPage().submitContent(softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage()
                .writeAndRunScript(StaticClassExcelFlow.getBundleIdAfterSubmissionForBulkRequest(), softAssert);
        String recordNumberGenerated = objectService().onlineExcelConnectPage().fetchLastCellNumber();
        log(recordNumberGenerated);
        String bulkProcessIdRecievedByInitiator = objectService().onlineExcelConnectPage().fetchBundleId();
        log(bulkProcessIdRecievedByInitiator);

        //open qar
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().homePageBulkGroupOperationsPage().createNewFilters();
        objectService().homePageBulkGroupOperationsPage().addFieldsInCustomFilters();
        objectService().taskPageUiCommonFunctions().actionInMyTasks("Re-assign");
        objectService().homePageBulkGroupOperationsPage().enterUserForReassign(softAssert);
        objectService().customFilterPage().customFilterDeleted(softAssert);
        objectService().homePageBulkGroupOperationsPage().clearAllFilters();

        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().homePageBulkGroupOperationsPage().groupByBulkRequest();
        objectService().homePageBulkGroupOperationsPage().searchBulkId(bulkProcessIdRecievedByInitiator);
        objectService().homePageBulkGroupOperationsPage().verifyUnclaimedRequestInAllTasks("Claimed By", softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyClaimedRequestInAllTasks("Claimed By", softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyUnclaimOptionInvisibleInUnclaimedBulkRequest("Claimed By", softAssert);
        objectService().homePageBulkGroupOperationsPage().verifyUnclaimOptionVisibleInClaimedBulkRequest("Claimed By", softAssert);
        softAssert.assertAll();
    }


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyEventFilterWorkingForCreatedAndChangedRecords(String env) throws Exception {
        log("AT85_TC-180,AT85_TC-181,AT85_TC-182");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("automationFlowForEvent");
        String generateAutomatedNumber = objectService().countUpdateTaskFolderVerificationPage().enterDataInRecord();
        String createdRecordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(generateAutomatedNumber);
        objectService().countUpdateTaskFolderVerificationPage().goToHomeTab();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("In progress");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(createdRecordNumber,"Claim");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(createdRecordNumber,"Approve");
        objectService().recCreationTransactionUiCommonFunctions().approveSucessfullyTheRecord();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Completed");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().searchRecordInListPage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(createdRecordNumber,"Edit");
        objectService().dataPageUiCommonFunctions().selectTheFlowForViewingRecord("automationFlowForEvent");
        objectService().recCreationTransactionUiCommonFunctions().saveTheRecordSucessfullyFromTransactionScreen();
        objectService().countUpdateTaskFolderVerificationPage().goToHomeTab();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("In progress");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("All Tasks");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(createdRecordNumber,"Claim");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        objectService().taskPageUiCommonFunctions().verifyChangetypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyRecordPresence(createdRecordNumber, softAssert);
        objectService().taskPageUiCommonFunctions().verifyCreationTypeEventFilter();
        objectService().taskPageUiCommonFunctions().verifyNothingToSeeHereMessage(softAssert);
        objectService().taskPageUiCommonFunctions().clickOnClearAllFilter();
        softAssert.assertAll();
    }


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifySearchAtStructureLevelInCustomFilters(String env) throws Exception {
        log("Testcase:AT85-608: To verify searching at the structure level in Custom Filters(AT85-TC-177,AT85-TC-178,AT85-TC-229,AT85-TC-230)");
        SoftAssert softAssert = new SoftAssert();

        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().homePageBulkGroupOperationsPage().createNewFilters();
        Map<String, List<String>> structureToFieldsMap = new HashMap<>();
        structureToFieldsMap.put("AutomationGrid", Arrays.asList("Automate_dropdown", "Automate_text", "Automate_checkbox", "Automate_radio"));
        structureToFieldsMap.put("AutomateHierarchy", Arrays.asList("Auto_Hierar_Dropdown", "Auto_Hierar_Text", "Auto_Hierar_URL", "Auto_Hierar_Email"));
        objectService().homePageBulkGroupOperationsPage().verifyGridAndHierarchySearchInCustomFilters(structureToFieldsMap, softAssert);
        softAssert.assertAll();
    }


}
