package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import contracts.IObjectService;

public class DelegatingRecordTestCases extends BasePage {

	@Test
	@Parameters({ "env", "TC_ID" })
	public void delegateFunctionality574(String env, String TC_ID) throws Exception {
		IObjectService objectServices = objectService();
		log("Testcase: " + TC_ID + "/TC-13926");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().delegatingRecordPage().verify_default_values_and_create_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().delegatingRecordPage().claim_and_delegate_from_reviewer(softAssert, false);
		objectService().delegatingRecordPage().approve_Record_From_Reviewer_Step_With_Changes(softAssert, false ,objectServices);
		objectService().loginPage().approver_SignIn();
		objectService().delegatingRecordPage().approve_From_Approver_With_Changes(softAssert, false);
		objectService().loginPage().initiator_SignIn();
		objectService().delegatingRecordPage().verify_Status_Of_Record_Completed(softAssert,objectServices);
		objectService().inviteUserAndPartnersPage().signOut(false);
//		softAssert.assertAll();
	}

	@Test
	@Parameters({ "env", "TC_ID" })
	public void email_Notification_Triggered_Functionality_Test(String env, String TC_ID) throws Exception {
		log("Testcase: " + TC_ID);
		SoftAssert softAssert = new SoftAssert();
		IObjectService objectServices = objectService();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().delegatingRecordPage().verify_default_values_and_create_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().delegatingRecordPage().claim_and_delegate_from_reviewer(softAssert, false);
		objectService().delegatingRecordPage().email_Trigerred_To_delegated_User(softAssert,objectServices);
		objectService().inviteUserAndPartnersPage().signOut(false);
		softAssert.assertAll();
	}

	@Test
	@Parameters({ "env", "TC_ID" })
	public void chatFunctionalityTest(String env, String TC_ID) throws Exception {
		log("Testcase: " + TC_ID);
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		IObjectService objectServices = objectService();
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().delegatingRecordPage().verify_default_values_and_create_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().delegatingRecordPage().claim_and_delegate_from_reviewer(softAssert, false);
		objectService().delegatingRecordPage().chat_Verification_For_delegated_User(softAssert,objectServices);
		objectService().inviteUserAndPartnersPage().signOut(false);
		softAssert.assertAll();
	}

	@Test
	@Parameters({ "env", "TC_ID" })
	public void verifyUnauthorizedFunctionalityTest(String env, String TC_ID) throws Exception {
		log("Testcase: " + TC_ID + "/TC-13928");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		IObjectService objectServices = objectService();
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().delegatingRecordPage().verify_default_values_and_create_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().delegatingRecordPage().claim_and_delegate_from_reviewer(softAssert, true);
		objectService().delegatingRecordPage().unauthorize_Delegated_User_Dataset_verify(softAssert,objectServices);
//		objectService().inviteUserAndPartnersPage().signOut(false);
		softAssert.assertAll();
	}

	@Test
	@Parameters({ "env", "TC_ID" })
	public void rejectRecordFunctionalityTests(String env, String TC_ID) throws Exception {
		IObjectService objectServices = objectService();
		log("Testcase: " + TC_ID);
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().delegatingRecordPage().verify_default_values_and_create_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().delegatingRecordPage().claim_and_delegate_from_reviewer(softAssert, false);
		objectService().delegatingRecordPage().approve_Record_From_Reviewer_Step_With_Changes(softAssert, false, objectServices);
		objectService().loginPage().approver_SignIn();
		objectService().delegatingRecordPage().approve_From_Approver_With_Changes(softAssert, true);
		objectService().delegatingRecordPage().approve_Record_From_Reviewer_Step_With_Changes(softAssert, true, objectServices);
		objectService().loginPage().approver_SignIn();
		objectService().delegatingRecordPage().approve_From_Approver_With_Changes(softAssert, false);
		objectService().loginPage().initiator_SignIn();
		objectService().delegatingRecordPage().verify_Status_Of_Record_Completed(softAssert,objectServices);
		objectService().inviteUserAndPartnersPage().signOut(false);
		softAssert.assertAll();
	}
}