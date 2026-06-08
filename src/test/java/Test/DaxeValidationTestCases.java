package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;

public class DaxeValidationTestCases extends BasePage {
	
	/**
	 * 
	 * QAA-TC-540: Validation using Daxe 
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void validationWithDaxe(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-TC-540] Validation with Daxe");
	    SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeValidationPage().validate_Error_messages_In_Daxe_Flow_at_Initiator(softAssert);
		objectService().daxeValidationPage().view_ProcessLog_for_that_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().daxeValidationPage().validate_Errors_For_Daxe_In_Reviewer(softAssert);
		objectService().daxeValidationPage().viewMaterialMasterProcessLogInReviewer(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().daxeValidationPage().verify_Error_Message_In_Approver(softAssert);
		objectService().daxeValidationPage().viewMaterialMasterProcessLogInApprover(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeValidationPage().verify_Summary_at_Initiator_after_approval(softAssert);
	}
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void validation_with_Daxe_In_Case_of_Change(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-TC-540] Validation with Daxe in case of change");
	    SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeValidationPage().validate_Error_messages_In_Daxe_Flow_at_Initiator(softAssert);
		objectService().daxeValidationPage().view_ProcessLog_for_that_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().daxeValidationPage().validate_Errors_For_Daxe_In_Reviewer(softAssert);
		objectService().daxeValidationPage().viewMaterialMasterProcessLogInReviewer(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().daxeValidationPage().verify_Error_Message_In_Approver(softAssert);
		objectService().daxeValidationPage().viewMaterialMasterProcessLogInApprover(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeValidationPage().verify_Summary_at_Initiator_after_approval(softAssert);
		log("---Validation with DAXE (Change scenario) is Started---");
		objectService().daxeValidationPage().edit_Data_And_Validate_error_Message_in_Initiator(softAssert);
		objectService().daxeValidationPage().view_ProcessLog_for_that_record_after_Edit(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().daxeValidationPage().validate_Errors_For_Daxe_In_Reviewer_After_Edit(softAssert);
		objectService().daxeValidationPage().viewFinalMaterialMasterProcessLogInReviewer(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().daxeValidationPage().approve_the_Record_From_Approver(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeValidationPage().verify_Final_Summary_at_Initiator_after_approval(softAssert);
	}
}
