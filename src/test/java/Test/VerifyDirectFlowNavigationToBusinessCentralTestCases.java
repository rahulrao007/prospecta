package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class VerifyDirectFlowNavigationToBusinessCentralTestCases extends BasePage {

	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void edit_Flow_Diagram_Should_Directly_Open_Same_Project_InBusiness_Central(String env) throws Exception {
		log("editFlowDiagramShouldDirectlyOpenSameProjectInBusinessCentral");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
		objectService().verifyDirectFlowNavigationToBusinessCentralPage().searchFlowField();
		objectService().verifyDirectFlowNavigationToBusinessCentralPage().openFLowElipsisIcon();
		objectService().verifyDirectFlowNavigationToBusinessCentralPage().editFlowDiagram(softAssert);
		objectService().loginPage().userSignOut();
		softAssert.assertAll();

	}
}