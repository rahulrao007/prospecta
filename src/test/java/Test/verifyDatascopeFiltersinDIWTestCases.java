package Test;

import org.junit.Test;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class verifyDatascopeFiltersinDIWTestCases extends BasePage{
	
	
	@org.testng.annotations.Test
	@Parameters("env")
	public void verifyDataScopeFiltersForHeaderAndHierarchyFields(String env) throws Exception {
		log("Testcase:[QAA-TC-596/TC-11204/TC-11205/TC-11206/TC-11209 verify datascope filters in DIW");
		log("Pre condition: Dataset must be pre configured");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().dataScopeFiltersPage().verify_DataScope_Filters(softAssert);
		}

}
