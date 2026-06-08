package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;

public class SaveAsDraftTestcases extends BasePage {


    /**
     * Save As Draft Functionality
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifySaveAsDraftFunctionality(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-71-TC-392");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().saveAsDraftPage().add_New_Material_Master_For_Qaa71();
        objectService().saveAsDraftPage().view_ProcessLog_for_that_record();
        objectService().loginPage().reviewer_SignIn();
        objectService().saveAsDraftPage().save_As_Draft_From_Reviewers_Account(softAssert);
        objectService().saveAsDraftPage().view_ProcessLog_for_that_record_After_Approve_Record_From_Reviewer(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().saveAsDraftPage().verify_Save_Draft_Functionality_From_Approvers_Account(softAssert);
        objectService().saveAsDraftPage().view_ProcessLog_of_Data_After_Approval(softAssert);
        softAssert.assertAll();

    }

}