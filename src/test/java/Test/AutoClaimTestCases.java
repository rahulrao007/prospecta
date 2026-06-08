package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import contracts.IObjectService;

public class AutoClaimTestCases extends BasePage {

	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyAutoClaimToggle(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[AT85-TC-52] Auto Claim Popup for UI");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().autoclaimpage().generateRecord(softAssert);
		String recordNumber = objectService().autoclaimpage().viewProcessLog(softAssert);
		objectService().autoclaimpage().verifyTaskFolderAndAutoClaimPopup(recordNumber, softAssert);
		objectService().autoclaimpage().goToMyTaskFolder(recordNumber, softAssert);
		softAssert.assertAll();
	}
}
