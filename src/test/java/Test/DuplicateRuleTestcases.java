package Test;

import Utils.BasePage;
import Utils.Common;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;

public class DuplicateRuleTestcases extends BasePage {

    Common common = new Common(driver);

    /**
     * 1
     * Duplicate Rule -  To Verify Duplicate Rule (Description generator )( For Error )
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyThatExactMatchFuzzyDuplicacyIsWorking(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-476 Duplicate Rule for Error");
        log("Pre condition: Duplicate Rule must be configured");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().verify_The_Error_After_Filling_Duplicate_Value_and_Agian_Correct_That_Value(softAssert);
        String recordNumber = objectService().duplicateRule().view_ProcessLog_for_that_record(softAssert);
//		objectService().duplicateRule().verify_Summary_at_Initiator(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRule().verify_That_Exact_Match_Duplicacy_Is_Working_For_Material_approval_In_Reviwer(recordNumber, softAssert);
        objectService().duplicateRule().verify_Process_Logs_In_Reviewers_Account(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRule().Exact_Match_Duplicacy_Material_Final_approval(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().verify_Summary_at_Initiator_after_approval(softAssert);
        log("Verify Duplicate Rule For Error edit scenario started");
        objectService().duplicateRule().verify_The_Error_After_Filling_Duplicate_Value_After_Edit_in(softAssert);
        objectService().duplicateRule().view_ProcessLog_for_that_record_edit(softAssert);
//		objectService().duplicateRule().verify_Summary_at_Initiator(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRule().verify_That_Exact_Match_Duplicacy_Is_Working_For_Material_approval_In_Reviwer(recordNumber, softAssert);
        objectService().duplicateRule().verify_Process_Logs_In_Reviewers_Account_After_Edit(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRule().Exact_Match_Duplicacy_Material_Final_approval(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().verify_Summary_at_Initiator_after_approval(softAssert);
        //return recordNumber;
    }

    /**
     * 1
     * Duplicate Rule -  To Verify Duplicate Rule for Platform object
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDuplicateRuleForPlatformObjectCreateAndEdit(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-512 Verify Duplicate Rule for Platform object");
        log("Pre condition: Duplicate Rule must be configured");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().add_Duplicate_record_In_Platform_Object_flow(softAssert);
        objectService().duplicateRuleWithRejectionPage().add_New_record_Value_In_Platform_Object(softAssert);
        objectService().duplicateRuleWithRejectionPage().viewProcessLog(softAssert);
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheck(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRuleWithRejectionPage().verify_Duplicate_textChar_Value_from_Reviewer(softAssert);
        objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account_Duplicate_Check(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRuleWithRejectionPage().approve_Record_From_Approvers_Account();
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheckAfterApproval(softAssert);
        //return recordNumber;
        log("change scenario for duplicate rule of platform object is started...");
        objectService().duplicateRuleWithRejectionPage().edit_Duplicate_record_In_Platform_Object_flow(softAssert);
        objectService().duplicateRuleWithRejectionPage().add_New_record_Value_In_Platform_Object_after_Edit(softAssert);
        objectService().duplicateRuleWithRejectionPage().viewProcessLogAfterEditingData(softAssert);
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheckAfterEdit(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRuleWithRejectionPage().verify_Duplicate_textChar_Value_from_Reviewer_after_Edit(softAssert);
        objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account_Duplicate_Check(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRuleWithRejectionPage().approve_Record_From_Approvers_Account();
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheckAfterApprovalAfterEdit(softAssert);
    }

    /**
     * 1
     * Duplicate Rule -  To Verify Edit Duplicate check for Platform object
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verify_Edit_Duplicate_Rule_for_Platform_object(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-397 Verify Duplicate Rule for Platform object");
        log("Pre condition: Duplicate Rule must be configured");
        log("Edit Duplicate check for platform object scenario is started ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().edit_Duplicate_record_In_Platform_Object_flow(softAssert);
        objectService().duplicateRuleWithRejectionPage().add_New_record_Value_In_Platform_Object_after_Edit(softAssert);
        objectService().duplicateRuleWithRejectionPage().viewProcessLogAfterEditingData(softAssert);
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheckAfterEdit(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRuleWithRejectionPage().verify_Duplicate_textChar_Value_from_Reviewer_after_Edit(softAssert);
        objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account_Duplicate_Check(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRuleWithRejectionPage().approve_Record_From_Approvers_Account();
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheckAfterApprovalAfterEdit(softAssert);
        //return recordNumber;
        softAssert.assertAll();
    }

    /**
     * 3
     * Duplicate Rule -  To Verify Duplicate Rule for Warning
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDuplicateRuleForWarningCreateAndEdit(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-479 Duplicate Rule for Warning");
        log("Pre condition: Duplicate Rule must be configured");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().verify_The_Error_After_Filling_Duplicate_Value(softAssert);
        String recordNumber = objectService().duplicateRule().view_ProcessLog_for_that_record(softAssert);
        //objectService().duplicateRule().verify_Summary_at_Initiator(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRule().verify_Warning_Message_In_reviewer_After_apporve(recordNumber, softAssert);
        objectService().duplicateRule().verify_Process_Logs_In_Reviewers_Account(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRule().verify_Warning_Message_in_Approval(recordNumber, softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().verify_Summary_at_Initiator_after_approval_Warning(recordNumber, softAssert);
        log("Edit Duplicate rule for warning is started...");
        objectService().duplicateRule().verify_The_Error_After_Filling_Duplicate_Value_After_Edit(softAssert);
        objectService().duplicateRule().view_ProcessLog_for_that_record_After_Edit(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRule().verify_Warning_Message_In_reviewer_After_apporve(recordNumber, softAssert);
        objectService().duplicateRule().verify_Process_Logs_In_Reviewers_Account_Duplicate_Warning(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRule().verify_Warning_Message_in_Approval(recordNumber, softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().verify_Summary_at_Initiator_after_approval_Warning(recordNumber, softAssert);
        //return recordNumber;
    }

    /**
     * 2
     * Verify that duplicacy check is working at the time of copy event
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verify_That_Duplicacy_Check_Is_Working_At_The_Time_Of_Copy_Event(String env) throws Exception {
        log("Testcase:MDMF-TC-6903");
        log("Pre condition: Duplicate Rule must be configured");
        log("Rule for QAH - Material creation process / SANDBOX - SequentialMaterial");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialCreation().duplicacy_Check_Is_Working_At_The_Time_Of_Copy_Event();
    }

    /**
     * 3
     * Verify that duplicacy check is working at the time of Change event
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verify_That_Duplicacy_Check_Is_Working_At_The_Time_Of_Change_Event(String env) throws Exception {
        log("Testcase:MDMF-TC-6904");
        log("Pre condition: Duplicate Rule must be configured");
        log("Rule for QAH - Material creation process / SANDBOX - SequentialMaterial");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialCreation().verify_Duplicacy_Is_Working_At_Change_Event();
    }

    /**
     * 4
     * Verify that duplicacy check is working at the time of Approval from reviewer
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verify_That_Duplicacy_Check_Is_Working_At_The_Time_Of_Approval_From_Reviewer(String env) throws Exception {
        log("Testcase:MDMF-TC-6905");
        log("Pre condition: Duplicate Rule must be configured for reviewer");
        log("Rule for QAH - Material creation process / SANDBOX - SequentialMaterial");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialCreation().verify_That_Defaults_Are_Working_In_The_Transaction_Screen_According_To_The_User_Configured();
        objectService().loginPage().reviewer_SignIn();
        objectService().materialCreation().check_Duplicacy_Is_Working_At_The_Time_Of_Approval_From_Reviewer();
    }

    /**
     * 5
     * QAA-TC-741: To verify Ignore word functionailty on short description (material master)
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void toVerifyIgnoreWordFunctionalityOnShortDescriptionMaterialMaster(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-741 To verify Ignore word functionality on short description (material master)");
        log("Pre condition: Duplicate Rule must be configured");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().ignore_Word_Creation(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRule().ignore_Word_Reviewer_Approver(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRule().ignore_Word_Reviewer_Approver(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRule().summary_Verification_Ignore_Word(softAssert);
    }

    /**
     * 6
     * QAA-TC-790 To verify ignore word functionailty on text field (platform object)
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void toVerifyIgnoreWordFunctionalityOnTextFieldPlatformObject(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-790 To verify ignore word functionality on text field (platform object)");
        log("Pre condition: Duplicate Rule must be configured");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().ignore_Word_Initiator(softAssert);
        objectService().duplicateRuleWithRejectionPage().viewProcessLog(softAssert);
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheck(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().duplicateRuleWithRejectionPage().ignore_Word_Reviewer(softAssert);
        objectService().duplicateRuleWithRejectionPage().verify_Process_Logs_In_Reviewers_Account_Duplicate_Check(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().duplicateRuleWithRejectionPage().approve_Record_From_Approvers_Account();
        objectService().loginPage().initiator_SignIn();
        objectService().duplicateRuleWithRejectionPage().verifyDetailsOnSummaryPageForDuplicateCheckAfterApproval(softAssert);
    }

    /**
     * Testcase: To verify that user is able to save the duplicate rule with warning [QAA-531] [QAA-TC-796]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDuplicateRuleWithWarningConfiguration(String env) throws Exception {
        String ruleName = "Duplicate_rule_with_warning " + common.current_Date_Time();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().createNewBusinessRuleForDuplicateRuleWithWarning(ruleName);
        objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
        objectService().flowsPageUiCommonFunctions().searchAndSelectFlow("Rules for Automation");
        objectService().materialMaster().goToFlowsAndSelectCreatedBusinessRuleForRulesForAutomationFlow(ruleName);
        objectService().materialMaster().goToRulesForAutomationFlow();
        String automationNumber = objectService().materialMaster().verifyAppliedBusinessRuleOnRulesForAutomationFlowForDuplicateRuleWithWarning();
        objectService().materialMaster().verifyDetailsOnSummaryPageForRuleForAutomationForDuplicateRuleWithWarning(automationNumber);
        objectService().materialMaster().goToFlowsAndDeleteCreatedBusinessRuleForRulesForAutomationFlow(ruleName);
        objectService().materialMaster().editDeleteCreatedNewBusinessRuleForDescriptionRule(ruleName);
    }

    /**
     * Testcase: To verify that user is able to save the duplicate rule with error [QAA-531] [QAA-TC-798]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDuplicateRuleWithErrorConfiguration(String env) throws Exception {
        String ruleName = "Duplicate_rule_with_error " + common.current_Date_Time();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().createNewBusinessRuleForDuplicateRuleWithError(ruleName);
        objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
        objectService().flowsPageUiCommonFunctions().searchAndSelectFlow("Rules for Automation");
        objectService().materialMaster().goToFlowsAndSelectCreatedBusinessRuleForRulesForAutomationFlow(ruleName);
        objectService().materialMaster().goToRulesForAutomationFlow();
        String automationNumber = objectService().materialMaster().verifyAppliedBusinessRuleOnRulesForAutomationFlowForDuplicateRuleWithError();
        objectService().materialMaster().verifyDetailsOnSummaryPageForRuleForAutomationForDuplicateRuleWithError(automationNumber);
        objectService().materialMaster().goToFlowsAndDeleteCreatedBusinessRuleForRulesForAutomationFlow(ruleName);
        objectService().materialMaster().editDeleteCreatedNewBusinessRuleForDescriptionRule(ruleName);
    }
}
