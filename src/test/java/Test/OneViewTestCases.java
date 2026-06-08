package Test;

import static Page.MyWorkspaceFunctionalityPage.common;

import java.text.ParseException;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.ExternalValidationExcel;

public class OneViewTestCases extends BasePage {

	String recordNumberForCreateRecordViaMDORESTConfigurationTenantRelatedData = "";

	/**
	 * Testcase: Verify record creation through "MDO Rest" functionality for Data Quality Score
	 *
	 * @param env
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void VerifydatasetCreation(String env) throws Exception {
		log("Testcase: Verify record creation through \"MDO Rest\" functionality for Success status[O2-TC-218]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		String datasetName = objectService().oneViewPage().datasetCreation("System");
//		objectService().oneViewPage().verifyUserSelectThePlusIconAgainstTheRootHierarchyHeaderDataAvailableOptionIsChild();
	}


	@Test
	@Parameters("env")
	public void defaultStateOfOneViewForAdminUser(String env) throws Exception {
		log("Testcase: Verify the default state of one view for admin user [O2-TC-299/TC-12670/TC-12671/TC-12672/TC-12674/TC-12676]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		String datasetName = objectService().oneViewPage().datasetCreation("Standard");
		objectService().oneViewPage().verifyUserSelectThePlusIconAgainstTheRootHierarchyHeaderDataAvailableOptionIsChild();
		common.log("Dataset Name"+datasetName);
		String formName=objectService().oneViewPage().createNewForm();
		common.log("Form Name"+formName);
		objectService().oneViewPage().addDatasetToMyWorkspace(datasetName);
		objectService().oneViewPage().clickOnNewRecord();
		objectService().oneViewPage().createNewRecord(formName);
		objectService().oneViewPage().defaultStateOnceDatasetisAdded();
		String recordNumber= "FUSE1";
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		//objectService().oneViewPage().globalSearchFirstRecordInOneView();
		objectService().oneViewPage().verifyDefaultStateOfHeaderWidgetAdmin();
		objectService().oneViewPage().verifyDefaultMessagesOfWidgets();
		objectService().oneViewPage().removeDatasetFromMyWorkspace(datasetName);
		softAssert.assertAll();
		}

	@Test
	@Parameters("env")
	public void defaultStateOfOneViewForNonAdminUser(String env) throws Exception {
		log("Testcase: Verify the default state of one view for admin user [O2-TC-300]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.REVIEWER, "Configuration Tenant");
		String datasetName = objectService().oneViewPage().datasetCreation("Standard");
		common.log("Dataset Name"+datasetName);
		String formName=objectService().oneViewPage().createNewForm();
		common.log("Form Name"+formName);
		objectService().oneViewPage().addDatasetToMyWorkspace(datasetName);
		objectService().oneViewPage().clickOnNewRecord();
		objectService().oneViewPage().createNewRecord(formName);
		objectService().oneViewPage().defaultStateOnceDatasetisAdded();
		String recordNumber= "FUSE1";
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		//objectService().oneViewPage().globalSearchFirstRecordInOneView();

		objectService().oneViewPage().verifyDefaultStateOfHeaderWidgetNonAdmin();
		objectService().oneViewPage().verifyDefaultMessagesOfWidgetsForNonAdmin();
		objectService().oneViewPage().removeDatasetFromMyWorkspace(datasetName);
		softAssert.assertAll();

		}



	/**
	 * Testcase: Verify If dataset level restrictions are applied, respective users can only maintain One view setting for those datasets. also verify one privilege config.
	 *
	 * @param env
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verifyOneViewPrivilegeWithDatasetRestriction(String env) throws Exception {
		log("Testcase: Verify If dataset level restrictions are applied, respective users can only maintain One view setting for those datasets.[O2-TC-287]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.APPROVER, "Configuration Tenant");
		objectService().oneViewPage().giveOneViewPermission(false);
		objectService().oneViewPage().oneViewDataRestriction("Material Master");
		objectService().oneViewPage().addDatasetToMyWorkspace("Material Master");
		objectService().oneViewPage().verifyConfigureView("Material Master", "FUSE1");
		objectService().oneViewPage().addDatasetToMyWorkspace("Business Partner");
		objectService().oneViewPage().verifyConfigureView("Business Partner", "FUSE1");
		objectService().oneViewPage().removeDatasetFromMyWorkspace("Business Partner");
		objectService().oneViewPage().removeDatasetFromMyWorkspace("Material Master");
		objectService().newtenantOnboardPage().goToSettings();
		objectService().oneViewPage().removeOneViewPermission();
		softAssert.assertAll();
	}

	/**
	 * Testcase: Verify that one view & list view choice will be remembered for the next login
	 *
	 * @param env
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verifyThatOneViewAndListViewChoiceWillBeRememberedForTheNextLogin(String env) throws Exception {
		log("Testcase: Verify that one view & list view choice will be remembered for the next login [O2-TC-294]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().select_List_View(softAssert,"lisView");
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().verify_ListView_enabled(softAssert,"lisView");
		objectService().oneViewPage().select_List_View(softAssert,"oneView");
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().verify_ListView_enabled(softAssert,"oneView");
		softAssert.assertAll();
	}



	@Test
	@Parameters("env")
	public void verifyOneViewNotForSystemDataset(String env) throws Exception {
		log("Testcase: Verify that one view is not applicable for system datasets.[O2-TC-267]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.APPROVER, "Configuration Tenant");
		objectService().oneViewPage().giveOneViewPermission(true);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		String datasetName = objectService().oneViewPage().datasetCreation("System");
		objectService().oneViewPage().addDatasetToMyWorkspace(datasetName);
		objectService().oneViewPage().verifyOneViewButtonIsDisabled();
		objectService().oneViewPage().removeDatasetFromMyWorkspace(datasetName);
		objectService().newtenantOnboardPage().goToSettings();
		objectService().oneViewPage().removeOneViewPermission();
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verify_All_Icons_On_Screen_Existing_Features(String env) throws Exception {
		log("Testcase: Verify all icons on screen (existing features)[O2-TC-306]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().oneViewPage().create_Material_Master_Record(softAssert,false);
		objectService().oneViewPage().oneViewVerificationOfRecord(softAssert, recordNumber);
		objectService().oneViewPage().verify_Summary_From_One_View(softAssert);
		objectService().oneViewPage().verify_Process_Logs_One_view(softAssert);
		objectService().oneViewPage().verify_Download_Templates_One_View(softAssert);
		objectService().oneViewPage().verify_Data_Quality_logs_One_view(false, recordNumber, false, false, softAssert);
		objectService().oneViewPage().verify_Header_Widget(softAssert,false);
		objectService().oneViewPage().verify_ChangeRequest_One_View(softAssert);
		objectService().oneViewPage().verify_Header_Widget(softAssert,true);
		objectService().oneViewPage().verify_Header_Widget(softAssert,false);
		objectService().oneViewPage().verify_Copy_Chat_One_view(softAssert);
		softAssert.assertAll();

	}

	@Test
	@Parameters("env")
	public void attachment_And_Short_Description_Config_In_Header_Widget(String env) throws Exception {
		log("Testcase: Attachment and short description config in header Widget [O2-TC-289,O2-TC-290,O2-TC-293,O2-TC-295,O2-TC-307]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().oneViewPage().create_Material_Master_Record(softAssert,false);
		objectService().oneViewPage().verify_Short_Description_And_Attachment_Type_Config(softAssert,recordNumber);
		objectService().oneViewPage().attachment_Field_Verification_Without_Attachment(softAssert);
		recordNumber = objectService().oneViewPage().create_Material_Master_Record(softAssert,true);
		objectService().oneViewPage().verify_Short_Description_And_Attachment_Type_Config(softAssert,recordNumber);
		objectService().oneViewPage().attachment_Field_Verification_With_Attachment(softAssert);
		objectService().oneViewPage().verify_Attachment_Extensions(softAssert);
		softAssert.assertAll();

	}

	@Test
	@Parameters("env")
	public void changeRequestAndAttachmentsWidget(String env) throws Exception {
		log("TestCase: Change request and Attachments widget:TestCase: Cancelled requests not covered in CR widget: O2-TC:335, 322, 317, 316, 315, 318");
		SoftAssert softAssert=new SoftAssert();
		objectService().loginPage().goToURL(env);
	    objectService().loginPage().admin_User_SignIn();
		String recordNumber=objectService().oneViewPage().createNewRecordForCRAndAttachmentWidget();

		objectService().oneViewPage().verifyChangeRequestAndAttachmentWidget(softAssert, recordNumber);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().searchRecordInInbox(recordNumber);
	    objectService().oneViewPage().goToNextUserInboxAndSearchTheRecord(recordNumber);
	    objectService().oneViewPage().approveTheRecordFromNextStep();
        objectService().oneViewPage().verifyThatCompletedCRcountUpdatedAfterApprovingRecord(recordNumber);
		softAssert.assertAll();
			}

	@Test
	@Parameters("env")
	public void verifyCancelledRequestNotCoveredInCRwidget(String env) throws Exception {
		log("TestCase: Cancelled requests not covered in CR widget: O2-TC:321");
		SoftAssert softAssert=new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		String recordNumber=objectService().oneViewPage().createNewRecordForCRAndAttachmentWidget();
		objectService().oneViewPage().verifyThatChangeRequestDoesNotCoverCancelledRecord(recordNumber);
		objectService().oneViewPage().goToNextUserInboxAndSearchTheRecord(recordNumber);
		objectService().oneViewPage().cancelTheRecordFromNextStep();
		objectService().oneViewPage().verifyOpenCRcountAfterRecordCancel(recordNumber);
		softAssert.assertAll();


	}

	@Test
	@Parameters("env")
	public void verify_KeyFields_DataRecord_Widget(String env) throws Exception {
		log("Testcase: Data Record Widget - key Fields [O2-TC-309,310,311,312,314,TC-10578]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		String datasetName = objectService().oneViewPage().datasetCreation("Standard");
		String formName=objectService().oneViewPage().createNewForm();
		objectService().oneViewPage().addDatasetToMyWorkspace(datasetName);
		objectService().oneViewPage().clickOnNewRecord();
		objectService().oneViewPage().createNewRecord(formName);
		String recordNumber= "FUSE1";
		objectService().oneViewPage().codeToNavigateToOneView(datasetName);
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyKeyFieldInDataRecordWidget(softAssert,datasetName);
		objectService().oneViewPage().removeDatasetFromMyWorkspace(datasetName);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void data_Record_Widget_Complaint_And_Non_Complaint(String env) throws Exception {
		log("Testcase: Data Record Widget - complaint and non-complaint [O2-TC-308,O2-TC-313]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().oneViewPage().createNewRecordCDE(softAssert,"ERSA","0004","Bag","Text");
		objectService().oneViewPage().addDatasetToMyWorkspace("Critical Data Element");
		objectService().oneViewPage().codeToNavigateToOneView("Critical Data Element");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Complaint_And_NonCompliant(softAssert);
		recordNumber = objectService().oneViewPage().createNewRecordCDE(softAssert,"ERSA","00104","EA","Text");
		objectService().oneViewPage().codeToNavigateToOneView("Critical Data Element");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Complaint(softAssert);
		recordNumber = objectService().oneViewPage().createNewRecordCDE(softAssert,"CBAU","0004","Bag","");
		objectService().oneViewPage().codeToNavigateToOneView("Critical Data Element");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_NonComplaint(softAssert);
		objectService().oneViewPage().removeDatasetFromMyWorkspace("Critical Data Element");
		softAssert.assertAll();


	}
	@Test
	@Parameters("env")
	public void DQM_Improvement(String env) throws Exception {
		String [] ruleNames = {"UDR : Order Unit Should not be same as Base Unit of Measure", "Material group should not be missing", "Base unit of measure should be EA", "Volume unit is Liter", "Material type should be ERSA and Material Group equals to mechanics and volume unit Not Empty"};
		log("Testcase: DQM Improvement [O2-TC-330, O2-TC-331,O2-TC-333,O2-TC-334]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().navigateToDatasetAtDataTab("Material Master");
		objectService().oneViewPage().createNewDQMatrix("Improvement- Demo Matrix Automate",ruleNames);
		objectService().oneViewPage().verifyThresholdInMatrix(true);
		objectService().oneViewPage().verifyThresholdInMatrix(false);
		objectService().oneViewPage().saveMatrix();
		objectService().oneViewPage().deleteDQMatrix("Improvement- Demo Matrix Automate");
		softAssert.assertAll();

	}

	@Test
	@Parameters("env")
	public void DQM_widget(String env)throws Exception {
		String [] successValues ={"Each","Liter","Bag","ERSA","Mechanics" };
		String [] errorValues ={"Each","Liter","Each","CBAU","Mechanics" };
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().navigateToDatasetAtDataTab("Material Master");
		String successRecordNumber = objectService().oneViewPage().createNewRecordForDQM(true, successValues, errorValues);
		common.log(successRecordNumber+ " SuccessRecordNumber");
		objectService().oneViewPage().addDatasetToMyWorkspace("Material Master");
		objectService().oneViewPage().globalSearchOneView(successRecordNumber);
		objectService().oneViewPage().verifyDQMWidget(true,"Improvement- Demo Matrix");
		common.log("The Success Scenario is Completed");
		objectService().oneViewPage().navigateToDatasetAtDataTab("Material Master");
		String errorRecordNumber = objectService().oneViewPage().createNewRecordForDQM(false, successValues, errorValues);
		common.log(errorRecordNumber+ " ErrorRecordNumber");
		objectService().oneViewPage().addDatasetToMyWorkspace("Material Master");
		objectService().oneViewPage().globalSearchOneView(errorRecordNumber);
		objectService().oneViewPage().verifyDQMWidget(false,"Improvement- Demo Matrix");
		softAssert.assertAll();


	}

	@Test
	@Parameters("env")
	public void verify_Recent_Activity_Creation_Change(String env) throws Exception {
		log("Testcase:Recent activity widget (Creation and change) [O2-TC-349,350,352]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		String recordNumber = objectService().oneViewPage().record_Creation();
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,1,"Record creation request initiated by Automate Initiator",false);
		objectService().loginPage().reviewer_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,false,false);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,2,"Record creation request approved by Automate Reviewer",false);
		objectService().loginPage().approver_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,true,false);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,3,"Record creation request was rejected by Automate Approver",false);
		objectService().loginPage().reviewer_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,false,true);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,4,"Record creation request approved by Automate Reviewer",false);
		objectService().loginPage().approver_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,false,false);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,6,"Record creation request was completed",false);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,6,"Record creation request approved by Automate Approver",true);

		//Change Request
		objectService().loginPage().initiator_SignIn();
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().oneViewPage().change_Record(recordNumber);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,7,"Change request initiated by Automate Initiator",false);
		objectService().loginPage().reviewer_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,false,false);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,8,"Change request approved by Automate Reviewer",false);
		objectService().loginPage().approver_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,true,false);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,9,"Change request was rejected by Automate Approver",false);
		objectService().loginPage().reviewer_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,false,true);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,10,"Change request approved by Automate Reviewer",false);
		objectService().loginPage().approver_SignIn();
		objectService().oneViewPage().approve_Record_reviewer(recordNumber,false,false);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,12,"Change request was completed",false);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,12,"Change request approved by Automate Approver",true);

		//Change Request Cancel
		objectService().loginPage().initiator_SignIn();
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().oneViewPage().change_Record(recordNumber);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,13,"Change request initiated by Automate Initiator",false);
		objectService().loginPage().reviewer_SignIn();
		objectService().oneViewPage().cancel_Request(recordNumber);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,14,"Change request was canceled by Automate Reviewer",false);
		objectService().oneViewPage().verifyCDEToggle(softAssert);
		softAssert.assertAll();
	}


	@Test
	@Parameters("env")
	public void verify_Recent_Activity_Cancel_CreationProcess(String env) throws Exception {
		log("Testcase:Recent activity widget (Creation and change) [O2-TC-351]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		String recordNumber = objectService().oneViewPage().record_Creation();
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,1,"Record creation request initiated by Automate Initiator",false);
		objectService().loginPage().reviewer_SignIn();
		objectService().oneViewPage().cancel_Request(recordNumber);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert,2,"Record creation request was canceled by Automate Reviewer",false);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verify_Recent_Activity_Delta(String env) throws Exception {
		log("Testcase: To verify delta sync Sync now functionality [O2-TC-386]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator2_SignIn();
		String sapNumber = objectService().materialMaster().verifyDeltaSyncSyncNowFunctionality();
		String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(sapNumber);
		objectService().dataPageUiCommonFunctions().searchRecordInListPage(sapNumber);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_recent_Acitivity_Log(softAssert);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verifyColumnSearchForListTypeFieldsInOrgLevelWidget(String env) throws Exception {
		common.log("Verify Column filters for List type fields in org level widget[TC-ID:355, 356, 363, 398]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().clickOnOneViewOfMaterialMasterDataset();
    	String token = common.generateBearerToken();

    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=L52occ5Y70rg%2F47kaMSKFSbqXF5kEnVO04sCSBD%2B%2FBU%3D";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/PayloadForColumnSearchOrgWidget.json", url, "FLD_545886285");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyColumnSearchFiltersForListTypeFieldsInOrgLevelWidget("Does not equal","M0","MPS, fixing type -0");
		objectService().oneViewPage().verifyColumnSearchFiltersForListTypeFieldsInOrgLevelWidget("Equals","M0","MPS, fixing type -0");
		objectService().oneViewPage().verifyColumnSearchFiltersForListTypeFieldsInOrgLevelWidget("Is empty","","");
		softAssert.assertAll();
		}

    @Test
    @Parameters("env")
	public void verifyColumnSearchForTextTypeFieldsInOrgLevelWidget(String env) throws Exception {
    	common.log("Verify Column filters for Text type fields in org level widget[TC-ID:355, 356, 363, 357, 358]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().clickOnOneViewOfMaterialMasterDataset();
    	String token = common.generateBearerToken();
    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=L52occ5Y70rg%2F47kaMSKFSbqXF5kEnVO04sCSBD%2B%2FBU%3D";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/PayloadForColumnSearchOrgWidget.json", url,"FLD_545886285");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget("Contains", "raj&", "NikhilRaj&45");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget("Equals", "ApRaYaDav$3", "ApraYadav$3");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget("Does not equal", "mUkUl(-->)54", "Mukul(-->)54");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget("Begins with", "maZI", "Mazidul*778");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget("Ends with", "@PrUThi", "Garima#45@Pruthi");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget("Is empty", "", "");
		softAssert.assertAll();


    }



    @Test
    @Parameters("env")
    public String createRecordViaMDOREST(String env)throws Exception {
    	log("Creating Record Via MDO REST with Multiple Hierarchies.");
    	SoftAssert softAssert = new SoftAssert();
    	String automationNumber = common.generateRandomNumber(8);
    	objectService().loginPage().goToURL(env);
    	objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuartion ");
    	String token = common.generateBearerToken();
    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=L52occ5Y70rg%2F47kaMSKFSbqXF5kEnVO04sCSBD%2B%2FBU%3D";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/PayloadForColumnSearchOrgWidget.json",url, "FLD_545886285");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	common.log("This is Record Number:" +recordNumber);
    	softAssert.assertAll();
    	return recordNumber;
    	}


	@Test
	@Parameters("env")
    public void verifyColumnSearchForDateTypeFieldsInOrgLevelWidget(String env) throws Exception {
		common.log("Verify Column filters for Date type fields in org level widget[TC-ID:373, 401]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().clickOnOneViewOfMaterialMasterDataset();
    	String token = common.generateBearerToken();
    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=L52occ5Y70rg%2F47kaMSKFSbqXF5kEnVO04sCSBD%2B%2FBU%3D";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/PayloadForColumnSearchOrgWidget.json", url,"FLD_545886285");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
        objectService().oneViewPage().verifyColumnSearchFiltersForDateTypeFieldsInOrgLevelWidget("Custom Range");
        softAssert.assertAll();
	}
	public void verify_Recent_Activity_Initial(String env) throws Exception {

		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		objectService().organisationUiCommonFunctions().clickOnOrgnaisationTab(softAssert);
		objectService().organisationUiCommonFunctions().clickOnDataManagementAndSearchDataset("Material Master");
		objectService().organisationUiCommonFunctions().clickOnNewImportForInitial();
		objectService().oneViewPage().initialCutoverUpload(softAssert);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, "Header Data");
		objectService().oneViewPage().fill_Map_Fields();
		objectService().oneViewPage().verifyInitialUploadLog(softAssert);
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView("SAPFUSE4");
		objectService().oneViewPage().verify_recent_Acitivity_Log_Initial(softAssert);
		softAssert.assertAll();

	}

	@Test
	@Parameters("env")
	public void verify_Recent_Activity_Record_Created_Through_Excel(String env) throws Exception {
		log("Testcase:To verify recent activity after creationg record thorugh excel [O2-TC-387] Test cases");
		SoftAssert softAssert = new SoftAssert();
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);

		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToLastWindow();

		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		// Initiator Step
		objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("autoQA", "Automate_initiator@prospecta.com", "Mdo@2041", "Tenant 01", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("External Validation Excel", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);

		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.getScriptForObjectNumberExternalValidationRule(), softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);

		objectService().onlineExcelConnectPage()
				.writeAndRunScript(ExternalValidationExcel.getScriptForExternalValidationInExcelAtInitiator(), softAssert);

		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().clickOnOkButton();

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.getStatusMessage("External Validation Form 1", "Message"), softAssert);


		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.enterCorrectValuesAtFirstStep(), softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(ExternalValidationExcel.getProcessIdAndRecordNoFromSheet("External Validation Form 1"), softAssert);
		String recordNumber = objectService().onlineExcelConnectPage().fetchLastCellNumber();
		log("Record Number: " + recordNumber);
		String bulkId = objectService().onlineExcelConnectPage().fetchBundleId();
		log("Bulk Id of submitted batch: " + bulkId);

		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().codeToNavigateToOneView("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Recent_Activity(softAssert, 1, "Record creation request initiated by Automate Initiator", false);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public String createRecordViaMDORESTConfigurationTenant(String env) throws Exception {
		log("Creating Record Via MDO REST with Multiple Hierarchies.");
		String apiUrl = "https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=2IJW7BUPUc9DFXA18Nyw0o%2Bcg32SUcbRGK3r2c%2FZxM0LZV%2BAhvrKHEwJuvPrIO1B";
		SoftAssert softAssert = new SoftAssert();
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		String token = common.generateBearerToken();
		objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/orgLevelWidgetPayload.json", apiUrl, "FLD_545886285");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
		common.log("This is Record Number:" + recordNumber);
		softAssert.assertAll();
		return recordNumber;
	}

	@Test
	@Parameters("env")
	public void validateDefaultSateWhenNoHierarchyIsMaintained(String env) throws Exception {
		log("To Verify the Default State Message When No hierarchy is maintained for the Dataset In ORG LEVEL Widget.O2-Tc-382");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		objectService().oneViewPage().addDatasetToMyWorkspace("Dataset Without Hierarchy");
		String recordNumber = "FUSE1";
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyDefaultMessageORGWidget(softAssert, false);
		objectService().oneViewPage().removeDatasetFromMyWorkspace("Dataset Without Hierarchy");
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void validateOrgLevelConfigurations(String env) throws Exception {
		log("To Verify the Default State Message When hierarchy is maintained for the Dataset In ORG LEVEL Widget.O2-Tc-380,O2-Tc-381,O2-Tc-384,O2-Tc-388,O2-Tc-389,O2-Tc-390,O2-Tc-391,O2-Tc-392,O2-Tc-394,O2-Tc-395,O2-Tc-396,O2-Tc-397");
		SoftAssert softAssert = new SoftAssert();
		String recordNumber = createRecordViaMDORESTConfigurationTenant(env);
		objectService().oneViewPage().addDatasetToMyWorkspace("Material Master");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyDefaultMessageORGWidget(softAssert, true);
		objectService().oneViewPage().addFieldsInConfigOrgLevel(softAssert);
		objectService().oneViewPage().removeFieldsInConfigOrgLevel();
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verify_Similar_Records_Widget(String env) throws Exception {
		log("Verify default state for admin and verify duplicate record count with new dataset O2-TC-403,404,405,407");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");

		String datasetName = objectService().oneViewPage().datasetCreation("Standard");
		String formName = objectService().oneViewPage().createNewForm();
		objectService().oneViewPage().addDatasetToMyWorkspace(datasetName);
		objectService().oneViewPage().clickOnNewRecord();
		objectService().oneViewPage().createNewRecord(formName);

		String recordNumber = "FUSE1";
		objectService().oneViewPage().codeToNavigateToOneView(datasetName);
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Similar_record_DefaultMsg_Admin(softAssert,"You can manage your one view setting to display relevant information here.");
		objectService().oneViewPage().configureView("Similar records");
		objectService().oneViewPage().createNewBusinessRule();
		objectService().oneViewPage().selectBusinesRule();
		objectService().oneViewPage().checkDuplicateCount(false,softAssert);

		objectService().oneViewPage().copyOneViewRecord(formName);
		recordNumber = "FUSE2";
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().clickOnRefresh();
		objectService().oneViewPage().checkDuplicateCount(true,softAssert);
		objectService().oneViewPage().configureView("Similar records");
		objectService().oneViewPage().verifyRuleSelectionIsDisabled();
		objectService().oneViewPage().removeDatasetFromMyWorkspace(datasetName);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verify_Similar_Records_Widget_Non_Admin(String env) throws Exception {
		log("Default state of similar records (Non - Admin) O2-TC-406");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.REVIEWER, "Configuration Tenant");
		objectService().oneViewPage().codeToNavigateToOneView("Business Partner");
		objectService().oneViewPage().addDatasetToMyWorkspace("Business Partner");
		String recordNumber = "FUSE1";
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verify_Similar_record_DefaultMsg_Admin(softAssert,"Please contact your System administrator to be able to manage the content to be displayed here.");
		objectService().oneViewPage().removeDatasetFromMyWorkspace("Business Partner ");
		softAssert.assertAll();
	}


	@Test
	@Parameters("env")
	public void verifyColumnSearchForListTypeFieldsInRelatedDataWidget(String env) throws Exception {
		common.log("Verify Column filters for List type fields in Related data widget[TC-ID:418, 419, 420, 416,417,426,427,428]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().initiator_SignIn();
    	String token = common.generateBearerToken();
    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=eGAqWOkZ%2Bukmz6xiiSpAXOnBfwnKA5aP3mSgZH%2FeaVTakwafMGLC2SYk5k8hOVHW";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/payloadForRelatedData.json", url, "FLD_751965669");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Functional Location");
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	objectService().oneViewPage().codeToNavigateToOneView("Functional Location");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyColumnSearchFiltersForListTypeFieldsInRelatedDataWidget("Does not equal","Au","IND -- India");
		objectService().oneViewPage().verifyColumnSearchFiltersForListTypeFieldsInRelatedDataWidget("Equals","IND","IND -- India");
		objectService().oneViewPage().verifyColumnSearchFiltersForListTypeFieldsInRelatedDataWidget("Is empty","","");
		softAssert.assertAll();
		}

    @Test
    @Parameters("env")
	public void verifyColumnSearchForTextTypeFieldsInRelatedDataWidget(String env) throws Exception {
    	common.log("Verify Column filters for Text type fields in Related data widget[TC-ID:418, 419, 420, 416,417,421,422,423,426,427,428]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().initiator_SignIn();
    	String token = common.generateBearerToken();
    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=eGAqWOkZ%2Bukmz6xiiSpAXOnBfwnKA5aP3mSgZH%2FeaVTakwafMGLC2SYk5k8hOVHW";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/payloadForRelatedData.json", url, "FLD_751965669");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Functional Location");
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	objectService().oneViewPage().codeToNavigateToOneView("Functional Location");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget("Contains", "messi", "&^ZlaTAn^%IMessi*^&%6");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget("Equals", "&^zlaTAn^%ImeSsi*^&%6", "&^ZlaTAn^%IMessi*^&%6");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget("Does not equal", "&^zlaTAn^%ImeSsi*^&%6", "&^ZlaTAn^%IMessi*^&%6");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget("Begins with", "&^ZlaTAn^%Im", "&^ZlaTAn^%IMessi*^&%6");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget("Ends with", "Si*^&%6", "&^ZlaTAn^%IMessi*^&%6");
		objectService().oneViewPage().verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget("Is empty", "", "");
		softAssert.assertAll();


    }


	@Test
	@Parameters("env")
    public void verifyColumnSearchForDateTypeFieldsInRelatedDataWidget(String env) throws Exception {
		common.log("Verify Column filters for Date type fields in org level widget[TC-ID:425, 426,427,428]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().initiator_SignIn();
		objectService().oneViewPage().clickOnOneViewOfMaterialMasterDataset();
    	String token = common.generateBearerToken();
    	String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=eGAqWOkZ%2Bukmz6xiiSpAXOnBfwnKA5aP3mSgZH%2FeaVTakwafMGLC2SYk5k8hOVHW";
    	objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/payloadForRelatedData.json", url, "FLD_751965669");
    	objectService().dataPageUiCommonFunctions().goToDataTab();
    	objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Functional Location");
    	String recordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
    	objectService().oneViewPage().codeToNavigateToOneView("Functional Location");
		objectService().oneViewPage().globalSearchOneView(recordNumber);
        objectService().oneViewPage().verifyColumnSearchFiltersForDateTypeFieldsInRelatedDataWidget("Custom Range");
        softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void validateDefaultSateWhenNoRelatedDatasetIsMaintained(String env) throws Exception {
		log("To Verify the Default State Message When No Related Dataset  is maintained for the Dataset In Related Data Widget.");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		objectService().oneViewPage().addDatasetToMyWorkspace("Dataset Without Hierarchy");
		String recordNumber = "FUSE1";
		objectService().oneViewPage().globalSearchOneView(recordNumber);
		objectService().oneViewPage().verifyDefaultMessageRelateDataWidget(softAssert, false);
		objectService().oneViewPage().removeDatasetFromMyWorkspace("Dataset Without Hierarchy");
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void  createRecordViaMDORESTConfigurationTenantRelatedData(String env) throws Exception {
		log("Creating Record Via MDO REST with Multiple Related Records.");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		String token = common.generateBearerToken();
		String url ="https://"+env+".masterdataonline.com/process/MDORest/initiate?flowId=DAa6IY040WTGjRtW7WHyRiQPFqUIdXHw%2B3328YBWSzccEBBj8DHRL66pWWfXEXM%2F";
		objectService().oneViewPage().postApiForMultiHierarchyRecord(token, automationNumber, false, "payloads/RelatedDataPayload.json", url, "FLD_751965669");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Functional Location");
		recordNumberForCreateRecordViaMDORESTConfigurationTenantRelatedData = objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
		common.log("This is Record Number:" + recordNumberForCreateRecordViaMDORESTConfigurationTenantRelatedData);
		softAssert.assertAll();

	}

	@Test (dependsOnMethods = "createRecordViaMDORESTConfigurationTenantRelatedData")
	@Parameters("env")
	public void validateRelatedDataWidgetConfigurations(String env) throws Exception {
		log("To Verify the Columns for Related Data Widget. ");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		objectService().oneViewPage().addDatasetToMyWorkspace("Functional Location");
		objectService().oneViewPage().globalSearchOneView(recordNumberForCreateRecordViaMDORESTConfigurationTenantRelatedData);
		objectService().oneViewPage().verifyDefaultMessageRelateDataWidget(softAssert, true);
		objectService().oneViewPage().addFieldsInConfigRelatedDataWidget(softAssert);
		objectService().oneViewPage().removeFieldsInConfigRelatedData();
		softAssert.assertAll();
	}

}

