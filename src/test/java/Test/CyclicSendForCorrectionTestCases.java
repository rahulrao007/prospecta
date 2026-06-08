package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;
public class CyclicSendForCorrectionTestCases extends BasePage {
 
	@Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifySendForCorrection(String env) throws Exception {
        log("Testcase: AT85-93 cases - tc81, ");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().materialMaster().goToMaterialMasterSection();
        objectService().cyclicSendForCorrection().newRecord();
        objectService().cyclicSendForCorrection().searchFlow();
        objectService().cyclicSendForCorrection().clickFlow();
        objectService().cyclicSendForCorrection().materialType();
        objectService().cyclicSendForCorrection().selectDropDownValue("Each","Base Unit of Measure");
        objectService().cyclicSendForCorrection().submitButton();
        String recordNumber=objectService().cyclicSendForCorrection().searchRecordno(); 
        objectService().cyclicSendForCorrection().clickThreeDotsForRecord();
        objectService().cyclicSendForCorrection().viewProcessLog();
        
        objectService().cyclicSendForCorrection().processLogsDrop();
        objectService().cyclicSendForCorrection().verifyProcessLogs("-", "IN_CHG_Production", "READY", softAssert);
        objectService().cyclicSendForCorrection().closeProcessLogs();
        objectService().cyclicSendForCorrection().homeTab();
        objectService().cyclicSendForCorrection().taskOptions();
        objectService().cyclicSendForCorrection().inboxTab();
        objectService().cyclicSendForCorrection().inboxThreedot(recordNumber);
        
        
		/*
		 * objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
		 * objectService().cyclicSendForCorrection().verifyProcessLogs("AT85 Admin",
		 * "IN_CHG_Production", "COMPLETED", softAssert);
		 * objectService().cyclicSendForCorrection().closeProcessLogs();
		 */
        
        
        objectService().cyclicSendForCorrection().approve();
        objectService().cyclicSendForCorrection().approveDropdown(); 
        objectService().cyclicSendForCorrection().sendForCorrection();
        objectService().cyclicSendForCorrection().correctionComment();
        objectService().cyclicSendForCorrection().submitInbox();
        //
        //objectService().materialMaster().goToMaterialMasterSection();
       //	 String recordNumber=objectService().cyclicSendForCorrection().searchRecordno();
//        objectService().cyclicSendForCorrection().clickThreeDotsForRecord();
//        objectService().cyclicSendForCorrection().viewProcessLog();
        
//        objectService().cyclicSendForCorrection().processLogsDrop();
//        objectService().cyclicSendForCorrection().verifyProcessLogs("AT85 Admin", "IN_CHG_Initiator", "COMPLETED", softAssert);
//        objectService().cyclicSendForCorrection().closeProcessLogs();
        objectService().cyclicSendForCorrection().myTask();
        objectService().cyclicSendForCorrection().myTaskSearch();
        objectService().cyclicSendForCorrection().myTaskThreedot(recordNumber);
        
        
		  objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
		  objectService().cyclicSendForCorrection().processLogsDrop();
		 objectService().cyclicSendForCorrection().verifyProcessLogs("AT85 Admin",
		  "IN_CHG_Initiator", "RESERVED", softAssert);
		  objectService().cyclicSendForCorrection().closeProcessLogs();
        
		  objectService().cyclicSendForCorrection().myTaskThreedot(recordNumber);
        objectService().cyclicSendForCorrection().mytaskApprove();
        objectService().cyclicSendForCorrection().approveBtn();
        objectService().cyclicSendForCorrection().inboxtabTwo();
        objectService().cyclicSendForCorrection().taskSearchTwo();
        objectService().cyclicSendForCorrection().inboxthreedotTwo();
        objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
        objectService().cyclicSendForCorrection().processLogsDrop();
		 objectService().cyclicSendForCorrection().verifyProcessLogs("-",
		  "IN_CHG_Production", "READY", softAssert);
		  objectService().cyclicSendForCorrection().closeProcessLogs();
		  objectService().cyclicSendForCorrection().inboxThreedot(recordNumber);
        objectService().cyclicSendForCorrection().approveTwo();
        objectService().cyclicSendForCorrection().approveButtonTwo();
        objectService().cyclicSendForCorrection().inboxtabThree();
        objectService().cyclicSendForCorrection().tasksearchThree();
        objectService().cyclicSendForCorrection().inboxthreedotThree(recordNumber);
        objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
        objectService().cyclicSendForCorrection().processLogsDrop();
		 objectService().cyclicSendForCorrection().verifyProcessLogs("-",
		  "IN_CHG_Finance", "READY", softAssert);
		  objectService().cyclicSendForCorrection().closeProcessLogs();
		  objectService().cyclicSendForCorrection().myTaskThreedot(recordNumber);
        objectService().cyclicSendForCorrection().approvethree();
        objectService().cyclicSendForCorrection().approveDropdown(); 
        objectService().cyclicSendForCorrection().sendforCorrectiontwo(softAssert);
        objectService().cyclicSendForCorrection().rejectionClosetab();
        objectService().cyclicSendForCorrection().approveButtonThree();
        objectService().cyclicSendForCorrection().inboxtabTwo();
        objectService().cyclicSendForCorrection().taskSearchTwo();
        objectService().cyclicSendForCorrection().inboxthreedotTwo();
        objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
        objectService().cyclicSendForCorrection().processLogsDrop();
		 objectService().cyclicSendForCorrection().verifyProcessLogs("-",
		  "IN_CHG_Quality", "READY", softAssert);
		  objectService().cyclicSendForCorrection().closeProcessLogs();
		  
		  objectService().cyclicSendForCorrection().inboxThreedot(recordNumber);
        objectService().cyclicSendForCorrection().approveTwo();
        objectService().cyclicSendForCorrection().approveDropdown(); 
        objectService().cyclicSendForCorrection().sendforCorrectionthree(softAssert);
        objectService().cyclicSendForCorrection().correctionComment();
        objectService().cyclicSendForCorrection().submitInbox();
//        objectService().cyclicsendforcorrection().approvebuttontwo();
        objectService().cyclicSendForCorrection().myTask();
        objectService().cyclicSendForCorrection().myTaskSearch();
        objectService().cyclicSendForCorrection().myTaskThreedot(recordNumber);
        objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
        objectService().cyclicSendForCorrection().processLogsDrop();
        
		 objectService().cyclicSendForCorrection().verifyProcessLogs("AT85 Admin",
		  "IN_CHG_Quality", "RESERVED", softAssert);
		  objectService().cyclicSendForCorrection().closeProcessLogs();
		  
		  objectService().cyclicSendForCorrection().myTaskThreedot(recordNumber);
        objectService().cyclicSendForCorrection().mytaskApprove();
        objectService().cyclicSendForCorrection().approveBtn();
        objectService().cyclicSendForCorrection().inboxtabTwo();
        objectService().cyclicSendForCorrection().taskSearchTwo();
        objectService().cyclicSendForCorrection().inboxthreedotTwo();
        objectService().cyclicSendForCorrection().goTorocessLogsFromInbox();
        objectService().cyclicSendForCorrection().processLogsDrop();
		 objectService().cyclicSendForCorrection().verifyProcessLogs("-",
		  "IN_CHG_GST", "READY", softAssert);
		 
		 objectService().cyclicSendForCorrection().closeProcessLogs();
		 objectService().cyclicSendForCorrection().inboxThreedot(recordNumber);
        objectService().cyclicSendForCorrection().approveTwo();
        objectService().cyclicSendForCorrection().approveButtonTwo();
        //objectService().cyclicsendforcorrection().();
//        objectService().cyclicSendForCorrection().closeProcessLogs();
        objectService().materialMaster().goToMaterialMasterSection();
        objectService().cyclicSendForCorrection().clickMaterialMaster();
        
        objectService().cyclicSendForCorrection().searchRecordNumber();
        objectService().cyclicSendForCorrection().clickThreeDotsForRecord();
        objectService().cyclicSendForCorrection().viewProcessLog();
//		  objectService().cyclicSendForCorrection().inboxThreedot(recordNumber);
        objectService().cyclicSendForCorrection().processLogsDrop();
        objectService().cyclicSendForCorrection().verifyProcessLogs("AT85 Admin",
      		  "IN_CHG_GST", "COMPLETED", softAssert);
        softAssert.assertAll();
        

        
        
        
        
        
        
        
        
        
        
        
    }
}
