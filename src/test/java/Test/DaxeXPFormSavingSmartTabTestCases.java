package Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;
public class DaxeXPFormSavingSmartTabTestCases extends BasePage {
 
	@Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDaxeXPSmartTabFormSaving(String env) throws Exception {
        log("Testcase: AT85-156 ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("BulkProcessing");
       
        
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().clickNewForm();
        objectService().formsPageUiCommonFunctions().enterFormName("Daxe testing form");
        objectService().formsPageUiCommonFunctions().dragSectionToForm("Smart Tab");
        objectService().formsPageUiCommonFunctions().editSmartTabName("smart Tab one");
        
        objectService().daxeXPFormSavingSmartTab().selectDaxeProject();
        objectService().daxeXPFormSavingSmartTab().selectDaxeProjectElement();
        objectService().formsPageUiCommonFunctions().saveForm();
        objectService().formsPageUiCommonFunctions().verifySaveFormSucessMessage();
        softAssert.assertAll();
        
	}
	@Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDaxeXPSmartTabFormDaxeElementError(String env) throws Exception {
        log("Testcase: AT85-163 ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("BulkProcessing");
       
        
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().clickNewForm();
        objectService().formsPageUiCommonFunctions().enterFormName("Daxe testing form");
        objectService().formsPageUiCommonFunctions().dragSectionToForm("Smart Tab");
        objectService().formsPageUiCommonFunctions().editSmartTabName("smart Tab one");
        
        objectService().daxeXPFormSavingSmartTab().selectDaxeProject();
       
        objectService().formsPageUiCommonFunctions().saveForm();
        objectService().formsPageUiCommonFunctions().verifyToastMessageText("Daxe Element Tag is missing for smart Tab one",softAssert);
        softAssert.assertAll();
	}
	@Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDaxeXPSmartTabFormWrongDaxeElementError(String env) throws Exception {
        log("Testcase: AT85-170 ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("BulkProcessing");
       
        
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().clickNewForm();
        objectService().formsPageUiCommonFunctions().enterFormName("Daxe testing form");
        objectService().formsPageUiCommonFunctions().dragSectionToForm("Smart Tab");
        objectService().formsPageUiCommonFunctions().editSmartTabName("smart Tab one");
        
        objectService().daxeXPFormSavingSmartTab().clickWrongDaxeElement();
        objectService().daxeXPFormSavingSmartTab().selectWrongDaxeProject();
        
       
        objectService().daxeXPFormSavingSmartTab().verifyValidationMessageForWronDaxeElement("The deployed project has an incorrect structure or is missing an essential element tag. Please review and update the project accordingly.",softAssert);
        softAssert.assertAll();
	}


@Test(groups = {"core_regression"})
@Parameters("env")
public void verifyDaxeXpFormSaving(String env) throws Exception {
    log("Testcase: AT85-157 ");
    SoftAssert softAssert = new SoftAssert();
    objectService().loginPage().launchApplication(env);
    objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
    objectService().dataPageUiCommonFunctions().goToDataTab();
    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Master");
   
    objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
    objectService().formsPageUiCommonFunctions().clickNewForm();
    objectService().formsPageUiCommonFunctions().enterFormName("AutomationCreatedDaxeTest");
    objectService().formsPageUiCommonFunctions().dragTabToForm("DAXE XP Tab");
    objectService().formsPageUiCommonFunctions().clickDaxeTabProjectElementConfigured();
    objectService().formsPageUiCommonFunctions().editDaxeTabName("personalized Tab one");
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProject();
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProjectElement();
    //for second tab
    objectService().formsPageUiCommonFunctions().dragTabToForm("DAXE XP Tab");
    objectService().formsPageUiCommonFunctions().clickDaxeTabProjectElementConfigured();
    objectService().formsPageUiCommonFunctions().editDaxeTabName("personalized Tab two");
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProject();
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProjectElement();
    //for third tab
    objectService().formsPageUiCommonFunctions().dragTabToForm("DAXE XP Tab");
    objectService().formsPageUiCommonFunctions().clickDaxeTabProjectElementConfigured();
    objectService().formsPageUiCommonFunctions().editDaxeTabName("personalized Tab three");
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProject();
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProjectElement();
    objectService().formsPageUiCommonFunctions().hoverOnDaxeTab(softAssert);
    //saving form
    objectService().formsPageUiCommonFunctions().saveForm();
    objectService().formsPageUiCommonFunctions().verifySaveFormSucessMessage();
    softAssert.assertAll();
    
}
@Test(groups = {"core_regression"})
@Parameters("env")
public void verifyDaxeXpValidationFormSaving(String env) throws Exception {
    log("Testcase: AT85-253 ");
    SoftAssert softAssert = new SoftAssert();
    objectService().loginPage().launchApplication(env);
    objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
    objectService().dataPageUiCommonFunctions().goToDataTab();
    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Master");
   
    objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
    objectService().formsPageUiCommonFunctions().clickNewForm();
    objectService().formsPageUiCommonFunctions().enterFormName("AutomationCreatedDaxeTest");

    objectService().formsPageUiCommonFunctions().dragTabToForm("DAXE XP Tab");
    objectService().formsPageUiCommonFunctions().clickDaxeTabProjectElementConfigured();
    objectService().formsPageUiCommonFunctions().editDaxeTabName("personalized Tab three");
    objectService().daxeXPFormSavingSmartTab().selectDaxeTabProject();
    
    objectService().formsPageUiCommonFunctions().saveForm();
    objectService().daxeXPFormSavingSmartTab().verifyValidationMessageForUnSelectedDaxeElement("Daxe Element Tag is missing for personalized Tab three",softAssert);
    softAssert.assertAll();
    
}
@Test(groups = {"core_regression"})
@Parameters("env")

public void verifyDataReplicationInDaxeTabFromTransaction(String env) throws Exception {
    log("Testcase: AT85-TC-166 ");

    SoftAssert softAssert = new SoftAssert();
    objectService().loginPage().launchApplication(env);
    objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
    objectService().dataPageUiCommonFunctions().goToDataTab();
    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Master");

    objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("threeStepFlowForAutomationDontUse");
    String AutomateNumber=objectService().changeRequestLockingOnUiPage().fillValuesInFields();
   
    objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Panel  header");
    
    String valueInMtType=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialType");
    String valueInMtGroup=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialGroup");
    String valueInDesc=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInTextTypeOfPersonalisedPanel("description");
    objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Master");
    
    String valueMt=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Type");
    String valueMg=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Group");
    String valuedes=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageTextFields("Description");
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMt, valueInMtType, softAssert);
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMg, valueInMtGroup, softAssert);
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(valueInDesc,valuedes , softAssert);
    
    objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction(" Panel grid  ");
    objectService().daxeXPFormSavingSmartTab().clickAddDataInPanelGrid();
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("startPoint","23");
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("endPoint","53");
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("length","23");
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("sleeperDistance","43");
    objectService().daxeXPFormSavingSmartTab().fillGridDropdownTypeFieldInGridPanel("owner"," Canadian National Railway ");
    objectService().daxeXPFormSavingSmartTab().gridPersonalizedTextTypeField("description","Canadian National");
    objectService().daxeXPFormSavingSmartTab().submitButtonForPersonalizedProject();
    objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Master");
   objectService().recCreationTransactionUiCommonFunctions().verifyIfGridRowPresent("Bulk update","Distance ","1");
   objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction(" Panel grid  ");
   String startpoint=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Start Point","1");
   String endpoint=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("End Point","1");
   String length=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Sleeper Distance","1");
   String owner=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Owner","1");
   objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Master");
   String Masterstartpoint=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Start Point","1");
   String Masterendpoint=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","End Point","1");
   String Masterlength=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Sleeper Distance","1");
   String Masterowner=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Owner","1");
   
   
   objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(startpoint,Masterstartpoint , softAssert);
   objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(endpoint, Masterendpoint, softAssert);
   objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(length,Masterlength , softAssert); 
    
    
    
  
    softAssert.assertAll();
}

@Test(groups = {"core_regression"})
@Parameters("env")

public void verifyDataReplicationInDaxeSectionFromTransaction(String env) throws Exception {
    log("Testcase: AT85-TC-248 ");

    SoftAssert softAssert = new SoftAssert();
    objectService().loginPage().launchApplication(env);
    objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
    objectService().dataPageUiCommonFunctions().goToDataTab();
    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Master");

    objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("AutomationFlow");

    objectService().daxeXPFormSavingSmartTab().clickAddDataInPanelGrid();
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("startPoint","23");
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("endPoint","53");
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("length","23");
    objectService().daxeXPFormSavingSmartTab().fillGridTextTypeFieldInGridPanel("sleeperDistance","43");
    objectService().daxeXPFormSavingSmartTab().fillGridDropdownTypeFieldInGridPanel("owner"," Canadian National Railway ");
    objectService().daxeXPFormSavingSmartTab().gridPersonalizedTextTypeField("description","Canadian National");
    objectService().daxeXPFormSavingSmartTab().submitButtonForPersonalizedProject();

    objectService().daxeXPFormSavingSmartTab().selectDropDownValueFromHeaderProject("Material Type"," Spare Parts ");

    objectService().daxeXPFormSavingSmartTab().selectDropDownValueFromHeaderProject("Material Group"," one ");
    objectService().daxeXPFormSavingSmartTab().addValueForSectionTabHeaderField("Description:","Canadian National");

    //verifying the values section to header
    String valueInMtType=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialType");
    String valueInMtGroup=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialGroup");
    String valueInDesc=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInTextTypeOfPersonalisedPanel("description");
    String valueMt=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Type");
    String valueMg=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Group");
    String valuedes=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageTextFields("Description");
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMt, valueInMtType, softAssert);
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMg, valueInMtGroup, softAssert);
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(valueInDesc,valuedes , softAssert);

