package Test;

import Utils.BasePage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;

public class TransformationRuleTestcases extends BasePage {


	/**
	 * 1
	 * To verify transformation rule of type "EMPTY SPACE" with "Remove leading Spaces" on transaction page
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTransformationRuleOfTypeEMPTYSPACEWithRemoveLeadingSpacesOnTransactionPage(String env) throws InterruptedException, IOException, Exception {
		String TC_NO = "QAA-TC-423";
		log("Testcase:QAA-TC-423");
		log("Pre condition: Transformation Rule must be configured with remove leading spaces option for Material description field");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_with_Empty_Space_Initator(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Empty_Space();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Empty_Space();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Empty_Space_ReviewerTwo();
		//softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verify_Edited_Transformation_Rule_EMPTY_SPACE_With_Remove_Leading_Spaces_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Ticket Id:QAA-391");
		log("Pre condition: Transformation Rule must be configured with remove leading spaces option for Material description field");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_with_Empty_Space_Initator(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Empty_Space();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Empty_Space();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		
		//Edit code
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().edit_transformation_rule_empty_space_leading_space(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_edited_record_in_viewprocesslog(softAssert);
		objectService().materialCreation().approve_edit_record_With_Add_Leading_Zero_reviewer();
		
		objectService().loginPage().approver_SignIn();
		//objectService().materialCreation().verify_edited_record_in_viewprocesslog(softAssert);
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Empty_Space_ReviewerTwo();
		//softAssert.assertAll();
	}

	/**
	 * 2
	 * To verify transformation rule of type "EMPTY SPACE" with "Remove trailing Spaces" on transaction page
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test
	@Parameters("env")
	public void verify_Transformation_Rule_Of_Type_EMPTY_SPACE_With_Remove_Trailing_Spaces_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-51");
		log("Pre condition: Transformation Rule must be configured with remove trailing spaces option for Material description field");
		log("Rule for QAH - Material creation process / SANDBOX - SequentialMaterial");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Of_Type_EMPTY_SPACE_With_Remove_Trailing_Spaces_On_Transaction_Page();
	}

	/**
	 * 3
	 * To verify transformation rule of type "EMPTY SPACE" with "Remove trailing Spaces" on transaction page
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test
	@Parameters("env")
	public void verify_Transformation_Rule_Of_Type_EMPTY_SPACE_With_Remove_All_Spaces_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-52");
		log("Pre condition: Transformation Rule must be configured with remove all spaces option for Material description field");
		log("Rule for QAH - Material creation process / SANDBOX - SequentialMaterial");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Of_Type_EMPTY_SPACE_With_Remove_All_Spaces_On_Transaction_Page();
	}

	/**
	 * 4
	 * Verify transformation rule of type "Zero" with "Add leading Zeroes" on transaction page
	 * 
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTransformationRuleOfTypeZeroWithAddLeadingZeroesOnTransactionPage(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-424");
		log("Pre condition: Transformation Rule must be configured with Add leading zeros option");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zeros(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zero();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zero_Approver();
		//softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verify_Edited_Transformation_Rule_Add_Leading_Zeroes_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Ticket Id:QAA-391");
		log("Pre condition: Transformation Rule must be configured with Add leading zeros option");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zeros(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zero();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		
		//edit code
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().edit_transformation_add_leading_zero(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_edited_record_in_leading_Zero_viewprocesslog(softAssert);
		objectService().materialCreation().approve_edit_record_With_Add_Leading_Zero_reviewer();
		
		objectService().loginPage().approver_SignIn();
		//objectService().materialCreation().verify_edited_record_in_leading_Zero_viewprocesslog(softAssert);
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Leading_Zero_Approver();
		//softAssert.assertAll();
	}

	/**
	 * 5
	 * Verify transformation rule of type "Zero" with "Remove leading Zeroes" on transaction page
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test
	@Parameters("env")
	public void verify_Transformation_Rule_Of_Type_Zero_With_Remove_Leading_Zeroes_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-54");
		log("Pre condition: Transformation Rule must be configured with Add leading zeros option");
		log("Rule for QAH - Material creation process / SANDBOX - SequentialMaterial");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().verify_Transformation_Rule_Is_Working_Fine_With_Remove_Leading_Zeros();
		objectService().materialCreation().verify_Remove_Leading_Zeros_From_Description_on_Summary_Page();
	}

	/**
	 * 6
	 * To verify the transformation rule of type "Concatenation" with Separation value on transaction page.
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTransformationRuleOfTypeConcatenationWithSeparationValueOnTransactionPage(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-426/QAA-378");
		log("Pre condition: Transformation Rule must be configured with Type of Concatenation with Separation option: field1: Material description, field2: Gross weight, field3: Authorization group, Target Field: Volume");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		
		objectService().materialCreation().verify_Transformation_Rule_Of_Type_Concatenation_With_Remove_All_Spaces_On_Transaction_Page(softAssert);
		objectService().materialCreation().verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Initiator();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Reviewer();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_Data_is_being_approved_Concatenation_Transformation_Rule_Approver();
		objectService().materialCreation().verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Approver();
		//softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verify_Edited_Transformation_Rule_Concatenation_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Ticket Id:QAA-391");
		log("Pre condition: Transformation Rule must be configured with Add leading zeros option");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		
		objectService().materialCreation().verify_Transformation_Rule_Of_Type_Concatenation_With_Remove_All_Spaces_On_Transaction_Page(softAssert);
		objectService().materialCreation().verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Initiator();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Reviewer();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_Data_is_being_approved_Concatenation_Transformation_Rule_Approver();
		
		//edit code
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().edit_transformation_concatenation();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_edited_record_in_Concatenation_viewprocesslog(softAssert);
		objectService().materialCreation().approve_edit_record_With_Add_Leading_Zero_reviewer();
		
		objectService().loginPage().approver_SignIn();
		//objectService().materialCreation().verify_edited_record_in_Concatenation_viewprocesslog(softAssert);
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Concatenation_Approver();
		//softAssert.assertAll();
	}

	/**
	 * 7
	 * Verify the transformation rule of type "Constant Value" on transaction page
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTheTransformationRuleOfTypeConstantValueOnTransactionPage(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-419");
		log("Pre condition: Transformation Rule must be configured with Constant Value for Material description field: QA");
		log("Rule for QAR - Material creation process ");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().addAuthorized_Group_To_Check_Constant_Value_Transformation_Rule(softAssert);
		objectService().materialCreation().verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule_Reviewer();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule_Approver();
		//softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verify_Edited_Transformation_Rule_Constant_Value_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Ticket Id:QAA-391");
		log("Pre condition: Transformation Rule must be configured with Constant Value for Material description field: QA");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().addAuthorized_Group_To_Check_Constant_Value_Transformation_Rule(softAssert);
		objectService().materialCreation().verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule_Reviewer();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		
		//edit code
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().edit_transformation_constantValue();
		
		objectService().loginPage().reviewer_SignIn();
		//objectService().materialCreation().verify_edited_record_in_constantValue_viewprocesslog(softAssert);
		objectService().materialCreation().approve_edit_record_With_Add_Leading_Zero_reviewer();
		
		objectService().loginPage().approver_SignIn();
		//objectService().materialCreation().verify_edited_record_in_constantValue_viewprocesslog(softAssert);
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Constant_Value_Approver();
		//softAssert.assertAll();
	}
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTheTransformationRuleOfTypeCalculationOnTransactionPage(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-391/QAA-378");
		log("Rule for QAR - Calculation Value");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().addXandY_To_Check_Calculation_Value_Transformation_Rule(softAssert);
		objectService().materialCreation().verify_XandY_To_Check_Calculation_Value_Transformation_Rule();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_XandY_To_Check_Calculation_Value_Transformation_Rule_Reviewer();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_XandY_To_Check_Calculation_Value_Transformation_Rule_Approver();
		//softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void verify_Edited_Transformation_Rule_Calculation_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
		log("Ticket Id:QAA-391");
		log("Pre condition: Calculation Value");
		log("Rule for QAR - Material creation process");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().addXandY_To_Check_Calculation_Value_Transformation_Rule(softAssert);
		objectService().materialCreation().verify_XandY_To_Check_Calculation_Value_Transformation_Rule();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_XandY_To_Check_Calculation_Value_Transformation_Rule_Reviewer();
		
		objectService().loginPage().approver_SignIn();
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		
		//edit code
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().edit_transformation_Calculation();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().materialCreation().verify_edited_record_in_Calculation_viewprocesslog(softAssert);
		objectService().materialCreation().approve_edit_record_With_Add_Leading_Zero_reviewer();
		
		objectService().loginPage().approver_SignIn();
		//objectService().materialCreation().verify_edited_record_in_Calculation_viewprocesslog(softAssert);
		objectService().materialCreation().verify_View_Process_For_A_Record_Approver(softAssert);
		objectService().materialCreation().verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Calculation_Approver();
		//softAssert.assertAll();
	}
	
}
