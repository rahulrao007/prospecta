package Test;

import Utils.BasePage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class OrganisationDataManagementTestCases extends BasePage {

    @Test
    @Parameters("env")
    public void verifyGridExportFunctionality(String env) throws Exception {
        log("Testcase: To verify user is able to export the grid data under Data Management QAA-TC-15718/TC-14116");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().settingUiCommonFunctions().goToOrganizationPage();
        objectService().settingUiCommonFunctions().goToDataManagementPage();
        objectService().organisationUiCommonFunctions().clickOnDataManagementTab();
        objectService().organisationUiCommonFunctions().searchDatasetOnDataManagementPage("Material Master");
        objectService().organisationUiCommonFunctions().clickOnExportIconForDataset("Material Master");
        objectService().organisationUiCommonFunctions().clickNewExportButton();
        objectService().organisationUiCommonFunctions().selectExistingTemplate("Sales Tax Grid Automation");
        objectService().organisationUiCommonFunctions().clickNext();
        objectService().organisationUiCommonFunctions().clickExportButton();
        objectService().organisationUiCommonFunctions().expandTopJobNameFromExportJobSheet();
        String statusOfJob=objectService().organisationUiCommonFunctions().getStatusOfTopExpandedJob();
        softAssert.assertEquals(statusOfJob,"COMPLETED");
        objectService().organisationDataManagementPage().verifyGridExport(softAssert);
        objectService().organisationUiCommonFunctions().closeExportSideSheet();
        objectService().settingUiCommonFunctions().closeSettingsPage();
        objectService().loginPage().userSignOut();
        softAssert.assertAll();

    }
    @Test
    @Parameters("env")
    public void verify_delta_sync_with_filter(String env) throws Exception {
        log("Testcase: To verify SAP Number with filter on Delta Sync QAA-TC-15720");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().organisationUiCommonFunctions().clickOnOrgnaisationTab(softAssert);
        objectService().organisationUiCommonFunctions().clickOnDataManagementAndSearchDataset("Material Master");
        objectService().organisationUiCommonFunctions().clickOnNewImportForInitial();
        objectService().organisationUiCommonFunctions().clickOnManageSync();
        objectService().organisationUiCommonFunctions().clickOnSearchBarForDeltaSync();
        objectService().organisationUiCommonFunctions().searchForExistingScope("Automation with SAP Filter");
        objectService().organisationUiCommonFunctions().clickOnTopEllipisIconOnScope();
        objectService().organisationUiCommonFunctions().clickOnEditOption();
        objectService().organisationUiCommonFunctions().clickNext();
        objectService().organisationUiCommonFunctions().selectSAPNumberFilter();
        objectService().organisationUiCommonFunctions().clickNext();
        objectService().organisationUiCommonFunctions().clickOnConfirmButton();
        objectService().organisationUiCommonFunctions().closeManageSync();
        objectService().organisationUiCommonFunctions().expandTopJobAndRefreshUntillCompletedStatusDisplayedOrRetryLimit(softAssert,15);
        softAssert.assertAll();

    }
    @Test
    @Parameters("env")
    public void verify_User_Able_To_Allow_Organization_Settings_To__Be_Defined__Using_Username_That_Is_Not_The_Email_Address(String env) throws Exception {
        log("Testcase: QAA-TC-13932/TC-13915/TC-13916 - To verify that user is able to allow organization settings to be defined that allow the team members to be added based on using a Username that is not the email address.");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().organisationUiCommonFunctions().clickOnOrgnaisationTab(softAssert);
        objectService().organisationUiCommonFunctions().verifyLoginViaOption(softAssert,"Userid");
        objectService().organisationUiCommonFunctions().verifyLoginViaOption(softAssert,"Email");
    }
}
