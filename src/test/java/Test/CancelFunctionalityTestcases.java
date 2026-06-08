package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class CancelFunctionalityTestcases extends BasePage {
	
	/**
	 * Verify Cancel Functionality
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyingCancelFunctionality(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-73-TC-405] Test cases");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().cancelFunctionalityPage().verify_Record_should_be_saved_with_unique_record_no();
		objectService().cancelFunctionalityPage().view_ProcessLog_for_that_record(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().cancelFunctionalityPage().cancel_Request_from_Reviewrs_Account();
		objectService().cancelFunctionalityPage().view_ProcessLog_After_Cancel_Request(softAssert);
		softAssert.assertAll();
	}
}
