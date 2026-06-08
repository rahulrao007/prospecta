package Test;

import java.io.IOException;

import Utils.ResourcesForExcelConnect.HierarchyRestrictionValidation;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.ExternalValidationExcel;

public class CheckCRLockingForParentChildInExcelTestCases extends BasePage {

    private Object subStringToVerify;

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyCRLockingForParentChildInExcel(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:[AT85-TC-69] CR Locking In Parent And Child for Excel Connect");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("OneViewFlow");
        String automationNumber=objectService().checkCRLockingForParentChildInExcelPage().generateRecordWithOneViewFLow();
        String recordNumber=objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
        objectService().dataPageUiCommonFunctions().openSummaryPage(recordNumber,"OneViewFlow");
        String sapNumber=objectService().checkCRLockingForParentChildInExcelPage().getSapNumber();

        objectService().dataPageUiCommonFunctions().openProcessLog(recordNumber);
        String childRecord = objectService().checkCRLockingForParentChildInExcelPage().verifyProcessLog();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("HERS Material");
        objectService().dataPageUiCommonFunctions().searchRecordInListPage(childRecord);
        objectService().changeRequestLockingOnUiPage().editTheRecord();
        objectService().checkCRLockingForParentChildInExcelPage().saveTheRecord();
        String exlUrl = env + "_exl_cnt";
        objectService().loginPage().goToURL(exlUrl);
        objectService().loginPage().ofc365_Login();
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToWindow(1);
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
        objectService().onlineExcelConnectPage().signInOnMdoAddIn("AT85", "automate_at85_admin@yopmail.com",
                "Welcome@123", softAssert);
        objectService().onlineExcelConnectPage().selectFlow("OneViewFlow", softAssert);
        objectService().onlineExcelConnectPage().clickImportData(softAssert);
       objectService().onlineExcelConnectPage().applySapNumberFilterSapNumber(softAssert, sapNumber);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(HierarchyRestrictionValidation
                .fillValuesInParticularSheetInParticularRange("Header Data", "K4", "s@gmail.com"), softAssert);
        objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

        objectService().onlineExcelConnectPage().clickOnOkButton();

        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(
                ExternalValidationExcel.getStatusMessage("Header Data", "Message"), softAssert);
        objectService().onlineExcelConnectPage().verifyOutputMessageContains("An active change request exists",softAssert);
        objectService().onlineExcelConnectPage().verifyOutputMessageContains("HERS Material",softAssert);

        objectService().onlineExcelConnectPage().deleteAllCookies();

        softAssert.assertAll();

    }
}