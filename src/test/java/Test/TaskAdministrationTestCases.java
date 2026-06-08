package Test;

import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class TaskAdministrationTestCases extends BasePage{
	
	@Test
	@Parameters("env")
	public void verifyFirstTask(String env) throws Exception {
		log("TC=QAA-TC-539 Login to Initiator");
		SoftAssert softAssert = new SoftAssert();
		
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().taskAdministrationPage().create_Record_Initiator_User(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().taskAdministrationPage().claim_Record_User_Reviewer(softAssert);
		
		objectService().loginPage().admin_User_SignIn();
		objectService().taskAdministrationPage().admin_User_Task_Reassignment(softAssert, false);
		objectService().loginPage().reviewer2_SignIn();
		objectService().taskAdministrationPage().approve_Reassigned_Task_From_Reviewer_Step_With_Changes(softAssert, false);
		objectService().loginPage().reviewer_SignIn();
		objectService().taskAdministrationPage().approve_Reassigned_Record_From_Reviewer(softAssert,false);
		
		objectService().loginPage().approver_SignIn();
		objectService().taskAdministrationPage().approving_Record_From_Approver_With_Changes(softAssert, false);
		objectService().loginPage().initiator_SignIn();
		objectService().taskAdministrationPage().triggering_Change_Process_For_System_Record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().taskAdministrationPage().claim_Record_User_Reviewer(softAssert);
		objectService().loginPage().admin_User_SignIn();
		objectService().taskAdministrationPage().admin_User_Task_Reassignment(softAssert, true);
		objectService().loginPage().reviewer2_SignIn();
		objectService().taskAdministrationPage().approve_Reassigned_Task_From_Reviewer_Step_With_Changes(softAssert, true);
		objectService().loginPage().reviewer_SignIn();
		objectService().taskAdministrationPage().approve_Reassigned_Record_From_Reviewer(softAssert,false);
		objectService().loginPage().approver_SignIn();
		objectService().taskAdministrationPage().approving_Record_From_Approver_With_Changes(softAssert, true);
//		softAssert.assertAll();
	}

	/**
	 * Testcase: MDMF-TC-6375: To verify that user able to apply the filters of task assigned to the users[QAA-617]
	 *
	 * @param env
	 * @return
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verify_That_User_Able_To_Apply_The_Filters_Of_Task_Assigned_To_The_Users(String env) throws Exception {
		log("Testcase: MDMF-TC-6375 To verify that user able to apply the filters of task assigned to the users[QAA-617]");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().taskAdministrationPage().verify_That_User_Able_To_Apply_The_Filters_Of_Task_Assigned_To_The_Users();
	}
	/**
	 * Testcase: MDMF-TC-6377: To verify that user able to unclaim multiple records[QAA-617]
	 *
	 * @param env
	 * @return
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verify_That_User_Able_To_Unclaim_Multiple_Records(String env) throws Exception {
		log("Testcase: MDMF-TC-6377 verify that user able to unclaim multiple records[QAA-617]");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().taskAdministrationPage().verify_That_User_Able_To_Unclaim_Multiple_Records();
	}

	/**
	 * Testcase: MDMF-TC-6379 To verify that user able to assign one or more then one task or multiple task from one us[QAA-617]
	 *
	 * @param env
	 * @return
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verify_That_User_Able_To_Assign_One_Or_More_Task_From_One_User_To_Another_User(String env) throws Exception {
		log("Testcase: MDMF-TC-6379 To verify that user able to assign one or more then one task or multiple task from one user to another user[QAA-617]");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().taskAdministrationPage().verify_That_User_Able_To_Assign_One_Or_More_Task_From_One_User_To_Another_User();
	}

}
