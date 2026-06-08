package Test;
import java.io.IOException;

import Utils.Common;
import Utils.Enums.UserLoginRole;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import Utils.BasePage;
import contracts.IObjectService;
import org.testng.asserts.SoftAssert;
public class VerifyCRLockingInDeltaSyncTestCases extends BasePage {

    @Test
    @Parameters("env")
    public void Verify_Change_Request_Locking_On_Delta_Sync(String env) throws InterruptedException, IOException, Exception {
        log("Testcase: AT85-32 cases - tc65");
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().verifyCRLockingInDeltaSyncPage().clickOnProfileIcon();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnSettingsOption();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnOrganizationMenu();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnDataManagementTab();
        objectService().verifyCRLockingInDeltaSyncPage().searchForMaterialMaster();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnImportIcon();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnNewImportButton();
        objectService().verifyCRLockingInDeltaSyncPage().selectManageSyncOption();
        objectService().verifyCRLockingInDeltaSyncPage().clickDefineScope();
        objectService().verifyCRLockingInDeltaSyncPage().enterSyncName();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnNextButton();
        objectService().verifyCRLockingInDeltaSyncPage().handleAutoAppliedFilter();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnNextInDefineFilterPage();
        objectService().verifyCRLockingInDeltaSyncPage().selectSyncNowOption();
        objectService().verifyCRLockingInDeltaSyncPage().setSyncingDetails();
        objectService().verifyCRLockingInDeltaSyncPage().confirmSync();
       // objectService().verifyCRLockingInDeltaSyncPage().searchAndVerifyNewSyncRecord();
        objectService().verifyCRLockingInDeltaSyncPage().refreshAndRecheckSyncStatus();
        objectService().verifyCRLockingInDeltaSyncPage().logSyncTime();
        objectService().verifyCRLockingInDeltaSyncPage().closeImportAndSettingsPage();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnData();
        objectService().changeRequestLockingOnUiPage().searchDataset();
        objectService().changeRequestLockingOnUiPage().materialMasterData();
        objectService().verifyCRLockingInDeltaSyncPage().editTheRecord();
        objectService().verifyCRLockingInDeltaSyncPage().fillData();
        objectService().verifyCRLockingInDeltaSyncPage().editTheRecord();
        objectService().verifyCRLockingInDeltaSyncPage().verifySoftAssert(softAssert);
        objectService().loginPage().userSignOut();
        softAssert.assertAll();

    }
}