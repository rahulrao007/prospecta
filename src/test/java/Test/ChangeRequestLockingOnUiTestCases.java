package Test;
import java.io.IOException;

import Utils.Enums.UserLoginRole;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import Utils.BasePage;
import contracts.IObjectService;
import org.testng.asserts.SoftAssert;
public class ChangeRequestLockingOnUiTestCases extends BasePage {

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void Verify_Change_Request_Locking_On_UI(String env) throws InterruptedException, IOException, Exception {
        log("Testcase: AT85-32 cases - tc56, tc67,tc68");
        IObjectService objectServices = objectService();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        SoftAssert softAssert = new SoftAssert();
        objectService().changeRequestLockingOnUiPage().clickOnData();
        objectService().changeRequestLockingOnUiPage().searchDataset();
        objectService().changeRequestLockingOnUiPage().materialMasterData();
        objectService().oneViewPage().clickOnNewRecord();
        objectService().changeRequestLockingOnUiPage().searchFlow();
        String AutomateNumber=objectService().changeRequestLockingOnUiPage().fillValuesInFields();
        objectService().changeRequestLockingOnUiPage().clickOnSubmit();
       String recordNumber=objectService().dataPageUiCommonFunctions().searchRecordInListPage(AutomateNumber);
        objectService().changeRequestLockingOnUiPage().clickOnHomeTab();
        objectService().changeRequestLockingOnUiPage().tasksButtonOnHome();
        objectService().homePage().searchRecordInInbox(recordNumber);
        objectService().changeRequestLockingOnUiPage().approveTheRecord();
        objectService().changeRequestLockingOnUiPage().searchDataset();
        objectService().changeRequestLockingOnUiPage().materialMasterData();
        objectService().changeRequestLockingOnUiPage().editTheRecord();
        objectService().dataPageUiCommonFunctions().selectTheFlowForViewingRecord("FlowForAutomation");
        objectService().recCreationTransactionUiCommonFunctions().saveTheRecordSucessfullyFromTransactionScreen();
        objectService().changeRequestLockingOnUiPage().checkCRValidation(softAssert);
        objectService().changeRequestLockingOnUiPage().clickOnHomeTab();
        objectService().changeRequestLockingOnUiPage().oneViewValidation(recordNumber,softAssert);
        objectService().changeRequestLockingOnUiPage().clickOnCRLockingButton();
        objectService().changeRequestLockingOnUiPage().clickOnData();
        objectService().changeRequestLockingOnUiPage().searchDataset();
        objectService().changeRequestLockingOnUiPage().materialMasterData();
        objectService().changeRequestLockingOnUiPage().searchFlowForParentCreation();
        AutomateNumber = objectService().changeRequestLockingOnUiPage().fillValuesInFields();
        objectService().changeRequestLockingOnUiPage().fillDataInChild();
        objectService().changeRequestLockingOnUiPage().clickOnSubmit();
        recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(AutomateNumber);
        objectService().changeRequestLockingOnUiPage().clickOnHomeTab();
        objectService().changeRequestLockingOnUiPage().tasksButtonOnHome();
        objectService().homePage().searchRecordInInbox(recordNumber);
        objectService().changeRequestLockingOnUiPage().approveTheRecord();
        objectService().changeRequestLockingOnUiPage().searchDatasetPurchase();
        objectService().changeRequestLockingOnUiPage().purchasedata();
        objectService().changeRequestLockingOnUiPage().editTheRecord();
        objectService().changeRequestLockingOnUiPage().openPurchaseInfo();



       objectService().changeRequestLockingOnUiPage().selectPurchaseData();
        objectService().changeRequestLockingOnUiPage().materialMasterData();
        objectService().changeRequestLockingOnUiPage().editTheRecord();
        objectService().changeRequestLockingOnUiPage().openChild(softAssert);
        softAssert.assertAll();
        objectService().loginPage().userSignOut();


        softAssert.assertAll();

    }
}