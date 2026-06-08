package Test;
import java.io.IOException;

import Utils.Common;
import Utils.Enums.UserLoginRole;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import Utils.BasePage;
import contracts.IObjectService;
import org.testng.asserts.SoftAssert;
public class VerifyRetentionInCustomFilterTestCases extends BasePage {
    /**
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void Verify_Retention_And_Count_In_Custom_FilterPage(String env) throws InterruptedException, IOException, Exception {
        log("Testcase: AT85-32 cases - tc47, tc48");
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().changeRequestLockingOnUiPage().tasksButtonOnHome();
        objectService().verifyRetentionInCustomFilterPage().retentionFilter();
        objectService().verifyRetentionInCustomFilterPage().validateChipAndPaginationCount();
        softAssert.assertAll();

    }
}

