package Test;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.text.ParseException;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class DQMViewTestCases extends BasePage{

	@Test
	@Parameters("env")
	public void verifyDqmDefaultViewAndPrivileges(String env) throws Exception {
		log("Testcase: verify DQM default view and privileges:O2-TC-559,575,576");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.APPROVER, "Configuration Tenant");
		objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		objectService().settingUiCommonFunctions().goToRolesAndPrivileges();
		String[] permissions={"Display"};
		objectService().rolesAndPermissionsUiCommonFunctions().providePermissionToUserFromRolesAndPermissionPage("Approver", "DQM View", permissions);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().oneViewPage().codeToNavigateToOneView("dropdown upload");
		objectService().dqmViewPage().verifyTheDefaultViewofDQMWhenDisplayPrivilegeisAssigned(softAssert);
		objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		String[] permission={"DQM View"};
		objectService().rolesAndPermissionsUiCommonFunctions().removePrivileges("Approver", permission);
		objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
		objectService().oneViewPage().codeToNavigateToOneView("dropdown upload");
		objectService().dqmViewPage().verifyDqmIconVisibility(false);
		softAssert.assertAll();
		}
	@Test
	@Parameters("env")
	public void verifyDataQualityMatrixWidgetandMatrixCreationGuardrail(String env) throws Exception {
		log("Testcase: verify Matrix Creation Guardrail: TC:O2-655, 640");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.REVIEWER, "Configuration Tenant");
		objectService().oneViewPage().codeToNavigateToOneView("DQM View");
		objectService().dqmViewPage().verifyGuardrailDuringMatrixCreation(softAssert);
		objectService().dqmViewPage().selectMatrixFromDropDown("DQM Widget");
		objectService().dqmViewPage().verifyDQMWidgetScore();
		objectService().dqmViewPage().verifyWidgetColour(softAssert);
		softAssert.assertAll();



	}

	@Test
	@Parameters("env")
	public void verifyRecordsCompliantNonCompliantAndCompliantWidget(String env) throws Exception {
		log("Testcase: verify Record count, compliant, partial compliant, non compliant, business and attributes widget O2-TC-563,565,572,573,571,568,567,569,566,564");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.INITIATOR, "Configuration Tenant");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().oneViewPage().codeToNavigateToOneView("DQM View");
		objectService().dqmViewPage().verifyDataRecordWidget(softAssert);
		objectService().dqmViewPage().verifyCompliantNonCompliantPartialCompliant(softAssert);
		objectService().dqmViewPage().verifyCdeToggle(softAssert);
		objectService().dqmViewPage().verifyExceptionToggle(softAssert);
		objectService().dqmViewPage().verifyBusinessRules(softAssert);
		objectService().dqmViewPage().toggleOff(softAssert);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void VerifyDQMGlobalFilters(String env ) throws Exception {
		log("Testcase: = O2-TC-673,O2-TC-674,O2-TC-675,O2-TC-676,O2-TC-677,O2-TC-678,O2-TC-689,O2-TC-690");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
		objectService().dataPageUiCommonFunctions().goToDataTab();
		objectService().oneViewPage().codeToNavigateToOneView("DQM View");
		objectService().dqmViewPage().applyCDEOnlyFilter(softAssert);
		objectService().dqmViewPage().applyDqCategoryFilter(softAssert);
		objectService().dqmViewPage().applyBusinessRuleFilter(softAssert);
		objectService().dqmViewPage().clearAllFiltersFromDqmView(softAssert);
        objectService().dqmViewPage().verifyNumberOfRulePresentOnCurrentDqmView(13, softAssert);
        softAssert.assertAll();
	}






}
