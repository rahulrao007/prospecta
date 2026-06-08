package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class CountUpdateTaskFolderVerificationTestCases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyCountUpdateTaskFolder(String env) throws Exception {
		log("Testcase:AT85-184: Count Update against Task Folder test case(AT85-TC-36, AT85-TC-37, AT85-TC-38, AT85-TC-40, AT85-TC-43, AT85-TC-44, AT85-TC-45)");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN,"AT85","QAR Tenant");  
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Rejection_flow"); 
		String generateAutomatedNumber= objectService().countUpdateTaskFolderVerificationPage().enterDataInRecord(); 
		String createdRecordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(generateAutomatedNumber); 
		objectService().countUpdateTaskFolderVerificationPage().goToHomeTab(); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Claim"); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Unclaim"); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("Inbox"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Approve"); 
		objectService().countUpdateTaskFolderVerificationPage().clickOnCrossIconForAutoClaim(); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Approve"); 
		objectService().recCreationTransactionUiCommonFunctions().approveSucessfullyTheRecord();
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("Inbox"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Approve"); 
		objectService().countUpdateTaskFolderVerificationPage().sendCreatedRecordForCorrection(); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().performActionsOnCreatedRecord("Delegate");
		objectService().countUpdateTaskFolderVerificationPage().enterDetailsForDelegate();
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks"); 
		int initialCountOfRecordsInInbox = objectService().countUpdateTaskFolderVerificationPage().getCurrentCountOfTotalRecordsInDifferentTasks();
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR,"AT85","QAR Tenant"); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().verifyRecordGotDelegatedSucessfully(createdRecordNumber, softAssert); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("All Tasks"); 
		objectService().countUpdateTaskFolderVerificationPage().searchCreatedRecordInDifferentTasksTabAndClickCorrespondingElipicesIcon(createdRecordNumber);
		objectService().countUpdateTaskFolderVerificationPage().reassignCreatedRecord(); 
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN,"AT85","QAR Tenant"); 
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks"); 
		int updatedCountOfRecordsInInbox = objectService().countUpdateTaskFolderVerificationPage().getCurrentCountOfTotalRecordsInDifferentTasks();
		objectService().countUpdateTaskFolderVerificationPage().verifyTotalCountUpdateInMyTasks(initialCountOfRecordsInInbox, updatedCountOfRecordsInInbox, softAssert);
		softAssert.assertAll();
	}
}
