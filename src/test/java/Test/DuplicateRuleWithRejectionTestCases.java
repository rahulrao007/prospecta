package Test;

import Utils.BasePage;
import Utils.Common;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;

public class DuplicateRuleWithRejectionTestCases extends BasePage {

	/**
	 * 1
	 * Duplicate Rule - To Verify that exact match duplicity is working
	 * 
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyDuplicateRuleWithRejectionForPlatformObject(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-TC-518] Verify Duplicate Rule with Rejection for Platform object");
		log("Pre condition: Duplicate Rule must be configured");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().duplicateRuleWithRejectionPage().add_Duplicate_record_In_Platform_Object(softAssert);
		objectService().duplicateRuleWithRejectionPage().add_New_record_Value_In_Platform_Object(softAssert);
		objectService().duplicateRuleWithRejectionPage().viewProcessLogDuplicateRejectionRule(softAssert);
		objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPage(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().duplicateRuleWithRejectionPage().add_Duplicate_textChar_Value_from_Reviewer();
		objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account(softAssert);
		
		objectService().loginPage().approver_SignIn();
		objectService().duplicateRuleWithRejectionPage().send_For_Correction_From_Approval(softAssert);
		
		objectService().loginPage().initiator_SignIn();
		objectService().duplicateRuleWithRejectionPage().update_TextChar_value_from_Initiator(softAssert);
		objectService().duplicateRuleWithRejectionPage().view_ProcessLog_after_Updating_Data_From_Initiator(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().duplicateRuleWithRejectionPage().verify_Data_In_Reviewer_After_Correction(softAssert);
		objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account_After_Correction(softAssert);
		
		objectService().loginPage().approver_SignIn();
		objectService().duplicateRuleWithRejectionPage().verify_Record_after_Correction_from_approval(softAssert);
		objectService().duplicateRuleWithRejectionPage().view_ProcessLog_after_Approval_from_Approvers_Account(softAssert);
		
	}
	
	/**
	 * 1
	 * Duplicate Rule - To Verify that exact match duplicity is working in change case
	 * 
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test
	@Parameters("env")
	public void Verify_Edit_Duplicate_Rule_with_Rejection_for_Platform_object(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-TC-518] Verify Edit Duplicate Rule with Rejection for Platform object");
		log("Pre condition: Duplicate Rule must be configured");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().duplicateRuleWithRejectionPage().edit_Duplicate_record_In_Platform_Object(softAssert);
		objectService().duplicateRuleWithRejectionPage().add_New_record_Value_In_Platform_Object_after_Edit_rejection_rule(softAssert);
		objectService().duplicateRuleWithRejectionPage().viewProcessLogAfterEditingData(softAssert);
		objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPage(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().duplicateRuleWithRejectionPage().add_Duplicate_textChar_Value_from_Reviewer();
		objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().duplicateRuleWithRejectionPage().send_For_Correction_From_Approval(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().duplicateRuleWithRejectionPage().update_TextChar_value_from_Initiator(softAssert);
		objectService().duplicateRuleWithRejectionPage().view_ProcessLog_after_Updating_Data_From_Initiator(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().duplicateRuleWithRejectionPage().verify_Data_In_Reviewer_After_Correction(softAssert);
		objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account_After_Correction(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().duplicateRuleWithRejectionPage().verify_Record_after_Correction_from_approval(softAssert);
		objectService().duplicateRuleWithRejectionPage().view_ProcessLog_after_Approval_from_Approvers_Account(softAssert);
		
	}

}
