package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;

public class WorkFlowEightTestCases extends BasePage {
	
	/**
	 * 8
	 * Create Functional Location
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"smoke","core_regression"})
	@Parameters("env")
	public void verifyingFunctionalLocationCreationWorkFlow8(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-57 [QAA-TC-463] [MDMF-TC-10380] Test cases");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().verify_Functional_Location_is_Created();
		objectService().workFlowEight().view_Function_Location_Section_ProcessLog(softAssert);
		objectService().workFlowEight().verify_Functional_Location_Data(softAssert);
		objectService().workFlowEight().verify_Address_Maintainance(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().reject_Record_From_Reviewer();
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().approve_Child_Record_From_Initiator();
		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().verify_Created_Record_In_Reviewer_Inbox_After_Correction();
		objectService().loginPage().approver_SignIn();
		objectService().workFlowEight().verify_Created_Record_In_approver_InboxIsCorrect(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().verify_Functional_Location_Summary_After_Approver();
		objectService().workFlowEight().verify_Functional_Location_Data_After_Approver_Approves(softAssert);
		//softAssert.assertAll();
	}

	/**
	 * Edit Functionality Functional Location
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"smoke","core_regression"})
	@Parameters("env")
	public void verifyEditFunctionalityFunctionalLocation(String env) throws Exception {

		log("Ticket ID :QAA-401");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();

		objectService().workFlowEight().verify_Functional_Location_is_Created();
		objectService().workFlowEight().view_Function_Location_Section_ProcessLog(softAssert);
		objectService().workFlowEight().verify_Functional_Location_Data(softAssert);
		objectService().workFlowEight().verify_Address_Maintainance(softAssert);

		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().reject_Record_From_Reviewer();

		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().approve_Child_Record_From_Initiator();

		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().verify_Created_Record_In_Reviewer_Inbox_After_Correction();
		
		objectService().loginPage().approver_SignIn();
		objectService().workFlowEight().verify_Created_Record_In_approver_InboxIsCorrect(softAssert);
		
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().verify_Functional_Location_Summary_After_Approver();
		objectService().workFlowEight().verify_Functional_Location_Data_After_Approver_Approves(softAssert);
		
		//editing script
		objectService().workFlowEight().edit_equipmentMaster_ChildDataSet();
		
		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().verify_Created_Record_In_Reviewer_Inbox_After_Correction();
		//objectService().workFlowEight().verify_edited_record_in_viewprocesslog(softAssert);
		
		objectService().loginPage().approver_SignIn();
		objectService().workFlowEight().verify_Created_Record_In_approver_Inbox(softAssert);
		
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().verify_Functional_Location_Summary_After_Approver();
		objectService().workFlowEight().verify_functional_location_after_approver_approve_after_edit(softAssert);
		objectService().workFlowEight().verify_data_in_equipment_master(softAssert);
		//softAssert.assertAll();
	}
	
	@Test(groups = {"smoke","core_regression"})
	@Parameters("env")
	public void verifyRelatedDataSetFunctionalLocation(String env) throws Exception {
		log("[QAA-TC-627][QAA-TC-628]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().create_functionalLocation_related_data_set(false);
		objectService().workFlowEight().view_Function_Location_Section_ProcessLog(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().verify_functional_location(softAssert);
		
		objectService().loginPage().approver_SignIn();
		objectService().workFlowEight().approve_record_from_approver_inbox();
		
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().view_process_logs_functional_location(softAssert);
	}
	
	@Test(groups = {"smoke","core_regression"})
	@Parameters("env")
	public void verifyChildDataSet_functionalLocation(String env) throws Exception {
		log("[QAA-TC-407] Ticket Id");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().create_functionalLocation_related_data_set(true);
		objectService().workFlowEight().view_Function_Location_Section_ProcessLog(softAssert);
		
		objectService().loginPage().reviewer_SignIn();
		objectService().workFlowEight().verify_functional_location(softAssert);
		
		objectService().loginPage().approver_SignIn();
		objectService().workFlowEight().approve_record_from_approver_inbox();
		
		objectService().loginPage().initiator_SignIn();
		objectService().workFlowEight().view_process_logs_functional_location(softAssert);
	}
	
	
}
