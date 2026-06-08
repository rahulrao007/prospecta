package Test;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class ClassVerificationOnDatasetsTestCases extends BasePage{
	@Test
	@Parameters("env")
	public void verifyClassOnApplicableDatasetFormsTestCases(String env) throws Exception {
		log("Testcase:QAA-TC-9318: Verify Classes is only visible on that dataset not on other Dataset");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		//Commenting this because Nothing is visible in Data tab with this user
//		objectService().loginPage().user_Login(UserLoginRole.INITIATOR,"Configuration Tenant");
		objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
		objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
		objectService().formsPageUiCommonFunctions().searchAndOpenForm("MM Creation INI");
		objectService().formsPageUiCommonFunctions().expandAllClassTypesInCurrentForm(softAssert);
		boolean classPresent=objectService().formsPageUiCommonFunctions().verifyClassPresentOrNotInCurrentForm("abrsv_1");
		softAssert.assertEquals(classPresent,true,"The class is present in assigned dataset.");
		objectService().formsPageUiCommonFunctions().closeCurrentForm();
		objectService().formsPageUiCommonFunctions().closeFormAndRulesSideSheet();

		// now verifying for other dataset
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Business Partner");
		objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
		objectService().formsPageUiCommonFunctions().searchAndOpenForm("Test123");
		objectService().formsPageUiCommonFunctions().expandAllClassTypesInCurrentForm(softAssert);
		classPresent=objectService().formsPageUiCommonFunctions().verifyClassPresentOrNotInCurrentForm("abrsv_1");
		softAssert.assertEquals(classPresent,false,"The class is not present in unassigned dataset.");
		softAssert.assertAll();
	}
}	


