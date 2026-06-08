package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class SystemErrorVerificationTestCases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifySystemErrorVerification(String env) throws Exception {
		log("Testcase:AT85-185: System error verification test case");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN,"AT85","QAR Tenant");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().openSystemErrorFromHomePage_AT_85();
		int earlierTotalSystemErrorCount = objectService().systemErrorVerificationPage().getTotalSystemErrorCount();
		objectService().systemErrorVerificationPage().verifySystemErrorCount(earlierTotalSystemErrorCount, softAssert);
		objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("MM Integration with classification");
		objectService().systemErrorVerificationPage().enterDataInRecord();
		objectService().dataPageUiCommonFunctions().openSystemErrorFromHomePage_AT_85();
		int updatedTotalSystemErrorCount = objectService().systemErrorVerificationPage().getTotalSystemErrorCount();
		objectService().systemErrorVerificationPage().verifyErrorCountUpdate(earlierTotalSystemErrorCount,updatedTotalSystemErrorCount, softAssert);
		softAssert.assertAll();
	}
}
