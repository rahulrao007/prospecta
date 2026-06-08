package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class DisplayCriteriaVerificationTestCases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyDisplayCriteria(String env) throws Exception {
		log("Testcase:QAA-622: Display Criteria Verification test case");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER,"Configuration Tenant");
		objectService().dropdownUploadpage().goToDataTab();
		objectService().dropdownUploadpage().searchDataset("DisplayCriteriaDataset");
		objectService().dropdownUploadpage().editDataset();
		objectService().displayCriteriaVerificationPage().changeDisplayCriteriaBackToCodeAndText();
		objectService().displayCriteriaVerificationPage().newRecordInForm();
		objectService().displayCriteriaVerificationPage().verifyCodeAndTextIsVisibleInDatasetReferenceField(softAssert);
		objectService().dropdownUploadpage().editDataset();
		objectService().displayCriteriaVerificationPage().changeDisplayCriteriaToCode();
		objectService().displayCriteriaVerificationPage().newRecordInForm();
		objectService().displayCriteriaVerificationPage().verifyCodeIsVisibleInDatasetReferenceField(softAssert);
		objectService().dropdownUploadpage().editDataset();
		objectService().displayCriteriaVerificationPage().changeDisplayCriteriaToText();
		objectService().displayCriteriaVerificationPage().newRecordInForm();
		String AutomateTimestamp = objectService().displayCriteriaVerificationPage().verifyTextIsVisibleInDatasetReferenceField(softAssert);
		objectService().displayCriteriaVerificationPage().searchNewlyCreatedRecord(AutomateTimestamp);
		objectService().displayCriteriaVerificationPage().verifyTextCodeInListPage(softAssert);
		objectService().dropdownUploadpage().editDataset();
		objectService().displayCriteriaVerificationPage().changeDisplayCriteriaBackToCodeAndText();
		softAssert.assertAll();
	}
}
