package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;

public class CopyFromTestcases extends BasePage {
	
	/**
	 * 8
	 * Copy From Functionality
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyingCopyFromFunctionality(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-76-TC-417][QAA-TC-513] Test cases");
	    SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().copyFromPage().copy_Data_From_Existing_Record(softAssert);
		objectService().copyFromPage().view_ProcessLog_of_record_After_Copy_Data(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().copyFromPage().verify_Of_Copied_Data_At_Reviewer_Level(softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().copyFromPage().verify_Copy_From_Opion_In_Approval_Phase(softAssert);
		objectService().copyFromPage().view_ProcessLog_of_Data_After_Approval(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().copyFromPage().verify_Of_Copied_Data_At_Initiator_Level_After_Approval_Level(softAssert);
		softAssert.assertAll();
	}
}
