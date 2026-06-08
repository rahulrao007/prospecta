package Test;

import java.util.List;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class EditDatasetTestCases extends BasePage {

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyDatasetReferenceConfiguration(String env) throws Exception {
        log("Testcase:QAA-TC-549-1/TC-10571/TC-10576/TC-10579/TC-10631/TC-10634/TC-10635: Verify DatasetReference Configuration test case");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("dropdown upload");
        objectService().dropdownUploadpage().editDataset();
        objectService().dropdownUploadpage().createField("dataset reference");
        String randomDatasetReferenceFieldName = objectService().datasetReferenceConfigurationPage().nameDatasetReferenceField();
        objectService().datasetReferenceConfigurationPage().editLengthField();
        objectService().datasetReferenceConfigurationPage().editDatasetField();
        objectService().datasetReferenceConfigurationPage().editDatasetSearchFields();
        objectService().datasetReferenceConfigurationPage().editTransientFieldToggle();
        objectService().datasetReferenceConfigurationPage().addDefineDataFilters();
        objectService().dropdownUploadpage().createField("list");
        String randomListFieldName = objectService().datasetReferenceConfigurationPage().nameListField();
        objectService().datasetReferenceConfigurationPage().addReferenceRules();
        objectService().dropdownUploadpage().verifyEditValuesButton();
        objectService().dropdownUploadpage().saveEditedFields();
        objectService().dropdownUploadpage().goToNewForm();
        String randomFormName = objectService().dropdownUploadpage().createNewForm();
        String[] headerFieldsToBePuttedOnForm = {randomDatasetReferenceFieldName, randomListFieldName};
        objectService().datasetReferenceConfigurationPage().addHeaderFieldsToTheNewForm(headerFieldsToBePuttedOnForm);
        objectService().dropdownUploadpage().saveNewForm();
        objectService().dropdownUploadpage().clickCreateNewRecord(randomFormName);
        objectService().datasetReferenceConfigurationPage().verifyDatasetReferenceField(randomDatasetReferenceFieldName, softAssert);
        objectService().datasetReferenceConfigurationPage().verifyReferenceRuleListField(randomListFieldName, softAssert);
        objectService().loginPage().userSignOut();
        softAssert.assertAll();
    }

    /**
     * MDMF-TC-10435: Verify workflow reference property [QAA-627]
     *
     * @param env
     * @throws Exception
     */

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_Workflow_Reference_Property(String env) throws Exception {
        log("Testcase:MDMF-TC-10435: Verify workflow reference property [QAA-627/TC-12638]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dropdownUploadpage().editDataset();
        objectService().dropdownUploadpage().createField("email");
        String randomEmailFieldName = objectService().datasetReferenceConfigurationPage().createAndSaveEmailFieldWithWorkflowReference("email");
        objectService().datasetReferenceConfigurationPage().verifyCreatedEmailFieldAndWorkflowReferenceToggle(randomEmailFieldName);

    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_Fields_In_A_Grid_Can_Be_Marked_As_Mandatory(String env) throws Exception {
            log("Testcase:QAA-TC-12506[TC-12502/TC-12503/TC-12504/TC-12505/TC-12507/TC-13506/TC-12510/TC-12511/TC-12518/12519/TC-13521/TC-13523/TC-13530/TC-10403/TC-10420/TC-12515/12585/TC-12542/TC-12640/TC-13528/TC-13529]: To verify fields in a grid can be marked as mandatory");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dropdownUploadpage().editDataset();
        objectService().dropdownUploadpage().createField("table");
        String randomTableFieldName = objectService().datasetReferenceConfigurationPage().createAndSaveField("table");
        objectService().dropdownUploadpage().createField("text");
        objectService().dropdownUploadpage().createField("text");
        objectService().datasetReferenceConfigurationPage().expandAddedTableAndSelectSubField(randomTableFieldName);
        String randomSubgridFieldName = objectService().datasetReferenceConfigurationPage().createAndSaveFieldWithKeyFieldToggle("text",randomTableFieldName);
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("MM Creation INI");
        objectService().datasetReferenceConfigurationPage().searchCreatedFieldAndMakeItMandatoryAndNonEditableAndAddMultipleUniqueRow(randomTableFieldName,randomSubgridFieldName);
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("MM Creation INI");
        objectService().formsPageUiCommonFunctions().searchAndRemoveFieldFromFormNRules(randomTableFieldName);
    }


	@Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyFieldRestrictionTestCases(String env) throws Exception {
        log("Testcase: AT85-TC-120 cases  ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");

        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("AutomationDataSet");
        objectService().dataPageUiCommonFunctions().editCurrentDataset();


        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("text type header");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        String errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
       objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"text type header", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"text type header", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("List type header");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"List type header", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"List type header", softAssert);
       
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("Email type header");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"Email type header", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"Email type header", softAssert);
        

        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("Url type header");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"Url type header", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"Url type header", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("Activate-Deactivate header");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"Activate-Deactivate header", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"Activate-Deactivate header", softAssert);
     
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenGridFeildProperties("Header grid");

        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("grid text");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"Header grid", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"Header grid", softAssert);
       
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("url grid");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"url grid", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"url grid", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("list grid");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"list grid", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"list grid", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("Email grid");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"Email grid", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"Email grid", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("activate-deactivate grid");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"activate-deactivate grid", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();

         errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"activate-deactivate grid", softAssert);
        
        softAssert.assertAll();    
        

        
        softAssert.assertAll();


	}
	@Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyHirearchyStructureFieldRestrictionTestCases(String env) throws Exception {
        log("Testcase: AT85-TC-121 cases  ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");

        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("AutomationDataSet");
        objectService().dataPageUiCommonFunctions().editCurrentDataset();
        objectService().editDatasetUiCommonFunctions().clickHirearchyStructureField("plant");
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("text type plant");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        String errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"text type plant", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"text type plant",softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("list type plant");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"list type plant" ,softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"list type plant", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("url type plant");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"url type plant" ,softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"url type plant", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("email type plant");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"email type plant", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"email type plant",softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("activate deactivate plant");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"activate deactivate plant", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"activate deactivate plant",softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickSubHirearchyStructureField("valuation");
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("list type valuation");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"list type valuation", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"list type valuation", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("email type valuation");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"email type valuation", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"email type valuation", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("activate deactivate valuation");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"activate deactivate valuation",softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"activate deactivate valuation", softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("Text type valuation");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Increase the field length with caution, as it cannot be reduced once modified.",errorMessage,"Text type valuation", softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Field Length Reduction Restricted: Please contact support if you believe this change is necessary.",errorMessage,"Text type valuation",softAssert);
        
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenFeildProperties("url type valautaion");
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("39");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage, "url type valautaion",softAssert);
        objectService().editDatasetUiCommonFunctions().clearLengthValue();
        errorMessage=objectService().editDatasetUiCommonFunctions().changeFieldLengthAndGetErrorMessage("20");
        objectService().editDatasetUiCommonFunctions().verifyValidationMessageWhenFeildLengthUpdated("Be cautious when setting the field length, as it cannot be reduced once a record is created",errorMessage,"url type valautaion", softAssert);
        
        
        softAssert.assertAll(); 
        
	}


    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_User_Is_Able_To_Select_Dropdown_Type_Field_Using_Inline_Field_Dropdown(String env) throws Exception {
        log("Testcase: Attachments [Attachment field]- To Verify user is able to select dropdown type field using inline field dropdown [TC-1170/TC-1177/TC-1179/TC-1182/TC-1188/TC-4124/TC-4125/TC-10464/TC-1178/TC-1171/TC-1169/TC-1190/TC-1192/TC-12717]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dropdownUploadpage().editDataset();
        objectService().dropdownUploadpage().createField("Attachment");
        String attachmentFieldName =objectService().datasetReferenceConfigurationPage().attachmentListField();
        objectService().datasetReferenceConfigurationPage().verifyUserIsAbleToSelectDropdownTypeField();
        objectService().formsPageUiCommonFunctions().searchFieldEditDataset(attachmentFieldName);
        objectService().datasetReferenceConfigurationPage().verifyUserIsAbleToEnableOrDisableMultiSelectToggle(attachmentFieldName);
        objectService().datasetReferenceConfigurationPage().verifyUserIsAbleToUpdateTheDescriptionAndAbleToUnselectTheAttachmentFileType(attachmentFieldName);
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("MM Creation INI");
        objectService().formsPageUiCommonFunctions().searchFieldEditDataset(attachmentFieldName);
        objectService().datasetReferenceConfigurationPage().verifyUserIsAbleToDiscardTheActionOfTheField(attachmentFieldName);
        objectService().formsPageUiCommonFunctions().searchFieldEditDataset(attachmentFieldName);
        objectService().datasetReferenceConfigurationPage().verifyUserAbleToDeleteFieldUsingAction(attachmentFieldName);
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")

    public void verifyUserAbleToAddTextTypeFieldFieldPropertiesSideSheetGetsOpenedOverDatasetPropertiesSideSheet(String env) throws Exception {
        log("Testcase:QAA-TC-12682 [TC-12685/TC-12686/TC-12687/TC-12688/TC-12693/TC-12696/TC-12698/TC-12705/TC-10585]: To verify user able to add text type field, field properties side sheet gets opened over data set properties side sheet");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dropdownUploadpage().editDataset();
        objectService().dropdownUploadpage().createField("Checkbox");
        String checkboxFieldName =objectService().datasetReferenceConfigurationPage().enterFieldNameAndSaveField("Checkbox");
        objectService().formsPageUiCommonFunctions().searchFieldEditDataset(checkboxFieldName);
        objectService().datasetReferenceConfigurationPage().changeDataTypeOfField(checkboxFieldName);
        objectService().dropdownUploadpage().createField("Text");
        objectService().datasetReferenceConfigurationPage().verifyErrorMessageForTheRequiredField();
        objectService().datasetReferenceConfigurationPage().verifyUserAbleMaintainATextBoxTypeFieldOfNumericValueDataTypeAndUserAbleToAddDataTypeToTextTypeField();
        objectService().dropdownUploadpage().createField("Text");
        objectService().formsPageUiCommonFunctions().selectFieldDataType("Decimal Value");
        String decimalTextField = objectService().datasetReferenceConfigurationPage().enterFieldNameAndSaveField("Text");
        objectService().formsPageUiCommonFunctions().searchFieldEditDataset(decimalTextField);
        objectService().datasetReferenceConfigurationPage().verifyUserAbleToAddTextTypeFieldFieldPropertiesSideSheetGetsOpenedOverDatasetPropertiesSideSheet(decimalTextField);
        objectService().dropdownUploadpage().createField("Text");
        objectService().formsPageUiCommonFunctions().selectFieldDataType("Alternate Number");
        String alternateNoTextField = objectService().datasetReferenceConfigurationPage().enterFieldNameAndSaveField("Text");
        objectService().formsPageUiCommonFunctions().searchFieldEditDataset(alternateNoTextField);
        objectService().datasetReferenceConfigurationPage().verifyAlternateNumberTypeTextFieldIsCreated(alternateNoTextField);
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().searchAndOpenForm("MM Creation INI");
        objectService().formsPageUiCommonFunctions().searchDragAndDropAndRemoveFieldFromFormNRules(decimalTextField);
    }

    public void verify_User_Able_To_Add_New_Tags_In_Label_Option_While_Creating_Form(String env) throws Exception {
        log("Testcase:QAA-TC-10366: verify User Able To Add New Tags In Label Option While Creating Form[TC-12516/TC-12547]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("dropdown upload");
        objectService().dropdownUploadpage().goToNewForm();
        String randomFormName = objectService().dropdownUploadpage().createNewForm();
        String labelName = objectService().datasetReferenceConfigurationPage().addFormDetailsWithLabels();
        objectService().dropdownUploadpage().saveNewForm();
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().datasetReferenceConfigurationPage().verifyDuplicatingAnExistingFormFromADataSet(randomFormName);
        objectService().formsPageUiCommonFunctions().searchAndOpenForm(randomFormName);
        objectService().datasetReferenceConfigurationPage().verifiedAddedLabelInform(labelName);
    }
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_User_Able_To_Set_Section_State_To_Editable(String env) throws Exception {
        log("Testcase:QAA-TC-10380/10381/10383/10385/10386/10388/10393/12522/12523/12525/TC-12527/TC-12528/TC-12530/TC-12531/TC-12535/TC-12539/TC-12540/TC-12541/TC-12543/TC-12544/TC-12545/TC-12548/TC-13576/TC-12599: To verify User able to set Section state to Editable");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("dropdown upload");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().dropdownUploadpage().goToNewForm();
        objectService().dropdownUploadpage().createNewForm();
        objectService().datasetReferenceConfigurationPage().verifyingSectionState();
        objectService().dropdownUploadpage().goToNewForm();
        String formName = objectService().dropdownUploadpage().createNewForm();
        objectService().datasetReferenceConfigurationPage().verifyUserAbleToUploadImageAndStaticTextToTheForm(formName);
    }
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_User_Able_To_Filter_Form_Based_On_Created_By_User(String env) throws Exception {
        log("Testcase:QAA-TC-10409/10410/10412: To verify User able to set Section state to Editable");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("dropdown upload");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().datasetReferenceConfigurationPage().verifyingFiltersOnFormPage();
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_User_Able_To_Maintain_A_list_type_Field_Of_Request_Type(String env) throws Exception {
        log("Testcase: QAA-TC-12711 [TC-12714/TC-12715] :  To verify user able to maintain a list type field of Request type");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().dropdownUploadpage().goToDataTab();
        objectService().dropdownUploadpage().searchDataset("Material Master");
        objectService().dropdownUploadpage().editDataset();
        objectService().dropdownUploadpage().createField("List");
        objectService().datasetReferenceConfigurationPage().selectListType("Request Type");
        objectService().datasetReferenceConfigurationPage().enterFieldNameAndSaveField("List");
        objectService().dropdownUploadpage().createField("List");
        objectService().datasetReferenceConfigurationPage().selectListType("Dropdown");
        objectService().datasetReferenceConfigurationPage().verifyDataReferencingWhenUserSelectTypeAsDropdown();
        objectService().datasetReferenceConfigurationPage().enterFieldNameAndSaveField("List");
        objectService().dropdownUploadpage().createField("List");
        objectService().datasetReferenceConfigurationPage().selectListType("Status Type");
        objectService().datasetReferenceConfigurationPage().verifyDataReferencingWhenUserSelectTypeAsStatusType();

    }

    @Test
    @Parameters("env")
    public void verifyPackageMovementofRequestTypeFieldsWithToggleOn(String env) throws Exception {
		log("Verify package movement of Request type fileds: O2-TC-533");
		log("verify the request type fileds with toggle on");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Tenant 01");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Request type pkgMvt");
		objectService().dataPageUiCommonFunctions().editCurrentDataset();
		List<String> reqTypeFields =List.of("Request Type Email","Request Type Text", "Request Type Radio","Request Type List","Request Type checkbox", "Request Type URL","Request Type Rich Text");
		objectService().datasetReferenceConfigurationPage().clickFieldsAndEnableOrDisableRequestTypeToggle(reqTypeFields, true);
		objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		objectService().settingUiCommonFunctions().goToPackagesPage();
		objectService().packageImportExportUiCommonFunctions().searchAndClickPackage("Request type pkgMvt");
		objectService().packageImportExportUiCommonFunctions().editPackage();
		objectService().packageImportExportUiCommonFunctions().toogleOnPublishAsNewVersion();
		objectService().packageImportExportUiCommonFunctions().clickOnPublishPackageButton();
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().loginPage().user_Login(UserLoginRole.EXCELINITIATOR,"Configuration Tenant");
		objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		objectService().settingUiCommonFunctions().goToPackagesPage();
		objectService().packageImportExportUiCommonFunctions().clickOnNewPackage();
		objectService().packageImportExportUiCommonFunctions().clickOnExploreConnectHubOption();
		objectService().packageImportExportUiCommonFunctions().searchPackageInConnectHub("Request type pkgMvt");
		objectService().packageImportExportUiCommonFunctions().importPackage();
		objectService().packageImportExportUiCommonFunctions().closeConnectHub();
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().jobsUiCommonFunctions().searchPackagesinjobs("Request type pkgMvt");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Request type pkgMvt");
		objectService().dataPageUiCommonFunctions().editCurrentDataset();
		objectService().datasetReferenceConfigurationPage().verifyTogglesForRequestTypeFields(reqTypeFields, true, softAssert);
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Request type pkgMvt");
		objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("RequestTypePkgMvt");
		String automationNumber=objectService().datasetReferenceConfigurationPage().createNewRecordForRequestTypePackageMovement();
		objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
		String recordNumber=objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
		objectService().dataPageUiCommonFunctions().openSummaryPage(recordNumber,"RequestTypePkgMvt");
		objectService().datasetReferenceConfigurationPage().verifySummaryOfRequestTypeFieldsMovedViaPackage(softAssert, true);
		 softAssert.assertAll();
	}
	@Test
	@Parameters("env")
	public void verifyPackageMovementofRequestTypeFieldsWithToggleOff(String env) throws Exception {
	  log("Verify package movement of Request type fileds: O2-TC-533");
      log("Verify package movement of Request type fileds");
	  SoftAssert softAssert = new SoftAssert();
	  objectService().loginPage().goToURL(env);
	  log("verify the request type fileds with toggle off");
	  objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Tenant 01");
	  objectService().dataPageUiCommonFunctions().goToDataTab();
	  objectService().dataPageUiCommonFunctions().
	  searchDatasetOnDataPage("Request type pkgMvt");
	  objectService().dataPageUiCommonFunctions().editCurrentDataset();
	  List<String> reqTypeFieldsWithToggleOff =	List.of("Request Type Email", "Request Type Text", "Request Type Radio","Request Type List", "Request Type checkbox", "Request Type URL","Request Type Rich Text");
	  objectService().datasetReferenceConfigurationPage().clickFieldsAndEnableOrDisableRequestTypeToggle(reqTypeFieldsWithToggleOff, false);
	  objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
	  objectService().settingUiCommonFunctions().goToPackagesPage();
	  objectService().packageImportExportUiCommonFunctions().searchAndClickPackage("Request type pkgMvt");
	  objectService().packageImportExportUiCommonFunctions().editPackage();
	  objectService().packageImportExportUiCommonFunctions().toogleOnPublishAsNewVersion();
	  objectService().packageImportExportUiCommonFunctions().clickOnPublishPackageButton();
	  objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
	  objectService().loginPage().user_Login(UserLoginRole.EXCELINITIATOR,"Configuration Tenant");
	  objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
	  objectService().settingUiCommonFunctions().goToPackagesPage();
	  objectService().packageImportExportUiCommonFunctions().clickOnNewPackage();
	  objectService().packageImportExportUiCommonFunctions().clickOnExploreConnectHubOption();
	  objectService().packageImportExportUiCommonFunctions().searchPackageInConnectHub("Request type pkgMvt");
	  objectService().packageImportExportUiCommonFunctions().importPackage();
	  objectService().packageImportExportUiCommonFunctions().closeConnectHub();
	  objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
	  objectService().jobsUiCommonFunctions().searchPackagesinjobs("Request type pkgMvt");
	  objectService().dataPageUiCommonFunctions().goToDataTab();
	  objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Request type pkgMvt");
	  objectService().dataPageUiCommonFunctions().editCurrentDataset();
	  objectService().datasetReferenceConfigurationPage().verifyTogglesForRequestTypeFields(reqTypeFieldsWithToggleOff,false, softAssert);
	  objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Request type pkgMvt");
	  objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("RequestTypePkgMvt");
	  String automationNumber=objectService().datasetReferenceConfigurationPage().createNewRecordForRequestTypePackageMovement();
	  objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
	  String recordNumber=objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
	  objectService().dataPageUiCommonFunctions().openSummaryPage(recordNumber,"RequestTypePkgMvt");
	  objectService().datasetReferenceConfigurationPage().verifySummaryOfRequestTypeFieldsMovedViaPackage(softAssert,false);
	  softAssert.assertAll();


}


    @Test
    @Parameters("env")
    public void verify_grid_name_validation_for_special_character(String env) throws Exception {
        log("Testcase: To verify validation message is present if special characters are entered at grid names QAA-TC-15733");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().editCurrentDataset();
        objectService().editDatasetUiCommonFunctions().clickOnSearchFields();
        objectService().editDatasetUiCommonFunctions().enterSearchTextInSearchFeildTextBox("Sales Tax Grid");
        objectService().editDatasetUiCommonFunctions().clickFeildToOpenGridFeildProperties("Sales Tax Grid");
        objectService().editDatasetUiCommonFunctions().enterFeildName("Sales Tax .[]* ");
        objectService().editDatasetUiCommonFunctions().verifyInvalidFeildNameErrorMessage("The following characters are not supported: : / ? * : [ ]",softAssert);
        softAssert.assertAll();
    }

}
