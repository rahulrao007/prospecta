package Test;

import java.io.IOException;

import Utils.Common;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class DescriptionRuleTestcases extends BasePage {

    Common common = new Common(driver);

    /**
     * 1 Description Rule (Dependency, header data verification, class and attribute
     * change verification)
     *
     * @throws Exception
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void toVerifyDescriptionRuleWithDependency(String env) throws Exception {
        log("Testcase:QAA-TC-554 Description Rule (Dependency, header data verification, class and attribute change verification)");
        log("Pre condition: Description Rule must be configured");
        String excelTab = "QAA-TC-554";
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().description_Rule_Create_Material(softAssert, excelTab);
        objectService().descriptionRulePage().submit_Record(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().reviewer_Step_Verification(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().approver_Verification(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().view_Process_Logs_App(softAssert);
        objectService().descriptionRulePage().summary_Verification(softAssert);
        toVerifyDescriptionRuleWithCopyAndRejection(env);
    }

    /**
     * 2 To Verify the Description rule ( Rejection process at Creation )
     *
     * @throws Exception
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void toVerifyDescriptionRuleWithCopyAndRejection(String env) throws Exception {
        log("Testcase:QAA-TC-551 To Verify the Description rule ( Rejection process at Creation )");
        log("Pre condition: Description Rule must be configured");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().copy_Record(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().copy_Reviewer(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().copy_Approver(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().approve_After_Rejection(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().final_Approval(softAssert, true);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().final_Approval(softAssert, false);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().summary_Verification_Final(softAssert);
    }

    @Parameters("env")
    @Test
    public void verifyInCaseOfDescriptionGeneratorNotActiveUserAbleToEnterShortAndLongDescriptionManually(
            String env) throws Exception {
        log("Testcase:[QAA-TC-558]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().fill_Mapped_Data_To_generate_description_Dataset(softAssert);
        String recordNumber = objectService().descriptionRulePage().view_ProcessLog_For_Record_Created_Manually(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().edit_Data_To_generate_description_Dataset(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().approve_Record_From_ApproverEnd(recordNumber, softAssert);
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDescriptionRuleWithIntegration(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-560");
        log("Pre condition: Description rule must be configured with Integration");
        log("Rule for QAR - Material creation process");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().verify_Description_Rule_Creation(softAssert);
        String recordNumber = objectService().descriptionRulePage().view_ProcessLog_For_That_Record(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().verify_Approve_Record_ByReviewer_ForDescriptionRule(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().verify_Approve_Record_ByApprover_ForDescriptionRule(recordNumber, softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().verify_Summary_At_Initiator(recordNumber, softAssert);
        // editing script
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().edit_Descriptionrule_Integration();
        objectService().descriptionRulePage().verify_Edited_Record_Viewprocesslog(softAssert, recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().verify_Approve_Record_ByReviewer_ForDescriptionRule(recordNumber, softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().verify_Edited_Record_Through_Approver(recordNumber, softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().verify_Summary_At_Initiator(recordNumber, softAssert);
    }

    /**
     * 3 QAA-TC-556: Description Rule (Multilingual)
     *
     * @throws Exception
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void toVerifyDescriptionRuleMultilingual(String env) throws Exception {
        log("Testcase:QAA-TC-556 Description Rule (Multilingual)");
        log("Pre condition: Description Rule must be configured");
        String excelTab = "QAA-TC-556";
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().description_Rule_Create_Material(softAssert, excelTab);
        objectService().descriptionRulePage().create_Multilingual(softAssert);
        objectService().descriptionRulePage().submit_Record(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().descriptionRulePage().reviewer_Multilingual(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().descriptionRulePage().approver_Multilingual(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().descriptionRulePage().processLog_Final(softAssert);
        objectService().descriptionRulePage().summary_Verification(softAssert);
        softAssert.assertAll();
    }

    /**
     * Testcase: To verify user is able to save the Description rule [QAA-531] [QAA-TC-801][QAA-TC-8757/TC-8762/TC-8764/TC-8765/TC-8766/TC-8768/TC-8781/TC-8935]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDescriptionRuleConfiguration(String env) throws Exception {
        log("To verify user is able to save the Description rule [QAA-531] [QAA-TC-801][QAA-TC-8757/TC-8762/TC-8764/TC-8765/TC-8766/TC-8768/TC-8781/TC-8935]");
        String ruleName = "Description_rule_automation_created " + common.current_Date_Time();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().createNewBusinessRuleForDescriptionRule(ruleName);
        objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
        objectService().flowsPageUiCommonFunctions().searchAndSelectFlow("Rules for Automation");
        objectService().materialMaster().goToFlowsAndSelectCreatedBusinessRuleForRulesForAutomationFlow(ruleName);
        objectService().materialMaster().goToRulesForAutomationFlow();
        String automationNumber = objectService().materialMaster().verifyAppliedBusinessRuleOnRulesForAutomationFlow();
        objectService().materialMaster().verifyDetailsOnSummaryPageForRuleForAutomation(automationNumber);
        objectService().materialMaster().goToFlowsAndDeleteCreatedBusinessRuleForRulesForAutomationFlow(ruleName);
        objectService().materialMaster().editDeleteCreatedNewBusinessRuleForDescriptionRule(ruleName);
    }
}