    // for Grid
    String startpoint=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Start Point","1");
    String endpoint=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("End Point","1");
    String length=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Sleeper Distance","1");
    String owner=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Owner","1");

    String masterStartPoint=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Start Point","1");
    String masterEndPoint=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","End Point","1");
    String masterLength=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Sleeper Distance","1");
    String masterOwner=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Owner","1");


    objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(startpoint,masterStartPoint , softAssert);
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(endpoint, masterEndPoint, softAssert);
    objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(length,masterLength , softAssert);

    softAssert.assertAll();


}


    @Test(groups = {"core_regression"})
    @Parameters("env")

    public void verifyDataReplicationInDaxeTabAndSectionWithConfiguredDepenedencyFromTransaction(String env) throws Exception {
        log("Testcase: AT85-TC-274 ");

        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("FlowForAutomationDaxeXP");

        String valueInMtType=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialType");
        String valueInMtGroup=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialGroup");
        String valueInDesc=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInTextTypeOfPersonalisedPanel("description");

        String valueMt=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Type");
        String valueMg=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Group");
        String valuedes=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageTextFields("Description");
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMt, valueInMtType, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMg, valueInMtGroup, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(valueInDesc,valuedes , softAssert);

        String startpoint=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Start Point","1");
        String endpoint=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("End Point","1");
        String length=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Sleeper Distance","1");
        String owner=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Owner","1");
        objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Master");
        String Masterstartpoint=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Start Point","1");
        String Masterendpoint=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","End Point","1");
        String Masterlength=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Sleeper Distance","1");
        String Masterowner=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Owner","1");


        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(startpoint,Masterstartpoint , softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(endpoint, Masterendpoint, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(length,Masterlength , softAssert);



        //For header daxe tab
        objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction(" DAXE XP Tab for header  ");

        String valueInMtType1=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialType");
        String valueInMtGroup1=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInDropDownOfPersonalisedPanel("materialGroup");
        String valueInDesc1=objectService().daxeXPFormSavingSmartTab().getValueForSelectedValueInTextTypeOfPersonalisedPanel("description");
        objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Master");

        String valueMt1=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Type");
        String valueMg1=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageDropDownFields("Material Group");
        String valuedes1=objectService().recCreationTransactionUiCommonFunctions().getValueOfTransactionPageTextFields("Description");
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMt1, valueInMtType1, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(valueMg1, valueInMtGroup1, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(valueInDesc1,valuedes1 , softAssert);

        // for grid
        objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction(" DAXE XP Tab for grid  ");
        String startpoint1=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Start Point","1");
        String endpoint1=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("End Point","1");
        String length1=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Sleeper Distance","1");
        String owner1=objectService().daxeXPFormSavingSmartTab().getGridDataFromDaxeXpTab("Owner","1");
        objectService().daxeXPFormSavingSmartTab().selectPersonalizedTabOnTransaction("Master");
        String Masterstartpoint1=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Start Point","1");
        String Masterendpoint1=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","End Point","1");
        String Masterlength1=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Sleeper Distance","1");
        String Masterowner1=objectService().daxeXPFormSavingSmartTab().getGridDataUsingGridNameColoumnNameRownum("Bulk update","Owner","1");


        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(startpoint1,Masterstartpoint1 , softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesConatins(endpoint1, Masterendpoint1, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().verifyValuesAreEquals(length1,Masterlength1 , softAssert);

        softAssert.assertAll();
    }
    
    
    
    @Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUploadingOfAngularProjectInDaxeXP(String env) throws Exception {
		
		log("Testcases AT85-TC-150");
		SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        
        Path currentRelativePath = Paths.get("");
		String currenAbsPath = currentRelativePath.toAbsolutePath().normalize().toString();

		String headerSheetpath = currenAbsPath + "/testCasesResorces/daxe-header-metadata (6) (1).zip";
        
        
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().daxeXPFormSavingSmartTab().clickOnDaxeXPOption();
        objectService().daxeXPFormSavingSmartTab().clickOnNewRecord();
        objectService().daxeXPFormSavingSmartTab().nameFieldOption("Name","AutomationDaxeProject");
        objectService().daxeXPFormSavingSmartTab().nameFieldOptionForDescription("Version Description","NewAutomationDescription");
        objectService().daxeXPFormSavingSmartTab().nameFieldOptionForDescription("Description","NewAutomationDescription");
        objectService().daxeXPFormSavingSmartTab().uploadFile(softAssert,headerSheetpath);
        objectService().daxeXPFormSavingSmartTab().clickOnSaveButton();
        
        softAssert.assertAll();   
    }
    
    @Test(groups = {"core_regression"})
   	@Parameters("env")
   	public void verifyDeployingOfAngularProjectInDaxeXP(String env) throws Exception {
    	log("Testcases AT85-TC-369,240,238");
    	SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        Path currentRelativePath = Paths.get("");
		String currenAbsPath = currentRelativePath.toAbsolutePath().normalize().toString();

		String headerSheetpath = currenAbsPath + "/testCasesResorces/daxe-header-metadata (6) (1).zip";
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().daxeXPFormSavingSmartTab().clickOnDaxeXPOption();
        objectService().daxeXPFormSavingSmartTab().clickOnNewRecord();
        objectService().daxeXPFormSavingSmartTab().nameFieldOption("Name","AutomationDaxeProject");
        objectService().daxeXPFormSavingSmartTab().nameFieldOptionForDescription("Version Description","NewAutomationDescription");
        objectService().daxeXPFormSavingSmartTab().nameFieldOptionForDescription("Description","NewAutomationDescription");
        objectService().daxeXPFormSavingSmartTab().uploadFile(softAssert,headerSheetpath);
        objectService().daxeXPFormSavingSmartTab().clickOnSaveButton();
        objectService().daxeXPFormSavingSmartTab().tittleBar("Name","AutomationDaxeProject");
        objectService().daxeXPFormSavingSmartTab().verifyBannerMessage("The project has been saved but not deployed. You need to deploy the project in order for users in organization to able to use it when defining a form or page",softAssert);
        objectService().daxeXPFormSavingSmartTab().closeDaxeXPSheet();
        objectService().daxeXPFormSavingSmartTab().tittleBar("Name","AutomationDaxeProject");
       objectService().daxeXPFormSavingSmartTab().clickOnDeployButton(" Deploy ");
        objectService().daxeXPFormSavingSmartTab().refreshPageUntilStatusChanges("Status"," DEPLOYED ");
        objectService().daxeXPFormSavingSmartTab().tittleBar("Name","AutomationDaxeProject");
        objectService().daxeXPFormSavingSmartTab().verifyBannerMessage("The project has been deployed and is ready for use when defining a form or page.",softAssert);
        objectService().daxeXPFormSavingSmartTab().closeDaxeXPSheet();
        objectService().daxeXPFormSavingSmartTab().verifyNewProjectDissableButton(softAssert);
        objectService().daxeXPFormSavingSmartTab().clickOnElipsesIcon("AutomationDaxeProject");
        objectService().daxeXPFormSavingSmartTab().selectActionIcon("Delete");
        objectService().daxeXPFormSavingSmartTab().clickOnConfirmButton();
       softAssert.assertAll();   
    }
}


