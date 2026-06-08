package Test;

import java.io.IOException;

import Utils.Common;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class LookUpRuleTestCases extends BasePage {
    Common common = new Common(driver);

    @Test
    @Parameters("env")
    public void verifying_Look_Up_Rule_Same_Dataset(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-377 [QAA-TC-404] Test cases");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialCreation().verify_incorrect_message_is_shown_in_lookup(softAssert);

        objectService().loginPage().reviewer_SignIn();
        objectService().materialCreation().add_data_in_reviewer_and_verify_existing_data(softAssert);

        objectService().loginPage().approver_SignIn();
        objectService().materialCreation().verify_lookUp_in_approver_and_edit_record(softAssert);

        objectService().loginPage().initiator_SignIn();
        objectService().materialCreation().verify_data_in_initiator_lookUp(softAssert);

    }

    /**
     * Testcase: Verify Lookup rule configuration [QAA-531] [QAA-TC-807][QAA-TC-14420][QAA-TC-14421]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyLookupRuleConfiguration(String env) throws Exception {
        log("verify Lookup Rule Configuration [QAA-TC-807/TC-14170/TC-13811]");
        String ruleName = "LookUpRuleWithinDataset " + common.current_Date_Time();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyLookupRuleConfiguration(ruleName);
    }
}
