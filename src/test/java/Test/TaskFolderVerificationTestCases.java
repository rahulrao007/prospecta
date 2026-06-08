package Test;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Page.LoginPage;
import Page.commonAppPageFunctions.DataPageUiCommonFunctions;
import Page.commonAppPageFunctions.TaskPageUiCommonFunctions;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class TaskFolderVerificationTestCases extends BasePage {

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTaskFolder(String env) throws Exception {
		log("Testcase:AT85-159: Task Folder verification test case(AT85-TC-10, AT85-TC-12, AT85-TC-13, AT85-TC-14, AT85-TC-16\r\n"
				+ ", AT85-TC-41, AT85-TC-49)");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().newtenantOnboardPage().goToSettings();
		String[] permissionDisplayTaskDisplayDashboard = {"Display Task", "Display Dashboards"};
		objectService().rolesAndPermissionsUiCommonFunctions().removePrivileges("Reviewer", permissionDisplayTaskDisplayDashboard);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_USER, "AT85", "QAR Tenant");
		objectService().taskFolderVerificationPage().verifyEmptyStateWithNoPrivilege(softAssert);
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().newtenantOnboardPage().goToSettings();
		String[] permissionDisplayDashboard = {"Display Dashboard", "Customize View"};
		objectService().rolesAndPermissionsUiCommonFunctions().providePermissionToUserFromRolesAndPermissionPage("Reviewer", "Display Dashboards", permissionDisplayDashboard);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_USER, "AT85", "QAR Tenant");
		objectService().taskFolderVerificationPage().verifyFirstWorkspaceWithDisplayDashboardPrivilegeEnabled(softAssert);
		objectService().taskFolderVerificationPage().isTaskFolderIsVisible(false, softAssert);
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().newtenantOnboardPage().goToSettings();
		String[] permissionDisplayTask = {"Display Task"};
		objectService().rolesAndPermissionsUiCommonFunctions().providePermissionToUserFromRolesAndPermissionPage("Reviewer", "Display Task", permissionDisplayTask);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_USER, "AT85", "QAR Tenant");
		objectService().taskFolderVerificationPage().isTaskFolderIsVisible(true, softAssert);
		objectService().taskFolderVerificationPage().verifyDifferentTasksAreVisible(softAssert);
		objectService().loginPage().userSignOut();
		softAssert.assertAll();
	}

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTaskFolderUsabilityForDraftedRecord(String env) throws Exception {
		log("Testcase:[AT85-TC-104] verify the draft records are displayed correctly in the task folders");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("CR locking parent");
		objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("TestForAutomationDontTouch");
		objectService().recCreationTransactionUiCommonFunctions().submitDraftRecord();
		objectService().homePageUiCommonFunctions().clickOnHomeTab();
		objectService().homePageUiCommonFunctions().tasksButtonOnHome_AT85();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
		objectService().taskFolderVerificationPage().verifyDraftedRecord(softAssert);
		objectService().taskPageUiCommonFunctions().clickFirstRecordsElipisesIcon();
		objectService().taskPageUiCommonFunctions().clickOptionFromElipisesMenuOfRecord("Approve");
		objectService().taskPageUiCommonFunctions().saveRecord();
		softAssert.assertAll();
	}
	

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTaskFolderUsabilityForMultipleRecords(String env) throws Exception {
		log("Testcase:[AT85-TC-104] verify the draft records are displayed correctly in the task folders");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().homePageUiCommonFunctions().clickOnHomeTab();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
		objectService().taskPageUiCommonFunctions().selecTopTwoCheckboxFromHomePage();
		objectService().taskFolderVerificationPage().verifyClaimRecordsInInbox();
		objectService().taskPageUiCommonFunctions().verifyLoaderValidationOnHomePage();
		objectService().taskPageUiCommonFunctions().selecTopTwoCheckboxFromHomePage();
		objectService().taskFolderVerificationPage().verifyCancelRecords();
		objectService().taskFolderVerificationPage().clearAllSelectedRecords(softAssert);
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
		objectService().taskPageUiCommonFunctions().selecTopTwoCheckboxFromHomePage();
		objectService().taskFolderVerificationPage().unclaimRecordsfromMyTasks();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
		objectService().taskPageUiCommonFunctions().selecTopTwoCheckboxFromHomePage();
		objectService().taskFolderVerificationPage().delegateRecordsFromMyTasks();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("My Tasks");
		objectService().taskPageUiCommonFunctions().selecTopTwoCheckboxFromHomePage();
		objectService().taskFolderVerificationPage().verifyCancelRecords();
		objectService().taskFolderVerificationPage().clearAllSelectedRecords(softAssert);
		softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verifyNumOfReq_OpenTasks_SlaBreachesWidgets(String env) throws Exception {
		log("Task analytics Widgets : O2-TC-696,697,698,699,700,701,702");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Autoqa", "Task Analytics QAR");

		objectService().taskPageUiCommonFunctions().homeTab();
		objectService().taskPageUiCommonFunctions().taskOptions();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Task analytics");

		log("Verify the number of requests widget");
		int numberOfRequests = objectService().homeTaskAnalyticsPage().getRecordsCountOfWidget("Number of request");
		int numberOfOpenTasks = objectService().homeTaskAnalyticsPage().getRecordsCountOfWidget("Open tasks");
		int numberOfSLAbreaches = objectService().homeTaskAnalyticsPage().getRecordsCountOfWidget("SLA breaches");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("TwoStepRejection");
		String automationNumber=objectService().recCreationTransactionUiCommonFunctions().fillAndReturnUniqueAutomationNumber();
		objectService().recCreationTransactionUiCommonFunctions().setValueOfTransactionPageDropDownFields("Material Type", "ERSA");
		objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
		String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
		objectService().taskPageUiCommonFunctions().homeTab();
		objectService().taskPageUiCommonFunctions().taskOptions();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Task analytics");
		int numberOfRequestsAfterRecCreation = objectService().homeTaskAnalyticsPage()
				.getRecordsCountOfWidget("Number of request");
		int numberOfOpenTasksAfterRecCreation = objectService().homeTaskAnalyticsPage()
				.getRecordsCountOfWidget("Open tasks");
		softAssert.assertEquals(numberOfRequests + 1, numberOfRequestsAfterRecCreation,
				"Request count should be increased by 1");
		softAssert.assertEquals(numberOfOpenTasks + 1, numberOfOpenTasksAfterRecCreation,
				"Request count should be increased by 1");

		objectService().homeTaskAnalyticsPage().openExpansionViewOfWidgets("Number of request");
		objectService().homeTaskAnalyticsPage().verifyExpansionViewWidget("Number of request", softAssert);
		objectService().homeTaskAnalyticsPage().openExpansionViewOfWidgets("Open tasks");
		objectService().homeTaskAnalyticsPage().verifyExpansionViewWidget("Open tasks", softAssert);

		objectService().loginPage().user_Login(UserLoginRole.REVIEWER, "Autoqa", "Task Analytics QAR");
		objectService().taskPageUiCommonFunctions().homeTab();
		objectService().taskPageUiCommonFunctions().taskOptions();
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");

		objectService().taskPageUiCommonFunctions().inboxThreedot(recordNumber);
		objectService().taskPageUiCommonFunctions().approve();
		objectService().recCreationTransactionUiCommonFunctions().approveSucessfullyTheRecord();

		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Task analytics");
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
		objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Task analytics");
		
		int numberOfSLAbreachesAfterRecCreation = objectService().homeTaskAnalyticsPage()
				.getRecordsCountOfWidget("SLA breaches");
		softAssert.assertEquals(numberOfSLAbreaches + 1, numberOfSLAbreachesAfterRecCreation,
				"Request count should be increased by 1");
		objectService().homeTaskAnalyticsPage().openExpansionViewOfWidgets("SLA breaches");
		objectService().homeTaskAnalyticsPage().verifyExpansionViewWidget("SLA breaches", softAssert);

		softAssert.assertAll();
		
		 
		
		
		
		
		
		
		
		
		
		
		
	}
}

