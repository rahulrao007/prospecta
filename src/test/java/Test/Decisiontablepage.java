package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import contracts.IObjectService;

public class Decisiontablepage extends BasePage {

	@Test
	@Parameters({ "env", "TC_ID" })
	public void decisionTableFunctionality(String env, String TC_ID) throws Exception {
		IObjectService objectServices = objectService();
		log("Testcase: " + TC_ID);
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().decisiontablepage().verify_Decision_Rule_Creation(softAssert, env);
		String recordNumber = objectService().decisiontablepage().view_ProcessLog_For_That_Record(softAssert);
		objectService().decisiontablepage().verify_Decision_Rule_Creation_With_New_Data(softAssert, recordNumber);
		String secondrecordNumber = objectService().decisiontablepage().view_ProcessLog_For_That_Record_With_New_Data(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().decisiontablepage().send_For_Correction_From_Reviewer(secondrecordNumber ,softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().decisiontablepage().verify_Rejected_Record_Approval_At_Initiator(secondrecordNumber, softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().decisiontablepage().verify_Rejected_Record_Approval_At_Approver(secondrecordNumber, softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().decisiontablepage().view_Process_Logs_App(softAssert,secondrecordNumber);
		objectService().decisiontablepage().summary_Verification(softAssert);
	}
}