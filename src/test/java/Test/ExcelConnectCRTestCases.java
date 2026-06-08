package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.ExternalValidationExcel;

public class ExcelConnectCRTestCases extends BasePage {

	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyExcelConnectCRFunctionality(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[AT85-TC-54] CR Locking for Excel Connect");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().launchApplication(env);
		objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
		objectService().excelConnectCrPage().generateRecordWithOneStep(softAssert);
		String sapNumber = objectService().excelConnectCrPage().editNewlyCreatedRecord();
		objectService().autoclaimpage().goToMyTaskFolder(env, softAssert);
		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("AT85", "automate_at85_admin@yopmail.com",
				"Welcome@123", softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Static Class Excel", softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applySapNumberFilterSapNumber(softAssert, sapNumber);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);

		objectService().onlineExcelConnectPage().clickOnOkButton();

		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(
				ExternalValidationExcel.getStatusMessage("Material Creation Form INI", "Message"), softAssert);
		objectService().excelConnectCrPage().verifyStatusMessageatInitiator(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		softAssert.assertAll();

	}
}
