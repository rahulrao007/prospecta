package Test;

import Utils.BasePage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.io.IOException;

public class HomePageTestcases extends BasePage {


	/**Home Page Module**/
	/**
	 * Verify That Profile Dropdown Setting And Team Section Is Visible
	 *
	 * [Inbox]:-To verify that in INBOX folder, record Id , other data & functionality should be working fine
	 * @throws InterruptedException
	 * @throws IOException
	 */

	@Test
	@Parameters("env")
	public void verifyThatInINBOXFolderRecordIdOtherDataAndFunctionalityShouldBeWorkingFine(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-2");		 
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verifyThatInINBOXFolderRecordIdOtherDataAndFunctionalityShouldBeWorkingFine();
	}

	/**
	 * 2
	 * [Inbox]:-To Verify that different options will be present under action button
	 */
	@Test
	@Parameters("env")
	public void verify_That_Different_Options_Will_Be_Present_Under_Action_Button(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-3");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verify_That_Different_Options_Will_Be_Present_Under_Action_Button();
	}

	/**
	 * 3
	 * [System Errors] Verify column details displayed in task folders
	 **/
	@Test
	@Parameters("env")
	public void verify_Column_Details_Displayed_In_Task_Folders(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-26");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verify_Column_Details_Displayed_In_Task_Folders();
	}

	/**
	 * 4
	 * [System Errors] Verify failed records column for cross dataset, integration, daxe, process log tasks
	 **/
	@Test
	@Parameters("env")
	public void verify_Failed_Records_Column_For_Cross_Dataset_Integration_Daxe_Process_Log_Tasks(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-27");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verify_Failed_Records_Column_For_Cross_Dataset_Integration_Daxe_Process_Log_Tasks();
	}

	/**
	 * Verify that once the record is successful re-trigger for integration record should not reflecting in In-error folder
	 * 5
	 * **/
	@Test
	@Parameters("env")
	public void verify_That_Once_The_Record_Is_Successful_ReTrigger_For_Integration_Record_Should_Not_Reflecting_In_Error_Folder(String env) throws InterruptedException, IOException, AWTException, Exception{
		log("Testcase: QAA-TC-47");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verify_That_Once_The_Record_Is_Successful_ReTrigger_For_Integration_Record_Should_Not_Reflecting_In_Error_Folder();
	}

	/**
	 * 6
	 * [System Errors] : Verify that all the filters type are working in In-error folder
	 **/
	@Test
	@Parameters("env")
	public void verify_That_All_The_Filters_Type_Are_Working_In_Error_Folder(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-49");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verify_That_All_The_Filters_Type_Are_Working_In_Error_Folder();
	}

	/**
	 * 7
	 * [In progress]:-To verify that in In progress folder, record Id, other data & functionality should be working fine.
	 **/
	@Test
	@Parameters("env")
	public void verifyThatInInProgressFolderRecordIdOtherDataAndFunctionalityShouldBeWorkingFine(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-94/QAA-TC-95");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verifyThatInInProgressFolderRecordIdOtherDataAndFunctionalityShouldBeWorkingFine();
	}

	/**
	 * 8
	 * [Completed]:-To verify that in In progress folder, record Id, other data & functionality should be working fine.
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyThatInCompletedFolderRecordIdOtherDataFunctionalityShouldBeWorkingFine(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-96/QAA-TC-97/QAA-TC-516");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().homePage().verifyThatInCompletedFolderRecordIdOtherDataFunctionalityShouldBeWorkingFine();
	}
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyInProgressFunctionalityUnderHomePage(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-515");
		SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().homePage().createRecordTransformation();
        objectService().homePage().clickOnDueInProgress();
//        objectService().homePage().viewProcessLogInProgress(softAssert);
        //objectService().homePage().totalRecordCount();
        objectService().homePage().verifyConfigureViewInProgress();
        objectService().homePage().selectRequestedBy(); 
        objectService().homePage().clickOnSentOn(softAssert);      
        
        objectService().loginPage().reviewer_SignIn();
        objectService().homePage().clickOnDueInProgress1();
//        objectService().homePage().viewProcessLogInProgress(softAssert);
        //objectService().homePage().totalRecordCount();
        objectService().homePage().verifyConfigureViewInProgress();
        objectService().homePage().selectRequestedBy();
        objectService().homePage().clickOnSentOn(softAssert);
        
        objectService().loginPage().approver_SignIn();
        objectService().homePage().clickOnDueInProgress();
        objectService().homePage().viewProcessLogInProgress(softAssert);
        //objectService().homePage().totalRecordCount();
        objectService().homePage().verifyConfigureViewInProgress();
        objectService().homePage().selectRequestedBy();
        objectService().homePage().clickOnSentOn(softAssert);
        //softAssert.assertAll();
	}
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyMyRequestsFunctionalityUnderHomePage(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-520/QAA-TC-11509");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().homePage().verify_Search_Due_SentOn_Functionality_Of_MyRequest_Folder();
		objectService().homePage().selectRequestedBy();

		objectService().homePage().viewProcessLogMyRequestsTab(recordNumber);
	//	objectService().homePage().delegateMyRequestsTab(recordNumber);
		objectService().homePage().cancel_Request_From_My_Requests_Tab(recordNumber);
	//	objectService().materialMaster().unclaimAndClaimFromMyRequestsTab(recordNumber);
		objectService().materialMaster().approveStatusForWorkflowFromMyRequest(recordNumber);
		objectService().materialMaster().verifyingFiltersFromCongIcon();

	}
}
