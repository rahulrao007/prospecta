package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class DefaultAndRestricationsTestcases extends BasePage {

    /**
     * To Verify Restrictions for Header , Hierarchy and Grid
     *
     * @throws InterruptedException
     * @throws IOException
     */


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyRestrictionsForHeaderHierarchyAndGrid(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-521");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().defaultAndRestricationsPage().verify_RestricationValues_At_Initiator(softAssert);
        objectService().defaultAndRestricationsPage().view_ProcessLog_for_that_record(softAssert);
        objectService().loginPage().reviewer_SignIn();
        objectService().defaultAndRestricationsPage().verify_restricated_Values_In_Reviewer(softAssert);
        objectService().defaultAndRestricationsPage().viewMaterialMasterProcessLog(softAssert);
        objectService().loginPage().approver_SignIn();
        objectService().defaultAndRestricationsPage().verify_Restricated_Values_In_Approver(softAssert);
        objectService().loginPage().initiator_SignIn();
        objectService().defaultAndRestricationsPage().verify_Summary_at_Initiator_after_approval(softAssert);
        //softAssert.assertAll();
    }

    /**
     * To verify defaults and restriction in forms [QAA-535]
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDefaultsAndRestrictionInForms(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-795");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().defaultAndRestricationsPage().removeExistingAppliedForm();
        objectService().defaultAndRestricationsPage().applyDefaultsAndRestrictionInFormsForMaterialMaster(softAssert);
        objectService().defaultAndRestricationsPage().verifyAppliedRestrictionsAndDefaultsFormInFlow();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().defaultAndRestricationsPage().removeExistingAppliedForm();
    }
    @Test
    @Parameters("env")
    public void verify_User_Able_To_Configure_Header_To_Hierarchy_Dependency_And_Same_Reflect_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-15680/TC-15681/TC-15678");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("Automation Dependency form");
        objectService().defaultAndRestricationsPage().configureHeaderToHierarchyDependencyRule();
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Dependency_flow");
        objectService().defaultAndRestricationsPage().verifyConfiguredHeaderToHierarchyDependencyRuleOnTransactionScreen();

    }

    @Test
    @Parameters("env")
    public void verify_User_Able_To_Configure_Hierarchy_To_Header_Dependency_And_Same_Reflect_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-15689/TC-5037");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("Automation Dependency form");
        objectService().defaultAndRestricationsPage().configureHierarchyToHeaderDependencyRule();
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Dependency_flow");
        objectService().defaultAndRestricationsPage().verifyConfiguredHierarchyToHeaderDependencyRuleOnTransactionScreen();

    }
    @Test
    @Parameters("env")
    public void verify_User_Able_To_Configure_Hierarchy_To_Grid_Dependency_And_Same_Reflect_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-15690");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("Automation Dependency form");
        objectService().defaultAndRestricationsPage().configureHierarchyToGridDependencyRule();
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Dependency_flow");
        objectService().defaultAndRestricationsPage().verifyConfiguredHierarchyToGridDependencyRuleOnTransactionScreen();
    }

    @Test
    @Parameters("env")
    public void verify_User_Able_To_Configure_Hierarchy_To_Hierarchy_Dependency_And_Same_Reflect_On_Transaction_Page(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:QAA-TC-15682");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("Automation Dependency form");
        objectService().defaultAndRestricationsPage().configureHierarchyToHierarchyDependencyRule();
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Dependency_flow");
        objectService().defaultAndRestricationsPage().verifyConfiguredHierarchyToHierarchyDependencyRuleOnTransactionScreen();
    }
}