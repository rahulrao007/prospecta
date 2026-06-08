package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class CountUpdateAgainstTasksIconsTestCases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyCountUpdateAgainstTasksIcons(String env) throws Exception {
		log("Testcase:AT85-184: Count Update against Task Folder test case(AT85-TC-36, AT85-TC-37, AT85-TC-38, AT85-TC-40, AT85-TC-43, AT85-TC-44, AT85-TC-45)");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR,"AT85","QAR Tenant");  
		int updatedCountOfRecordsInInbox = objectService().countUpdateTaskFolderVerificationPage().getCurrentCountOfTotalRecordsInDifferentTasks();
		objectService().countUpdateAgainstTasksIconsPage().convertTotalCountToReadableFormat(updatedCountOfRecordsInInbox);
		objectService().countUpdateAgainstTasksIconsPage().verifyCountAgainstTasks("Inbox",updatedCountOfRecordsInInbox, softAssert);
		objectService().countUpdateTaskFolderVerificationPage().goToDifferentTasksTab("My Tasks");
		int updatedCountOfRecordsInMyTasks = objectService().countUpdateTaskFolderVerificationPage().getCurrentCountOfTotalRecordsInDifferentTasks();
		objectService().countUpdateAgainstTasksIconsPage().verifyCumulativeSumOfInboxAndMyTasks(updatedCountOfRecordsInInbox, updatedCountOfRecordsInMyTasks, softAssert);
		softAssert.assertAll();
	}
}
