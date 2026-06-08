package Test;

import java.io.IOException;
import Utils.Enums.UserLoginRole;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import Utils.BasePage;
import org.testng.asserts.SoftAssert;
import static Page.MyWorkspaceFunctionalityPage.common;

public class VerifyChangeLockingInMdoRestTestCases extends BasePage {

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_Change_Request_Locking_Using_MdoRest(String env) throws InterruptedException, IOException, Exception {
        log("Testcase: AT85 TC-64");
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");

        SoftAssert softAssert = new SoftAssert();

        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("CR locking parent");

        objectService().oneViewPage().clickOnNewRecord();
        objectService().verifyChangeLockingInMdoRestPage().searchFlow();
        String AutomateNumber = objectService().verifyChangeLockingInMdoRestPage().fillValues();
        objectService().changeRequestLockingOnUiPage().clickOnSubmit();

        String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(AutomateNumber);
        objectService().changeRequestLockingOnUiPage().clickOnHomeTab();
        objectService().changeRequestLockingOnUiPage().tasksButtonOnHome();
        objectService().homePage().searchRecordInInbox(recordNumber);
        objectService().changeRequestLockingOnUiPage().approveTheRecord();

        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("CR locking parent");
        objectService().changeRequestLockingOnUiPage().editTheRecord();
        objectService().verifyChangeLockingInMdoRestPage().clickOnEditFlow();

        String token = common.generateBearerToken();
        String url = "https://" + env + ".masterdataonline.com/process/MDORest/initiate?flowId=2I6IQlBQULdHD8mvWY2VVQ%3D%3D";

        objectService().verifyChangeLockingInMdoRestPage().editTheRecord(token, AutomateNumber, recordNumber, "payloads/CRLockingMdoRest.json", url);
        objectService().verifyChangeLockingInMdoRestPage().verifyErrorMessage(softAssert);
        softAssert.assertAll();
    }
}
