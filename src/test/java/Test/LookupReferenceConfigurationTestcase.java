package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;

public class LookupReferenceConfigurationTestcase extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyLookupReferenceConfiguration(String env) throws Exception {
		log("Testcase:QAA-624: Lookup Reference Configuration test case");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().newtenantOnboardPage().goToSettings();
		objectService().lookupReferenceConfigurationPage().goToLookupReference();
		String newLookupReferenceName=objectService().lookupReferenceConfigurationPage().createNewLookupReference();
		objectService().lookupReferenceConfigurationPage().searchLookupReferenceName(newLookupReferenceName,softAssert);
		objectService().lookupReferenceConfigurationPage().deleteLookupReference();
		objectService().lookupReferenceConfigurationPage().sortFilterAdaptorType();
		objectService().lookupReferenceConfigurationPage().sortFilterLookupTable();
		objectService().lookupReferenceConfigurationPage().sortFilterLookupField();
		objectService().lookupReferenceConfigurationPage().verifySortedLookupReference(softAssert);
		softAssert.assertAll();
	}
}
