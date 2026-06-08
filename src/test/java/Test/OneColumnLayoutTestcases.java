package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class OneColumnLayoutTestcases extends BasePage {

    /**
     * One column Layout Functionality
     * Material Master Module
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyOneColumnLayoutFunctionality(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-74-TC-416");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().oneColumnLayout().verify_All_the_fields_should_be_visible_as_one_column_layout(softAssert);
        objectService().oneColumnLayout().view_ProcessLog_for_that_record(softAssert);
        objectService().oneColumnLayout().verify_OneColumn_layout_In_Summary(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().oneColumnLayout().verify_One_Column_Data_Layout_from_reviewver(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().oneColumnLayout().verify_One_Column_Data_Layout_from_Approver(softAssert);
        objectService().oneColumnLayout().view_ProcessLog_of_Data_After_Approval(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().oneColumnLayout().verify_One_Column_Data_Layout_In_Initiator_Summary_After_Approval(softAssert);
        softAssert.assertAll();
    }

}