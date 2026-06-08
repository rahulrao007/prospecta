package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class MyWorkspaceFunctionalityTestCases extends BasePage{

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void userIsAbleToAddExistingDashboardToTheHomePage(String env) throws Exception {
		
		//Initial step
		log("[QAA-TC-425]test case ID");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().approver_SignIn();
		objectService().myWorkSpace().checkPrivilegeForDashboard(softAssert);
		driver.manage().deleteAllCookies();
		objectService().loginPage().initiator_SignIn();
		//this method is for verifying the user should be able to pin dashboards
		objectService().myWorkSpace().ClickOnPlusIconInMyWorkspace(softAssert);
		objectService().myWorkSpace().selectTheDashboardFromTheList(softAssert);
		objectService().myWorkSpace().checkDashboardWidget(softAssert);
		
		softAssert.assertAll();
	}
	
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void creatingDashboardFromHomepage(String env) throws Exception {
		
		Boolean haveCollabratorAccess = false;
		Boolean addingCollabrator = true;
		String collabratorName = "";
		
		log("[QAA-TC-432] Test case ID");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().myWorkSpace().creatingDashboardFromTheHomepage(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().myWorkSpace().checkDashboardVisibleToOtherUserWithoutAccess(softAssert, haveCollabratorAccess);
		
		objectService().loginPage().initiator_SignIn();
		collabratorName = objectService().myWorkSpace().addOrRemoveCollabrator(softAssert, addingCollabrator, collabratorName);
		log("collabratorName -> "+collabratorName);
		
		addingCollabrator = false;
		haveCollabratorAccess = true;
		
		objectService().loginPage().reviewer_SignIn();
		objectService().myWorkSpace().checkDashboardVisibleToOtherUserWithoutAccess(softAssert, haveCollabratorAccess);
		
		objectService().loginPage().initiator_SignIn();
		collabratorName = objectService().myWorkSpace().addOrRemoveCollabrator(softAssert, addingCollabrator, collabratorName);
		
		haveCollabratorAccess = false;
		objectService().loginPage().reviewer_SignIn();
		objectService().myWorkSpace().checkDashboardVisibleToOtherUserWithoutAccess(softAssert, haveCollabratorAccess);
		
		softAssert.assertAll();
	}
	
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserIsAbleToRemoveDashboardFromHomepage(String env) throws Exception {
		
		log("[QAA-TC-455] Test case ID");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().myWorkSpace().verifyDashboardFunctionality(softAssert);
		objectService().myWorkSpace().deleteNewlyCreatedDashboard(softAssert);
		softAssert.assertAll();
		
	}
	
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void rearrangeDashboardsByShuffling(String env) throws Exception {
		
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().myWorkSpace().reArrangePinnedDashboard(softAssert);
		softAssert.assertAll();
	}
	
	
}
