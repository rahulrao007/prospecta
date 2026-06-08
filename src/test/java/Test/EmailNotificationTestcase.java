package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class EmailNotificationTestcase  extends BasePage {
	
	@Test(groups = { "core_regression" })
	@Parameters("env")
	
	public void verifyEmailNotification (String env)
			throws InterruptedException, IOException, Exception {
		
		log("Testcase:QAA-506/QAA-TC-770");
		log("Pre condition: Notification Rule should be Configured");
		log("Rule for QAR - Address Maintenance Creation");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().emailNotificationPage().verify_Email_Notif_For_Grid_And_Hierarchy(softAssert);
		String recordNumber = objectService().emailNotificationPage().view_Emailog_For_The_Record(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().emailNotificationPage().send_For_Correction_From_Approval(recordNumber ,softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().emailNotificationPage().verify_Rejected_Record_Approval_At_Initiator(recordNumber, softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().emailNotificationPage().verify_Approve_Record_ByApprover(recordNumber, softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().emailNotificationPage().view_Emailog_For_The_Record_At_Initiator(softAssert);
		objectService().emailNotificationPage().verify_Summary(softAssert);

	}
	/**
	 * Testcase: Verify Notification rule configuration [QAA-531] [QAA-TC-810]
	 *
	 * @param env
	 * @return
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verifyNotificationRuleConfiguration(String env) throws Exception {
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().verifyNotificationRuleConfiguration();
	}
	
}


