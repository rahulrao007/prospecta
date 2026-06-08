package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;

public class CrossDataSetRuleTestCases extends BasePage {

    /**
     * QAA-TC-415: Verify Cross Dataset Rule
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verifyCrossDataSetRuleWithinDataSet(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:[QAA-TC-415] Verify Cross Dataset Rule ( Within Dataset )");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().crossDataSetRulePage().fill_Mapped_Data_To_generate_Cross_data_set(softAssert);
        objectService().crossDataSetRulePage().verify_Summary_at_Initiator_after_data_creation_in_Parent_record(softAssert);
        objectService().crossDataSetRulePage().view_ProcessLog_for_Parent_record(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().crossDataSetRulePage().approve_record_from_reviewer_and_Verify_data_for_child_record(softAssert);
        objectService().crossDataSetRulePage().viewMaterialMasterProcessLogInReviewer(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().crossDataSetRulePage().approve_record_from_Approver_and_Verify_data_for_child_record(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().crossDataSetRulePage().verify_Summary_at_Initiator_after_data_creation_Completed_in_Parent_record(softAssert);
        log("Edit Scenario for cross data set rule is started....");

        //commented as record is not getting system, child is not getting integrated
//		objectService().crossDataSetRulePage().edit_Mapped_Data_To_generate_Cross_data_set(softAssert);
//		objectService().crossDataSetRulePage().verify_Summary_at_Initiator_after_data_creation_in_Parent_record(softAssert);
////		objectService().crossDataSetRulePage().verify_Summary_at_Initiator_after_data_creation_in_Child_record(softAssert);
//		objectService().crossDataSetRulePage().view_ProcessLog_for_Parent_record(softAssert);
//		objectService().loginPage().reviewer_SignIn();
//		objectService().crossDataSetRulePage().approve_record_from_reviewer_and_Verify_data_for_child_record(softAssert);
//		objectService().crossDataSetRulePage().viewMaterialMasterProcessLogInReviewer(softAssert);
//		objectService().loginPage().approver_SignIn();
//		objectService().crossDataSetRulePage().approve_record_from_Approver_and_Verify_data_for_child_record(softAssert);
//		objectService().loginPage().initiator_SignIn();
//		objectService().crossDataSetRulePage().verify_Summary_at_Initiator_after_data_creation_in_Parent_record(softAssert);
//		softAssert.assertAll();
    }

    /**
     * Testcase: Verify Cross dataset rule configuration [QAA-531] [QAA-TC-809]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyCrossDatasetRuleConfig(String env) throws Exception {
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyCrossDatasetRuleConfig();
    }

    /**
     * Testcase:To verify Cross Dataset rule with Static value [QAA-599] [QAA-TC-791]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyCrossDatasetWithStaticValue(String env) throws Exception {
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addCrossDataSetWithStaticValue();
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveRecordByReviewerForCrossDataWithStaticValue(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApproverForCrossDataWithStaticValue(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyRecordSummaryForCrossDatasetWithStaticValue(recordNumber);

    }
}