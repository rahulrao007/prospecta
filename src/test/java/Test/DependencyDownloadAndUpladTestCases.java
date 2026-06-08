package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class DependencyDownloadAndUpladTestCases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyDependencyDownloadAndUploadFunctionalityTest(String env) throws Exception {
		log("Test case Id: QAA-TC-634, QAA-TC-13793");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().dependencyDownloadAndUploadPage().downloadDependencyRule(softAssert);
		objectService().dependencyDownloadAndUploadPage().downloadDependencyTemplate(softAssert);
		objectService().dependencyDownloadAndUploadPage().verifyDependencyRuleOnForm(softAssert);
		objectService().dependencyDownloadAndUploadPage().deleteDependencyRule(softAssert);
		softAssert.assertAll();
	}
}