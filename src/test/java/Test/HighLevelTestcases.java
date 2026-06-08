package Test;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;

import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;

import static Page.MyWorkspaceFunctionalityPage.common;

public class HighLevelTestcases extends BasePage {

    /**
     * QAA-TC-469: verifying Material Master Creation WorkFlow 1
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public String verifying_Material_Master_Creation_WorkFlow_1(String env) throws Exception {
        log("Testcase:Workflow 1 [QAA-TC-390][QAA-TC-469][MDMF-TC-11755]Test cases");
//       String recordNumber = "MT00278902";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addNewMaterialMaster();
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusForWorkflow1(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveMaterialCreationByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedSequentialFlowWF1(recordNumber);

        log("---Workflow 1 is completed---");
        return recordNumber;
    }

    /**
     * QAA-TC-462: To Verify Cross Dataset with Auto Extension WorkFlow 3
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifyingCrossDatasetWithAutoExtensionWorkFlow3(String env) throws Exception {
        log("Testcase:Workflow 3[QAA-TC-462]Test cases");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addCrossDataSetExtensionFlow();
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerWorkFlow3(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveMaterialCreationByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
    }

    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifying_Record_Creation_Flow_WorkFlow_9(String env) throws Exception {
        log("Testcase: [QAA-TC-506]Workflow 9 Test cases");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().disableReauthentication();
        objectService().addPlatformObject().addNewPlatformObject();
        objectService().addPlatformObject().viewProcessLog(softAssert);
        objectService().addPlatformObject().verifyDetailsOnSummaryPage(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().addPlatformObject().saveAsDraft();
        objectService().addPlatformObject().approveFromMyRequestsWorkflow9();
        objectService().loginPage().approver_SignIn();
        objectService().addPlatformObject().approveUsingApprover();
        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().goToPlatformObject();
        objectService().addPlatformObject().verifyDetailsOnSummaryPage(softAssert);
        objectService().addPlatformObject().viewProcessLog(softAssert);
        softAssert.assertAll();
    }

    /**
     * QAA-TC-486: Verify Auto Claim Functionality In Case Of Change Scenario
     * for checking purpose you can use static 'System' status record number without running WF1: "000000000925"
     *
     * @param env
     * @throws InterruptedException
     * @throws IOException
     * @throws Exception
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyAutoClaimFunctionalityInCaseOfChangeScenario(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-486");
//         XSSFSheet sheet = Common.getRecordFromExcelSheet("QAA-TC-486");
//         String recordNumber = "MT00278902";
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndSave(recordNumber);
        objectService().materialMaster().viewProcessLogMaterialMasterDataTab(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().autoClaimRecordByApprover(recordNumber);
        objectService().materialMaster().approveRecordFromMyRequestTab(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveSequentialFlowByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-508: To verify Cancel functionality in case of change scenario
     * for checking purpose you can use static 'System' status record number without running WF1: "000000000925"
     *
     * @param env
     * @throws InterruptedException
     * @throws IOException
     * @throws Exception
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyCancelFunctionalityInCaseOfChangeScenario(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-508");
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
        // XSSFSheet sheet = Common.getRecordFromExcelSheet("QAA-TC-508");
        //String recordNumber = sheet.getRow(0).getCell(0).getStringCellValue();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndSave(recordNumber);
        objectService().materialMaster().viewProcessLogMaterialMasterDataTab(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().cancelRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
    }

    /**
     * QAA-TC-511: To verify record Extend to new hierarchies at requestor in case of change scenario
     * for checking purpose you can use static 'System' status record number without running WF1: "000000000925"
     *
     * @param env
     * @throws InterruptedException
     * @throws IOException
     * @throws Exception
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRecordExtendToNewHierarchiesAtRequestorInCaseOfChangeScenario(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-511");
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
        // XSSFSheet sheet = Common.getRecordFromExcelSheet("QAA-TC-511");
//          String recordNumber = "MT00162145";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndExtendNewHierarchiesAndSave(recordNumber);
        objectService().materialMaster().viewProcessLogMaterialMaster();
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewer(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveSequentialFlowByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-484: verify record Change with single hierarchy.
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRecordChangeWithSingleHierarchy(String env) throws Exception {
        log("Testcase[QAA-TC-484]");
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
//        XSSFSheet sheet = Common.getRecordFromExcelSheet("QAA-TC-484");
//          String recordNumber = "MT00254077";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().changeDataPage().updateDataAfterCreating(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().changeDataPage().verifyRequesterChanges(recordNumber);
        objectService().changeDataPage().updateAndApproveStatus();
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveSequentialFlowByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-450: verify Record Creation With Single Hierarchy.
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public String verifyRecordCreationWithSingleHierarchy(String env) throws Exception {
        log("Testcase[QAA-TC-450]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addNewMaterialMasterRecordCreationWithSingleHierarchy();
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerForMaterialMasterRecordCreationWithSingleHierarchy(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        return recordNumber;
    }

    /**
     * QAA-TC-509: To verify Extend functionality to add hierarchy at approver level in case of change scenario
     * for checking purpose you can use static 'System' status record number without running WF1: "000000000925"
     *
     * @param env
     * @throws InterruptedException
     * @throws IOException
     * @throws Exception
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyExtendFunctionalityToAddHierarchyAtApproverLevelInCaseOfChangeScenario(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-509");
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
//           String recordNumber = "MT00294199";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateStorageBinAndSave(recordNumber);
        objectService().materialMaster().viewProcessLogMaterialMasterDataTab(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerWithExtendNewHierarchy(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveSequentialFlowByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-514: To verify record Extend to Multiple hierarchies at requestor in case of change scenario
     * for checking purpose you can use static 'System' status record number without running WF1: "000000000925"
     *
     * @param env
     * @throws InterruptedException
     * @throws IOException
     * @throws Exception
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRecordExtendToMultipleHierarchiesAtRequestorInCaseOfChangeScenario(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-514");
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
//        XSSFSheet sheet = Common.getRecordFromExcelSheet("QAA-TC-514");
//        String recordNumber = "MT00252535";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndExtendMultipleHierarchiesAndSave(recordNumber);
        objectService().materialMaster().viewProcessLogMaterialMaster();
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewer(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveSequentialFlowByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-456: verify Record Creation With Multiple Hierarchy.
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRecordCreationWithMultipleHierarchy(String env) throws Exception {
        log("Testcase[QAA-TC-456]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addNewMaterialMasterRecordCreationWithMultipleHierarchy();
        objectService().materialMaster().viewMaterialMasterProcessLogWithHierarcheyDataAtInitiator(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerForMaterialMasterRecordCreationWithMultipleHierarchy(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-471: verify Extend functionality to add hierarchy at approver level.
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyExtendFunctionalityToAddHierarchyAtInitiatorLevel(String env) throws Exception {
        log("Testcase[QAA-TC-471]");
        String recordNumber = verifyRecordCreationWithSingleHierarchy(env);
        //  String recordNumber = "MM00004548";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().extendHierarchyAtInitiator(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogWithHierarcheyDataAtReviewer(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerForExtendHierarchy(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-393: To verify Discuss (chat) functionality
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public String verifyingDiscussChatFunctionality(String env) throws InterruptedException, Exception, NoSuchElementException {
        log("Testcase:[QAA-TC-393/TC-12729/TC-12730/TC-12732/TC-12738/TC-12743]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
//        String recordNumber = "MT00284146";
        String recordNumber = objectService().materialMaster().add_Sequential_Flow_Record_With_Chat_Data();
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusWithAddingChat(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApproverWithAddingChat(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlowAndVerifyChatFunctionality(recordNumber);
        return recordNumber;
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyingRecordCreationFlowWithReauthentication(String env) throws Exception {
        log("Testcase:[QAA-TC-457] To verify Re-authentication while taking action on record");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().enableReauthentication();
        objectService().addPlatformObject().addNewPlatformObjectWithReauthentication();
        objectService().addPlatformObject().viewProcessLogInReauthentication(softAssert);
        objectService().addPlatformObject().verifyDetailsOnSummaryPage(softAssert);

        objectService().loginPage().reviewer_SignIn();
        objectService().addPlatformObject().saveAsDraft();
        objectService().addPlatformObject().approveFromMyRequestsWithReauthentication();

        objectService().loginPage().approver_SignIn();
        objectService().addPlatformObject().approveUsingApproverWithReauthentication();

        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().goToPlatformObject();
        objectService().addPlatformObject().verifyDetailsOnSummaryPage(softAssert);
        objectService().addPlatformObject().viewProcessLogInReauthentication(softAssert);
        objectService().addPlatformObject().disableReauthentication();
        //softAssert.assertAll();
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifySaveAsDraftFunctionalityInCaseOfChange(String env) throws Exception {
        log("QAA-TC-487: To verify Save as draft functionality in case of change");
        String recordNumber = verifying_Material_Master_Creation_WorkFlow_1(env);
//        XSSFSheet sheet = Common.getRecordFromExcelSheet("QAA-TC-487");
//        String recordNumber = "MT00170322";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().updateExistingRecordAndSaveAsDraft(recordNumber);
        objectService().materialMaster().approveRecordFromMyRequestTab(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewer(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveSequentialFlowByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-452: To Verify Defaults and Restrictions
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDefaultsForHeaderHierarchyAndGrid(String env) throws Exception {
        log("Testcase:[QAA-TC-452]");
        objectService().loginPage().goToURL(env);
//        String recordNumber = "MT00236972";
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().verifyDefaultsForHeaderHierarchyAndGrid();
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveRecordForVerifyDefaultsByReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApproverForDefaults(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlowOfDefaults(recordNumber);
    }


    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifyThatIfTheRecordIsRejectedBySelectingAStepItsMovingToTheSelectedInitiatorStepWorkFlow4(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:Workflow 4 [QAA-TC-472] Test cases");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().verifying_Material_Master_Creation_WorkFlow_4();
        objectService().materialMaster().viewMaterialMasterProcessLogWithProcessFlowDia(recordNumber);
        objectService().materialMaster().approve_Request_from_Requestor(recordNumber);

        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerForWF4(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);

        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approver_reject(recordNumber);

        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().approve_Request_from_initiator_After_Correction(recordNumber);
        objectService().materialMaster().approve_Request_from_Requestor(recordNumber);

        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewer2ForWF4(recordNumber);

        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approve_Request_from_Approver(recordNumber);
        objectService().materialMaster().view_Process_Log_After_approval(recordNumber);
    }

    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifyThatIfTheRecordIsRejectedBySelectingAStepItsMovingToTheSelectedRequestorStepWorkFlow4(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:Workflow 4 [QAA-TC-473] Test cases");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().verifying_Material_Master_Creation_WorkFlow_4();
        objectService().materialMaster().viewMaterialMasterProcessLogWithProcessFlowDia(recordNumber);
        objectService().materialMaster().approve_Request_from_Requestor(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerForWF4(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approver_reject_to_requestor(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().approve_Request_from_requestor_After_Correction(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewer2ForWF4(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approve_Request_from_Approver(recordNumber);
        objectService().materialMaster().view_Process_Log_After_approval(recordNumber);

    }

    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifyThatTheUserApprovesTheRecordUsingSpecificUserIdTheRecordWillDirectlyMoveToTheApproverStepWorkFlow4(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:Workflow 4 [QAA-TC-474] Test cases");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().reviewer2_SignIn();
        String recordNumber = objectService().materialMaster().verifying_Material_Master_Creation_WorkFlow_4();
        objectService().materialMaster().viewMaterialMasterProcessLogWithProcessFlowDia(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approver_reject(recordNumber);
        objectService().loginPage().reviewer2_SignIn();
        objectService().materialMaster().approve_Request_from_initiator_After_Correction(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approve_Request_from_Approver(recordNumber);
        objectService().materialMaster().view_Process_Log_After_approval(recordNumber);

    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyInboxFunctionalityUnderTaskList(String env) throws Exception {
        log("QAA-TC-510: To Verify the Inbox functionality under task list");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String record = objectService().homePage().clickOnDue();
        //   objectService().homePage().clickOnStar();
        objectService().homePage().clickOnSentOn1(softAssert, record);
        objectService().homePage().verifySentOnFilter(softAssert);
        objectService().homePage().selectRequestedBy();
        String recordNumber = objectService().homePage().getRecordNumberFromInbox();
        objectService().homePage().searchRecordInInbox(recordNumber);
        objectService().materialMaster().viewProcessLogMaterialMaster();
        objectService().materialMaster().autoApproveFromInbox(recordNumber);
        recordNumber = objectService().homePage().getRecordNumberFromInbox();
        objectService().homePage().verifyConfigureView();
        objectService().materialMaster().cancelRecordFromInbox(recordNumber);

        objectService().loginPage().reviewer_SignIn();
        recordNumber = objectService().homePage().getRecordNumberFromInbox();
        objectService().materialMaster().claimStatusFromInbox(recordNumber);

        objectService().loginPage().approver_SignIn();
        recordNumber = objectService().homePage().getRecordNumberFromInbox();
        objectService().materialMaster().claimStatusFromInbox(recordNumber);
        //  softAssert.assertAll();
    }

    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifyThatTheUserAbleToFindThatIfFieldValueIsGreaterThan5000ThenRecordWillMoveToReviewer2StepWorkflow4(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:Workflow 4 [QAA-TC-460] Test cases");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().add_Material_Master_Creation_For_TC_460();
        objectService().materialMaster().approve_Material_Master_Creation(recordNumber);
        String reviewer = objectService().materialMaster().viewMaterialMasterProcessLogForWF4(recordNumber);
        objectService().materialMaster().verify_Reviewer_In_460(reviewer);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveStatusByReviewerAndApproverForWF4(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveStatusByReviewerAndApproverForWF4(recordNumber);
        objectService().materialMaster().viewProcessLogAndVerifyRecordMoveToMDOToSAP(recordNumber);

    }

    @Test(groups = {"smoke", "core_regression"})
    @Parameters("env")
    public void verifyThatTheUserAbleToFindThatIfFieldValueIsLessThan5000ThenRecordWillMoveToReviewer1StepWorkflow4(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:Workflow 4 [QAA-TC-470] Test cases");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().add_Material_Master_Creation_For_TC_470();
        objectService().materialMaster().approve_Material_Master_Creation(recordNumber);
        String reviewer = objectService().materialMaster().viewMaterialMasterProcessLogForWF4(recordNumber);
        objectService().materialMaster().verify_Reviewer_In_470(reviewer);
        objectService().loginPage().reviewer2_SignIn();
        objectService().materialMaster().approvingStatusByReviewerAndApproverForWF4(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approvingStatusByReviewerAndApproverForWF4(recordNumber);
        objectService().materialMaster().viewProcessLogAndVerifyRecordMoveToMDOToSAP(recordNumber);

    }

    @Test
    @Parameters("env")
    public void verifyUserAbleToOnboardAutomatedPartners(String env) throws Exception {
        SoftAssert softAssert = new SoftAssert();
        log("QAA-TC-517:- To verify that user able to onboard automated Partners.");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().addressMaintenancePage().createAutoInvitePartner();
        objectService().addressMaintenancePage().viewProcessLog(recordNumber);
        objectService().loginPage().reviewer2_SignIn();
        objectService().addressMaintenancePage().approveFromSPLRoleUser(recordNumber);
//        objectService().addressMaintenancePage().viewProcessLogOfRejectedRecord(recordNumber);
        objectService().addressMaintenancePage().verifyEmailReceived(driver);
        objectService().addressMaintenancePage().invitedUserSignup(driver);
        objectService().addressMaintenancePage().goToInbox();
        objectService().addressMaintenancePage().approveFromInvitedUser(recordNumber);
//        objectService().addressMaintenancePage().handleAccessDeniedPopUp();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().approver_SignIn();
        objectService().addressMaintenancePage().approveFromApprover(recordNumber);
        objectService().addressMaintenancePage().viewProcessLog(recordNumber);
//        objectService().addressMaintenancePage().handleAccessDeniedPopUp();
//        objectService().addressMaintenancePage().approveByPartner();
//        objectService().addressMaintenancePage().goToCompleted();
//        objectService().addressMaintenancePage().viewProcessLog(recordNumber);
//        objectService().addressMaintenancePage().handleAccessDeniedPopUp();
        objectService().loginPage().initiator_SignIn();
        objectService().addressMaintenancePage().goToAddressMaintenance();
        objectService().addressMaintenancePage().verifySystemStatus(softAssert, recordNumber);
        softAssert.assertAll();
    }

    /**
     * QAA-TC-431: verify Dependency Rule
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public String verify_Dependency_Rule(String env) throws Exception {
        log("Dependency rule creation[QAA-TC-431]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addNewMaterialMasterRecordCreationForDependencyRule();
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().verifyAndApproveRecordByReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
        return recordNumber;
    }

    /**
     * QAA-TC-431: verify Dependency Rule with change scenario
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verifyDependencyRuleChangeScenario(String env) throws Exception {
        log("Dependency rule change scenario[QAA-TC-431]");
//        String recordNumber = "MT00305450";
        String recordNumber = verify_Dependency_Rule(env);
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editCreatedRecordOfDependencyRule(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().editCreatedRecordOfDependencyRuleAtReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().editCreatedRecordOfDependencyRuleAtApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    /**
     * QAA-TC-475: verify User Define Rule
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verifyUserDefineRule(String env) throws Exception {
        log("Testcase[QAA-TC-475]");
//          String recordNumber = "MM00056040";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addNewMaterialMasterToVerifyUserDefineRule();
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().verifyAndApproveRecordByReviewerForUserDefineRule(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        log("Creation done for user defined rule");
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editCreatedRecordOfUserDefineRule(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().verifyAndApproveRecordByReviewerForUserDefineRuleInChangeScenario(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedFlow(recordNumber);
    }

    @Test
    @Parameters("env")
    public void verifyGridFieldProperties(String env) throws Exception {
        SoftAssert softAssert = new SoftAssert();
        log("QAA-TC-530: To verify grid field properties");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().addNewPlatformObjectGrid();
        objectService().addPlatformObject().verifyUniqueRowInGrid();
        objectService().addPlatformObject().duplicateRow(1);
        objectService().addPlatformObject().exportFile();
        //	objectService().addPlatformObject().uploadFileMac();
        objectService().addPlatformObject().uploadFile();
        objectService().addPlatformObject().verifyDuplicateDataValidation();
        objectService().addPlatformObject().updateExportedRecord();
//		objectService().addPlatformObject().uploadFileMac1();
        objectService().addPlatformObject().uploadFile();
        objectService().addPlatformObject().addToExportedRecord();
//		objectService().addPlatformObject().uploadFileMac1();
        objectService().addPlatformObject().uploadFile();
        objectService().addPlatformObject().applyfilter(softAssert);
        objectService().addPlatformObject().applyfilterExpansionView(softAssert);
        objectService().addPlatformObject().verifySearchInExpansionView(softAssert, 5);
        objectService().addPlatformObject().verifySort(softAssert);
        objectService().addPlatformObject().inlineEdit();
        objectService().addPlatformObject().goToNextPage();
        objectService().addPlatformObject().deleteRow();
        objectService().addPlatformObject().submitAndSaveTheRecord(softAssert);
        //  objectService().addPlatformObject().deleteAllGridRecords();
        //   softAssert.assertAll();
    }

    /**
     * QAA-395: verify Email Notification In Rejection
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters({"env"})
    public void verifyEmailNotificationInRejection(String env) throws Exception {
        log("Testcase[QAA-395] [QAA-TC-619]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_Yopmail_SignIn();
        String recordNumber = objectService().materialMaster().addNewMaterialMasterToVerifyEmailNotification();
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotification(recordNumber);
        objectService().loginPage().reviewer_Yopmail_SignIn();
        objectService().materialMaster().reviewerRejectRecordAndSendToRequesterForCorrection(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotificationAfterRecordRejected(recordNumber);
        objectService().materialMaster().verifyEmailInYopMail("automate_ini@yopmail.com");
        objectService().loginPage().initiator_Yopmail_SignIn();
        objectService().materialMaster().correctAndApproveRecordFromInitiatorAndReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotification(recordNumber);
        objectService().loginPage().reviewer_Yopmail_SignIn();
        objectService().materialMaster().correctAndApproveRecordFromInitiatorAndReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotification(recordNumber);
        objectService().loginPage().approver_Yopmail_SignIn();
        objectService().materialMaster().approverRejectRecordAndSendToReviewerForCorrection(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotificationAfterRecordRejected(recordNumber);
        objectService().materialMaster().verifyEmailInYopMail("automate_rev@yopmail.com");
        objectService().loginPage().reviewer_Yopmail_SignIn();
        objectService().materialMaster().correctAndApproveRecordFromInitiatorAndReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotification(recordNumber);
        objectService().loginPage().approver_Yopmail_SignIn();
        objectService().materialMaster().correctAndApproveRecordFromInitiatorAndReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForEmailNotificationByApprover(recordNumber);
        objectService().materialMaster().verifyEmailInYopMail("hardik_init@yopmail.com");
    }

    /**
     * QAA-TC_547: verify Record Creation with external lookup field
     *
     * @throws Exception
     */
    @Test
    @Parameters({"env"})
    public String verify_Record_Creation_With_External_Lookup_Field(String env) throws Exception {
        log("Testcase[QAA-TC-547]");
        //  String recordNumber = "BP000434";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().businessPartnerPage().addNewMaterialMasterToVerifyExternalLookupField();
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().businessPartnerPage().approveRecordByReviewer(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().businessPartnerPage().approverSendRecordForCorrectionToReviewer(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLogForRejectedRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().businessPartnerPage().approveRecordByReviewerAfterRejectedByApprover(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().businessPartnerPage().approverRecordByApprover(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        return recordNumber;
    }

    /**
     * QAA-TC_548: verify Record Creation And Change Scenario with external lookup field
     *
     * @throws Exception
     */
    @Test
    @Parameters({"env"})
    public void verifyRecordCreationAndChangeScenarioWithExternalLookupField(String env) throws Exception {
        log("Testcase[QAA-TC-548]");
        String recordNumber = verify_Record_Creation_With_External_Lookup_Field(env);
//          String recordNumber = "BP004125";
        log("Record Creation Completed");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().businessPartnerPage().editNewCreatedRecordForExternalLookup(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().businessPartnerPage().approverRecordByReviewerInChangeScenario(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().businessPartnerPage().approverRecordByApprover(recordNumber);
        objectService().businessPartnerPage().viewBusinessPartnerProcessLog(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().businessPartnerPage().viewSummaryOfCompletedRecord(recordNumber);

    }

    @Test
    @Parameters("env")
    public void verifyEditGridFieldProperties(String env) throws Exception {
        SoftAssert softAssert = new SoftAssert();
        log("QAA-TC-543/QAA-TC-2385: Change in Grid: To verify change on grid");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().createGridRecordForEdit();
        objectService().addPlatformObject().viewProcessLog(softAssert);
        objectService().addPlatformObject().verifyGridRecordDetailsOnSummaryPage(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().addPlatformObject().approveGridRecordFromMyRequests();
        objectService().loginPage().approver_SignIn();
        objectService().addPlatformObject().approveUsingApprover();

        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().goToPlatformObject();
        objectService().addPlatformObject().verifyGridRecordDetailsOnSummaryPage(softAssert);
        objectService().addPlatformObject().viewProcessLog(softAssert);
        objectService().addPlatformObject().editGridRecord();
        objectService().addPlatformObject().duplicateRow(2);
        objectService().addPlatformObject().exportFile();
        objectService().addPlatformObject().deleteAllGridRecords();
        objectService().addPlatformObject().uploadFile();
        objectService().addPlatformObject().verifyDuplicateDataValidation();
        objectService().addPlatformObject().deleteAllGridRecords();
        objectService().addPlatformObject().updateExportedRecord();
        objectService().addPlatformObject().uploadFile();
        objectService().addPlatformObject().verifyRowCount(softAssert, 2);
        objectService().addPlatformObject().deleteAllGridRecords();
        objectService().addPlatformObject().addToExportedRecord();
        objectService().addPlatformObject().uploadFile();
        objectService().addPlatformObject().verifyRowCount(softAssert, 3);
        objectService().addPlatformObject().applyfilter(softAssert);
        objectService().addPlatformObject().applyfilterExpansionView(softAssert);
        objectService().addPlatformObject().verifySearchInExpansionView(softAssert, 2);
        objectService().addPlatformObject().verifySort(softAssert);
        objectService().addPlatformObject().inlineEdit();
        objectService().addPlatformObject().saveGridRecord();

        objectService().loginPage().reviewer_SignIn();
        objectService().addPlatformObject().approveUsingReviewerInbox();

        objectService().loginPage().approver_SignIn();
        objectService().addPlatformObject().approveUsingApprover();

        objectService().loginPage().initiator_SignIn();
        objectService().addPlatformObject().viewProcessLogCompletedRecord(softAssert);
        objectService().addPlatformObject().verifyGridRecordDetailsOnSummaryPage(softAssert);
        softAssert.assertAll();
    }

    /**
     * QAA-TC_519: Verify Cross Dataset Rule Material to Hers Creation
     *
     * @throws Exception
     */
    @Test
    @Parameters({"env"})
    public String verify_Cross_Dataset_Rule_For_Material_To_Hers_Creation(String env) throws Exception {
        log("Testcase[QAA-TC-519/13531/13532/13533]");
        objectService().loginPage().goToURL(env);
//        String recordNumber = "MT00301802";
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().addMaterialMasterToVerifyCrossDataSet();
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().verifyTheCrossDataSetRecordByReviewer(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().verifyTheCrossDataSetRecordByApprover(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheHERSDataForCrossDataSet(recordNumber);
        objectService().materialMaster().verifyTheCrossDataSetCreatedInHERSDataset();
        return recordNumber;
    }

    /**
     * QAA-TC_519: Verify Cross Dataset Rule Material to Hers Change
     *
     * @throws Exception
     */
    @Test
    @Parameters({"env"})
    public void verifyCrossDatasetRuleForMaterialToHersChange(String env) throws Exception {
        log("Testcase[QAA-TC-519] verify Cross Dataset Rule For Material To Hers Change");
        String recordNumber = verify_Cross_Dataset_Rule_For_Material_To_Hers_Creation(env);
//           String recordNumber = "MT00298928";
//        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        log("Record Creation Completed");
        objectService().materialMaster().verifyRecordChangeProcessMaterialMasterToHERS(recordNumber);
//        objectService().materialMaster().verifyChildRecordInTheSummaryAfterChange(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveRecordByReviewerInChangeForCrossDataSetRule(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveRecordByApproverInChangeForCrossDataSetRule(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyRecordSummaryInTheSummaryAfterChange(recordNumber);
        objectService().materialMaster().verifyTheCrossDataSetCreatedInHERSDatasetAfterChnage();
    }

    /**
     * Testcase:[Creation] verify data restriction only allow extension to new org level exactly one [QAA-TC-550]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public String verifyDataRestrictionOnlyAllowExtensionToNewOrgLevelsExactlyOne(String env) throws Exception {
        log("Testcase:verify data restriction only allow extension to new org level exactly one [QAA-TC-550]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
//        String recordNumber ="MT00299127";
        String recordNumber = objectService().materialMaster().verifyRestrictionsAtHierarchyLevelAndSaveRecord("Hierarchy_v1");
        objectService().materialMaster().viewProcessLogForNewRecordRestrictionsAtHierarchyLevel(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveNewlyRecordFromReviewer(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Restriction_Record(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyRecordFromApprover(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRestrictionRecord(recordNumber);
        log("Creation process done");
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndSavev1(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Restriction_Record(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().updateExistingRecordAndApproveFromRevV1(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Restriction_Record(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyChangedRecordByApproverV1(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheRecordSummaryAfterChangeCompletedOfTC550WithV1(recordNumber);
        return recordNumber;

    }

    /**
     * Testcase:[Creation] Verify data restriction: Only allow extension to new org level - At least one [QAA-TC-552]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public String verify_Data_Restriction_Only_Allow_Extension_To_New_Org_Levels_At_Least_One(String env) throws Exception {
        log("Testcase:verify data restriction only allow extension to new org level At Least One [QAA-TC-552/MDMF-TC-10126]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
//        String recordNumber = "MT00299098";
        String recordNumber = objectService().materialMaster().verifyRestrictionsAtHierarchyLevelAndSaveRecordV2("Hierarchy_v2");
        objectService().materialMaster().viewProcessLogForNewRecordRestrictionsAtHierarchyLevel(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveNewlyRecordFromReviewerV2(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Restriction_Record(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyRecordFromApproverV2(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRestrictionRecord(recordNumber);
        log("Creation done");
        return recordNumber;
    }

    /**
     * Testcase:[Change] Verify data restriction: Only allow updates for existing org levels - At most one [QAA-TC-553]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataRestrictionOnlyAllowExtensionToNewOrgLevelsAtMostOne(String env) throws Exception {
        log("Testcase:[Creation/Change]To verify data restriction Only allow extension to new org levels - At most one [QAA-TC-553]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
//         String recordNumber = "MT00300446";
        String recordNumber = objectService().materialMaster().verifyRestrictionsAtHierarchyLevelAndSaveRecordAtMostOne();
        objectService().materialMaster().viewProcessLogForNewRecordRestrictionsAtHierarchyLevel(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveNewlyRecordFromReviewerAtMostOne(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Restriction_Record_At_Most_One(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyRecordFromApproverAtMostOne(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForNewRestrictionRecord(recordNumber);
        log("Creation process done");
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdatHierarchyAndSaveRecordForHierarchyV3(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveChangedRecordFromReviewerAtMostOne(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Record_At_Most_One(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveChangedRecordFromApproverAtMostOne(recordNumber);
        objectService().materialMaster().view_Process_Log_For_Restriction_Record_After_Approver(recordNumber);

    }

    /**
     * Testcase:[Change] Verify data restriction: Only allow updates for existing org levels - Exactly one [QAA-TC-559]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataRestrictionOnlyAllowUpdatesForExistingOrgLevelsExactlyOne(String env) throws Exception {
        log("Testcase:[Change] verify data restriction Only allow updates for existing org levels - Exactly one [QAA-TC-559]");
        String recordNumber = verify_Data_Restriction_Only_Allow_Extension_To_New_Org_Levels_At_Least_One(env);
//          String recordNumber = "MT00300447";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchyAndSaveRecordForHierarchyV4(recordNumber);
        objectService().materialMaster().viewProcessLogForNewRecordRestrictionsAtHierarchyLevelV4(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveNewlyChangedRecordFromReviewerV4(recordNumber);
        objectService().materialMaster().view_Process_Log_In_Progress_Folder_For_Restriction_Record(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyChangedRecordFromApproverV4(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForChangedRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().viewSummaryForCompletedChangedFlowV4(recordNumber);

    }

    /**
     * Testcase:[Change] Verify data restriction: Only allow updates for existing org levels - At least one [QAA-TC-561]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataRestrictionOnlyAllowUpdatesForExistingOrgLevelsAtLeastOne(String env) throws Exception {
        log("Testcase:[Change] Verify data restriction: Only allow updates for existing org levels - At least one [QAA-TC-561]");
        String recordNumber = verify_Data_Restriction_Only_Allow_Extension_To_New_Org_Levels_At_Least_One(env);
//          String recordNumber = "MT00300448";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchyAndSaveRecordForHierarchyV5Initiator(recordNumber);
        objectService().materialMaster().viewProcessLogForNewRecordOfEditedOrg0001(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().updateExistingRecordWith0002PlantAndApproveFromRevV5(recordNumber, "BIN REV");
        objectService().materialMaster().viewProcessLogForNewRecordOfEditedOrg0002(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyChangedRecordByApproverV5(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForChangedRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheRecordSummaryAfterChangeCompletedOfTC561WithV5(recordNumber);
    }

    /**
     * Testcase:[Change] - verify data restriction Only allow updates for existing org levels - At most one [QAA-TC-562]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataRestrictionOnlyAllowUpdatesForExistingOrgLevelsAtMostOne(String env) throws Exception {
        log("Testcase:[Change] Verify data restriction: Only allow updates for existing org levels - At Most one [QAA-TC-562]");
        String recordNumber = verify_Data_Restriction_Only_Allow_Extension_To_New_Org_Levels_At_Least_One(env);
        //  String recordNumber = "MM00020527";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchyAndSaveRecordForHierarchyV6AtInitiator(recordNumber);
        objectService().materialMaster().viewMaterialMasterProcessLogForChangedRecord(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchyAndSaveRecordForHierarchyV6AtReviewer(recordNumber);
        objectService().materialMaster().viewProcessLogForNewRecordOfEditedOrg0001(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchy002AndSaveRecord(recordNumber, "BIN APP");
        objectService().materialMaster().viewMaterialMasterProcessLogForChangedRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheRecordSummaryAfterChangeCompletedOfTC561WithV5(recordNumber);
    }

    /**
     * Testcase:[Change] - To verify data restriction - Allow extension or updates for org levels - At least one [QAA-TC-564]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataRestrictionAllowExtensionOrUpdatesForOrgLevelsAtLeastOne(String env) throws Exception {
        log("Testcase:[Change] To verify data restriction - Allow extension or updates for org levels - At least one [QAA-TC-564]");
        String recordNumber = verify_Data_Restriction_Only_Allow_Extension_To_New_Org_Levels_At_Least_One(env);
//            String recordNumber = "MT00255817";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchyAndSaveRecordForHierarchyV8AtInitiator(recordNumber);
        objectService().materialMaster().viewProcessLogForNewRecordOfEditedOrg0001(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().updateTheExistingRecordAndApproveFromReviewerV8(recordNumber, "BIN REV");
        objectService().materialMaster().viewProcessLogForEditedRecordFromInProgresssOrg0004(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().updateTheExistingRecordAndApproveFromApproverV8(recordNumber, "BIN APP");
        objectService().materialMaster().viewMaterialMasterProcessLogForChangedRecord(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheRecordSummaryAfterChangeCompletedForV8(recordNumber);
    }

    /**
     * Testcase:[Change] - To verify data restriction "Allow extension or updates to org levels - At Most One" [QAA-TC-566]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataRestrictionAllowExtensionOrUpdatesToOrgLevelsAtMostOne(String env) throws Exception {
        log("Testcase:[Change] To verify data restriction Allow extension or updates to org levels - At Most One [QAA-TC-566]");
        String recordNumber = verify_Data_Restriction_Only_Allow_Extension_To_New_Org_Levels_At_Least_One(env);
//           String recordNumber = "MT00299106";
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().editExistingRecordAndUpdateHierarchyAndSaveRecordForHierarchyV9AtInitiator(recordNumber);
        objectService().materialMaster().viewProcessLogForNewRecordOfEditedOrg0001(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().updateTheExistingRecordAndApproveFromReviewerV9(recordNumber, "BIN REV");
        objectService().materialMaster().viewMaterialMasterProcessLogForChangedRecord(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().updateTheExistingRecordAndApproveFromApproverV9(recordNumber, "BIN APP");
        objectService().materialMaster().viewProcessLogForEditedRecordFromInProgresssOrg0004(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheRecordSummaryAfterChangeCompletedForV9(recordNumber);
    }

    /**
     * Testcase:[Creation] To verify data restriction "Allow View Only" [QAA-TC-567]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public String verifyDataRestrictionAllowViewOnly(String env) throws Exception {
        log("Testcase:verify Data Restriction Allow View Only [QAA-TC-567]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().verifyRestrictionsAtHierarchyLevelAndSaveRecord("Hierarchy_v10");
        objectService().materialMaster().viewProcessLogForNewRecordRestrictionsAtHierarchyLevel(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approveNewlyRecordFromReviewerV10(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().materialMaster().approveNewlyRecordFromReviewerV10(recordNumber);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyTheRecordSummaryForV10(recordNumber);
        log("Creation process done");
        return recordNumber;
    }

    /**
     * Testcase: To verify dropdown Sync functionality is working [QAA-TC-565]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDropdownSyncFunctionalityIsWorking(String env) throws Exception {
        log("Testcase: To verify dropdown Sync functionality is working [QAA-TC-565/QAA-TC-12634/QAA-TC-12636/TC-12637/QAA-TC-12642/QAA-TC-12644/TC-12720/TC-12721/TC-12722/TC-12724/TC-12725/TC-12726/13463/13464]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator2_SignIn();
        objectService().materialMaster().verifyDropdownSyncFunctionality();
        objectService().materialMaster().goToMaterialMasterSection();
        objectService().dataPageUiCommonFunctions().editCurrentDataset();
        objectService().dropdownUploadpage().createField("List");
        String fieldName = objectService().datasetReferenceConfigurationPage().enterFieldNameAndSaveField("List");
        objectService().materialMaster().verifyUserAbleToUseOptionToDownloadTemplateAndUploadDropdownsUsingCsvIn3Dots(fieldName);
    }

    /**
     * Testcase: To verify delta sync "Sync now" functionality [QAA-TC-568]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDeltaSyncSyncNowFunctionality(String env) throws Exception {
        log("Testcase: To verify delta sync Sync now functionality [QAA-TC-568]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator2_SignIn();
        String sapNumber = objectService().materialMaster().verifyDeltaSyncSyncNowFunctionality();

        // QAA-TC-739
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().to_Verify_Change_Process_From_MDO_On_Delta_Sync_Record();
    }

    /**
     * Testcase: To verify delta sync "Schedule" functionality [QAA-TC-569]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDeltaSyncScheduleFunctionality(String env) throws Exception {
        log("Testcase: To verify delta sync Schedule functionality [QAA-TC-569]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator2_SignIn();
        objectService().materialMaster().verifyDeltaSyncScheduleFunctionality();
    }

    /**
     * Testcase: To verify Filters are working when importing records through delta sync [QAA-TC-570]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyFiltersAreWorkingWhenImportingRecordsThroughDeltaSync(String env) throws Exception {
        log("Testcase: To verify Filters are working when importing records through delta sync [QAA-TC-570]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator2_SignIn();
        objectService().materialMaster().verifyDeltaSyncFilterFunctionality();
    }

    /**
     * Testcase: To verify Data Quality Matrix Creation [QAA-TC-579]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDataQualityMatrixCreation(String env) throws Exception {
        log("Testcase: To verify Data Quality Matrix Creation [QAA-TC-579/TC-4842]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyDataQualityMatrixCreation();
    }

    /**
     * Testcase: To Verify that Data Quality is generating for the Matrix configured for all Success BR status [QAA-TC-598]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyThatDataQualityIsGeneratingForTheMatrixConfiguredForAllSuccessBRStatus(String env) throws Exception {
        log("Testcase: To Verify that Data Quality is generating for the Matrix configured for all Success BR status [QAA-TC-598]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String recordNumber = objectService().materialMaster().create_Single_Step_Flow_For_Success_Records(automationNumber);
        objectService().materialMaster().viewDataQualityLogsForMaterialMasterRecord(recordNumber);
    }

    /**
     * Testcase: To Verify that Data Quality is generating for the Matrix configured for all Error BR status [QAA-TC-602]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyThatDataQualityIsGeneratingForTheMatrixConfiguredForAllErrorBRStatus(String env) throws Exception {
        log("Testcase: To Verify that Data Quality is generating for the Matrix configured for all Error BR status [QAA-TC-602]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String recordNumber = objectService().materialMaster().create_Single_Step_Flow_For_Error_Records(automationNumber);
        objectService().materialMaster().viewDataQualityLogsForMaterialMasterRecord(recordNumber);
    }

    /**
     * Testcase: To Verify that Data Quality is generating for the Matrix configured for some Error and some Success BR status [QAA-TC-603]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyThatDataQualityIsGeneratingForTheMatrixConfiguredForSuccessAndErrorBRStatus(String env) throws Exception {
        log("Testcase: To Verify that Data Quality is generating for the Matrix configured for some Error some Success BR status [QAA-TC-603]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String recordNumber = objectService().materialMaster().create_Single_Step_Flow_For_Success_And_Error_Records(automationNumber);
        objectService().materialMaster().viewDataQualityLogsForMaterialMasterRecord(recordNumber);
    }

    @Test
    @Parameters("env")
    public void openOffice365(String env) throws Exception {
        objectService().loginPage().goToURL(env);
        // objectService().addPlatformObject().loginToMicrosoftOfficeWeb();
        //     objectService().addPlatformObject().goToXfuseQAR();
        objectService().addPlatformObject().readAndWriteOnlineExcel();
        //objectService().loginPage().initiatorSignInForExcelWeb();
    }

    /**
     * Testcase: To verify delta sync "Sync now" functionality change excel[QAA-TC-739]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Delta_Sync_Sync_Now_Functionality_change_excel(String env) throws Exception {
        log("Testcase: To verify delta sync Sync now functionality change excel[QAA-TC-739]");
        SoftAssert softAssert = new SoftAssert();

        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator2_SignIn();

        String sapNumber = objectService().materialMaster().verifyDeltaSyncSyncNowFunctionality();

        String exlUrl = env + "_exl_cnt";
        objectService().loginPage().goToURL(exlUrl);
        objectService().loginPage().ofc365_Login();
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToWindow(1);
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
        objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
        objectService().onlineExcelConnectPage().selectFlow("Quick Integration Excel", softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().clickImportData(softAssert);
        objectService().onlineExcelConnectPage().applySapNumberFilterSapNumber(softAssert, sapNumber);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        boolean addNewPlant = objectService().onlineExcelConnectPage().initialCutoverOldValuesValues(softAssert);
        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
        objectService().onlineExcelConnectPage().deleteAllCookies();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().onlineExcelConnectPage().verify_After_Excel_initialCutover(addNewPlant, softAssert);

    }

    /**
     * Testcase: Verify "Dataset, roles & permissions, Business rules, flows & Defaults" movement through packages [QAA-TC-611]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDatasetRolesPermissionsBusinessRulesFlowsAndDefaultsMovementThroughPackages(String env) throws Exception {
        log("Testcase: Verify Dataset, roles & permissions, Business rules, flows & Defaults movement through packages [QAA-TC-611]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String packageName = common.generateRandomChars(5);
        String packageNameForDataset = common.generateRandomChars(10);
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().buildYourOwnPackageAndPublishForMaterialMasterDataset(packageNameForDataset);
        objectService().materialMaster().verify_Jobs_Status();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().getPublishedPackageForMaterialMasterDataset(packageNameForDataset);
        objectService().materialMaster().verify_Jobs_Status();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().verifyImportedPackageForMaterialMasterDataset(packageNameForDataset);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().build_Your_Own_Package_And_Publish(packageName);
        objectService().materialMaster().verify_Jobs_Status();
        objectService().loginPage().initiator_SignIn_Test_Package_Import();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().verify_Import_Package_In_Other_Tenant(packageName);
        objectService().materialMaster().verify_Jobs_Status();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().verify_Imported_Package(packageName);
        objectService().materialMaster().verify_BusinessRule_On_MaterialMaster();
    }

    /**
     * Testcase: Verify "Dataset, roles & permissions" movement through packages [QAA-TC-612]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDatasetRolesPermissionsMovementThroughPackages(String env) throws Exception {
        log("Testcase: Verify Dataset, roles & permissions movement through packages [QAA-TC-612]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String roleName = common.generateRandomChars(5);
        String packageName = common.generateRandomChars(5);
        String createFromExistingPackage = "movingRuleDescriptionFlowFromQarToSand";
        objectService().materialMaster().go_To_Roles_And_Permissions_Page();
        objectService().materialMaster().create_A_New_Role(roleName);
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().createAndEditPackageFromExistingPackageAndSave(createFromExistingPackage);
        objectService().materialMaster().build_Your_Own_Package_And_Publish_With_Role_Name_Discard_Button_Verification(packageName, roleName);
        objectService().materialMaster().build_Your_Own_Package_And_Publish_With_Role_Name(packageName, roleName);
        objectService().materialMaster().verify_Jobs_Status();
        objectService().materialMaster().verifyJobStatusFilter();
        objectService().loginPage().initiator_SignIn_Test_Package_Import();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().verify_Import_Package_In_Other_Tenant(packageName);
        objectService().materialMaster().verify_Jobs_Status();
        objectService().materialMaster().go_To_Packages_Page();
        objectService().materialMaster().verify_Imported_Package(packageName);
        objectService().materialMaster().go_To_Roles_And_Permissions_Page();
        objectService().materialMaster().verify_Created_Role_In_Other_Tennat(roleName);
    }

    /**
     * Testcase:To verify plant column is visible in Valuation and Storage in export functionality [MDMF-TC-11421]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyValuationAndStorageDataExportFunctionality(String env) throws Exception {
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyValuationAndStorageDataExportFunctionality();
    }

    /**
     * Testcase:To verify scheduling a scope functionality [QAA-618]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDeltaSyncScopeFunctionality(String env) throws Exception {
        log("Testcase: To verify scheduling a scope functionality[QAA-618][MDMF-TC-8990/8991/8992/8993/8995/TC-8080]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator2_SignIn();
        objectService().materialMaster().verifyDeltaSyncScopeFunctionality();
    }

    /**
     * Testcase:Verify Creation/Deletion of New Role[MDMF-884][QAA-TC-12758/QAA-TC-13338/QAA-TC-13346/QAA-TC-13347/QAA-TC-13472]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyNewRoleCreationDeletionInRolesAndPermissions(String env) throws Exception {
        log("Testcase:Verify Creation/Deletion of New Role[MDMF-884][QAA-TC-12758/QAA-TC-13338/QAA-TC-13346/QAA-TC-13347/QAA-TC-13472]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        String roleName = common.generateRandomCharsWithSpecialChars(40);
        objectService().materialMaster().go_To_Roles_And_Permissions_Page();
        objectService().materialMaster().paginationInRolesAndPermissionsPage();
        objectService().materialMaster().createNewRoleWithPrivilegesAndDataRestrictions(roleName);
        objectService().materialMaster().searchCreatedNewRole(roleName);
        objectService().materialMaster().verifyGivenPrivilegesForCreatedNewRole();
      //From now onward user won't able to delete role from the roles and permissions as shared by Tripti (MDMF-25529)
//        objectService().materialMaster().deleteCreatedRole();

    }

    /**
     * Testcase:Verify Email Templates Scenario[MDMF-8790][QAA-TC-8660/QAA-TC-8661/QAA-TC-8662/QAA-TC-8663/QAA-TC-8664/QAA-TC-8673/QAA-TC-8674]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyEmailTemplateScenario(String env) throws Exception {
        log("Testcase:Verify Email Templates Scenario[MDMF-8790][QAA-TC-8660/QAA-TC-8661/QAA-TC-8662/QAA-TC-8663/QAA-TC-8664/QAA-TC-8673/QAA-TC-8674/ QAA-TC-4468 / QAA-TC-4469 / QAA-TC-4470 / QAA-TC-4493]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        String emailName = common.generateRandomChars(10);
        objectService().materialMaster().goToEmailTemplatePage();
        objectService().materialMaster().verifyStaticAttachmentScenarioWithWorkflowTemplate(emailName);
        objectService().materialMaster().searchCreatedEmailTemplateForWorkflowType(emailName);
        objectService().materialMaster().deleteCreatedEmailTemplate();
        objectService().materialMaster().verifyEmailTemplateScenario(emailName);
        objectService().materialMaster().verifyEmailTemplateForAlreadyCreatedInvitePartnerTemplate(emailName);
        objectService().materialMaster().searchCreatedEmailTemplate(emailName);
        objectService().materialMaster().deleteCreatedEmailTemplate();
    }

    /**
     * Testcase:Verify role assignment for display data and manage data for New Role[MDMF-CY-125][MDMF-TC-10418]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyRoleAssignmentForDisplayDataAndManageDataForNewRole(String env) throws Exception {
        log("Testcase:Verify role assignment for display data and manage data for New Role [MDMF-CY-125][MDMF-TC-10418][QAA-TC-14088/TC-14091]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        String roleName = common.generateRandomChars(10);
        objectService().materialMaster().go_To_Roles_And_Permissions_Page();
        objectService().materialMaster().createNewRoleForDisplayAndManageData(roleName);
        objectService().materialMaster().searchCreatedNewRole(roleName);
        objectService().materialMaster().verifyDataPrivilegesRestrictionForDisplayAndManageData(roleName);
//        objectService().materialMaster().deleteCreatedRole();
    }

    /**
     * MDMF-TC-10382: Create or update child record using Daxe and verify date created and modified are coming correctly for Transformation daxe for child Creation flow
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public String createOrUpdateChildRecordUsingDaxeAndVerifyDateCreatedAndModifiedAreComingCorrectly(String env) throws Exception {
        log("Testcase:Transformation daxe for child Creation flow [MDMF-TC-10382]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().goToTransformationDaxeForChildCreationFlow();
        objectService().materialMaster().creationOfTransformationDaxeForChildCreationFlow();
        objectService().materialMaster().verifyStatusOfCreatedRecordAtInitiatorForTransformationDaxeForChildCreationFlow();
        objectService().materialMaster().viewProcessLogOfCreatedRecordAtInitiatorForTransformationDaxeForChildCreationFlowForParentRecord();
        objectService().materialMaster().viewProcessLogOfCreatedRecordAtInitiatorForTransformationDaxeForChildCreationFlowForSecondRecord();
        objectService().materialMaster().verifySummaryOfRecordAtInitiatorForTransformationDaxeForChildCreationFlowForParentRecord();
        objectService().materialMaster().copyAndSubmitParentRecordFromCreatedRecordAtInitiatorForTransformationDaxeForChildCreationFlow();
        objectService().materialMaster().verifyStatusOfCopiedRecordAtInitiatorForTransformationDaxeForChildCreationFlow();
        objectService().materialMaster().viewProcessLogOfCopiedRecordAtInitiatorForTransformationDaxeForChildCreationFlowForFirstRecord();
        objectService().materialMaster().viewProcessLogOfCreatedRecordAtInitiatorForTransformationDaxeForChildCreationFlowForSecondRecord();
        return env;
    }

    /**
     * MDMF-TC-11361: Verify the Deletion feature for Data Reference fields
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verifyDeletionFeatureForDataReferenceFields(String env) throws Exception {
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().goToOrganizationTabAndSelectMaterialMasterDataset();

    }

    /**
     * MDMF-TC-10450: To verify if static values are being translated into user selected language from user profile section
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verifyIfStaticValuesAreBeingTranslatedIntoUserSelectedLanguageFromUserProfileSection(String env) throws Exception {
        log("MDMF-TC-10450/12753/12754/12755/12756/12757: To verify if static values are being translated into user selected language from user profile section");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
        objectService().materialMaster().goToLanguageAndChangeLanguageFromEnglishToSpanish();

    }

    /**
     * MDMF-TC-11372:Verify that if the user has added the UOM (Unit of Measurement) in the description generator, then the value of UOM should be stored at every step.
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void VerifyIfTheUserHasAddedTheUOMInTheDescriptionGeneratorThenUOMShouldBeStoredAtEveryStep(String env) throws Exception {
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().gotToClassificationWithIntegrationFlow();
        objectService().materialMaster().creationOfClassificationWithIntegrationFlow();
        String recordNumber = objectService().materialMaster().searchAndViewTheStatusOfRecordForClassificationWithIntegrationFlowAtInitiator();
        objectService().materialMaster().viewProcessLogMaterialMasterDataTab(recordNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().materialMaster().approverRecordForClassificationWithIntegrationFlowAtReviewer(recordNumber);
    }

    /**
     * QAA-TC-8665: To verify that users will be able to add dynamic data to the email body by using forward slash
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test
    @Parameters("env")
    public void verify_Users_Will_Be_Able_To_Add_Dynamic_Data_To_The_Email_Body_By_Using_Forward_Slash(String env) throws Exception {
        log("Testcase:To verify that users will be able to add dynamic data to the email body by using forward slash[QAA-TC-8665/QAA-TC-8676]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        String tempName = common.generateRandomChars(10);
        objectService().materialMaster().goToEmailTemplatePage();
        objectService().materialMaster().verifyEmailTemplateScenario(tempName);

    }

    /**
     * Testcase:To verify that Summary of the child record is visible on the transaction screen [QAA-TC-15663]
     *
     * @param env
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public String verifySummaryOfChildRecordIsVisibleOnTheTransactionScreenForParentAndChildIntegration(String env) throws Exception {
        log("To verify that Summary of the child record is visible on the transaction screen [QAA-TC-15663]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().goToMaterialMasterSection();
        String recordNumber = objectService().materialMaster().recordCreationForParentAndChildIntegration("recordNumber");

        return recordNumber;
    }

    @Test
    @Parameters("env")
    public void verify_That_On_Job_Completion_If_Some_Combinations_Failed_To_Download_Send_Notification(String env) throws Exception {
        log("Testcase: To verify that On Job completion, if some combinations failed to download, send a notification [QAA-TC-14110]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().settingUiCommonFunctions().goToOrganizationPage();
        objectService().settingUiCommonFunctions().goToDataManagementPage();
        objectService().settingUiCommonFunctions().searchAndExportDataOnDataManagementPage("Scenarios of platform objects");
        objectService().materialMaster().exportDataFromDataManagementTab();
        softAssert.assertAll();
    }

    @Test
    @Parameters("env")
    public void verify_Adding_Update_Profile_Image_Of_The_User_And_Basic_Details(String env) throws Exception {
        log("Testcase: To ven [QAA-TC-12448/TC-12764/TC-12766/TC-12774 - verify Adding Update Profile Image Of The User and basic details]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER,"Configuration Tenant");
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().settingUiCommonFunctions().uploadProfileImage(softAssert);
        objectService().settingUiCommonFunctions().verifyingFieldsOnPersonalDetailsScreen();
        objectService().settingUiCommonFunctions().verifyEmailAndPhoneNumberFieldOnPersonalDetailScreen();
        softAssert.assertAll();
    }

}