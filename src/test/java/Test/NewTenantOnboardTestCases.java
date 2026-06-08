package Test;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NewTenantOnboardTestCases extends BasePage {

	@Test
	@Parameters("env")
	public void new_Tenant_OnBoard(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().newtenantOnboardPage().goToSettings();
		objectService().newtenantOnboardPage().goToNewTenant();
		String newlyCreatedTenantName = objectService().newtenantOnboardPage().createNewTenant();
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().loginPage().userSignOut();
		objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, newlyCreatedTenantName);
		objectService().newtenantOnboardPage().goToSettings();
		objectService().newtenantOnboardPage().verifyNewlyCreatedTenant(softAssert);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().loginPage().userSignOut();
		softAssert.assertAll();	
	}
}
