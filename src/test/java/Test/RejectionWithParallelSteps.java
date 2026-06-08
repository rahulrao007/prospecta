package Test;

import Utils.BasePage;
import Utils.Common;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class RejectionWithParallelSteps extends BasePage {

    Common common;

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRejectionWithParallelStepsTc571(String env) throws Exception {
        
        log("Testcase:[QAA-TC-571] To Verify Rejection within parallel Steps");
        log("Pre condition: Flow should be parallel type and the mentioned scenarios must be configured.");
        SoftAssert softAssert = new SoftAssert();

        // step 1: Initiator step
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_Initiator();

        //  step 2 : parallel requester step
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequester();

        // Step 3: parallel reviewer step
        objectService().loginPage().parallelReviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewer();

        // Step 4 : parallel requester step for rejected record
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequester_myRequest();

        //  Step 5: parallel reviewer step to approve record
        objectService().loginPage().parallelReviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewerV1();

        //   Step 6:  parallel requester approver step
        objectService().loginPage().parallelReqApprover_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReqApprover();
        

        //Step 7:  main reviewer step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoReviewer();

        // step 8: parallel node step1 
        objectService().loginPage().parallelNS1_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS1();

        // Step 9 : parallel node step2 
        objectService().loginPage().parallelNS2_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS2();

        // step 10 : main approver step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoApprover();
        objectService().loginPage().userSignOut();

        softAssert.assertAll();


    }


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRejectionWithParallelStepsTc572(String env) throws Exception {

        log("Testcase:[QAA-TC-572] To Verify Rejection within parallel Steps");

        log("Pre condition: Flow should be parallel type and the mentioned scenarios must be configured.");

        SoftAssert softAssert = new SoftAssert();

        // step 1: Initiator step
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_Initiator();

        //  step 2 : parallel requester step
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequester();

        // Step 3: parallel reviewer step
        objectService().loginPage().parallelReviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewerV1();

        // Step 4:  parallel requester approver step
        objectService().loginPage().parallelReqApprover_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReqApprover();


        //Step 5: parallel two user step
        objectService().loginPage().parallelTwoUser_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelTwoUser();

        //Step 6 :  main reviewer step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoReviewer();

        // step 7: parallel node step1 
        objectService().loginPage().parallelNS1_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS1();

        // Step 8 : parallel node step2 
        objectService().loginPage().parallelNS2_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS2();

        // step 9 : main approver step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoApproverV1();

        // step 10 -11 : verify record is in inbox of both parallel requester and parallel two user
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequesterV1();
        objectService().loginPage().parallelTwoUser_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelTwoUser();

        // step 12 :  approve from parallel requester
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequester();

        // step 13 : approve from parallel reviewer
        objectService().loginPage().parallelReviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewerV1();

        // step 14 : approve from parallel req_approver
        objectService().loginPage().parallelReqApprover_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReqApprover();

        // step 15 : approve from  main reviewer step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoReviewer();

        // step 16: parallel node step1 
        objectService().loginPage().parallelNS1_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS1();

        // Step 17 : parallel node step2 
        objectService().loginPage().parallelNS2_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS2();

        // step 18 : main approver step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoApprover();
        objectService().loginPage().userSignOut();

        softAssert.assertAll();

    }


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRejectionWithParallelStepsTc573(String env) throws Exception {

        log("Testcase:[QAA-TC-573] To Verify Rejection within parallel Steps");

        log("Pre condition: Flow should be parallel type and the mentioned scenarios must be configured.");

        SoftAssert softAssert = new SoftAssert();

        // step 1: Initiator step
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_Initiator();

        //  step 2 : parallel requester step
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequester();

        objectService().loginPage().parallelReviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewerV1();

        //send for correction
        objectService().loginPage().parallelReqApprover_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewerV2();


        // step 3 : parallel two user  (send for correction)
        objectService().loginPage().parallelTwoUser_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewer();

        // step 4 : initiator step

        objectService().loginPage().initiator_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_Initiator_request();

        // step 5 : parallel requester step
        objectService().loginPage().reviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelRequester();

        // Step 6: parallel reviewer step
        objectService().loginPage().parallelReviewer_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReviewerV1();

        // Step 7:  parallel requester approver step
        objectService().loginPage().parallelReqApprover_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelReqApprover();

        objectService().loginPage().parallelTwoUser_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelTwoUser();

        // step 8 : approve from  main reviewer step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoReviewer();

        // step 9: parallel node step1 
        objectService().loginPage().parallelNS1_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS1();

        // Step 10 : parallel node step2 
        objectService().loginPage().parallelNS2_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_ParallelNS2();

        // step 11 : main approver step
        objectService().loginPage().approver_SignIn();
        objectService().parallelRejectionFlow().verifyParallelRejectionInFlow_AutoApprover();
        objectService().loginPage().userSignOut();

        softAssert.assertAll();

    }


}
