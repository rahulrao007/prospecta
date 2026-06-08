package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import Utils.BasePage;
import java.io.IOException;
import java.text.ParseException;

public class FlowCheck extends BasePage {

	/**
	 * Verify Flow tab design records
	 * s
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test
	public void verifyFlow() throws InterruptedException, IOException {
		objectService().flow().check_Design_Table_Data();
	}

	@Test
	void verifyDescriptionChange() throws IOException, ParseException {
		objectService().loginPage().qaLogin();
		objectService().flow().checkDescriptionChange();
	}

	@Test
	void verifyDescriptionChangeProduction() throws IOException, ParseException {
		objectService().loginPage().prodLogin();
		objectService().flow().checkDescriptionChangeForProdEnv();
	}

	@Test
	@Parameters("env")
	public void verifyAutomation_Testing_DNDFlowFormVerificationScenarios(String env) throws Exception {
		log("To verify Automation_Testing_DND Flow Form Verification Scenarios [MDMF-8914][QAA-TC-8682/8684/8685/8686/8687/8689/8690/8692/8696/8697/8698]");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
		objectService().materialMaster().deleteMaterialCreationFormIniForSelectedHierarchies();
		objectService().materialMaster().goToAutomationTestingDNDFlowAndAddTheDataRestrictions();
		objectService().materialMaster().goToAutomation_Testing_DNDFlow();
		String record = objectService().materialMaster().verifyDataRestrictionsForAutomation_Testing_DNDFlow();
	}

	@Test
	@Parameters("env")
	public void verify_The_User_Can_Assign_Only_One_DAXE_Rule(String env) throws Exception {
		log("To verify the user can assign only one DAXE rule [QAA-TC-13658/QAA-TC-13659]");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
		objectService().flowsPageUiCommonFunctions().searchAndSelectFlow("Transformation Daxe");
		objectService().materialMaster().verify_The_User_Can_Assign_Only_One_DAXE_Rule();
	}

	@Test
	@Parameters("env")
	public void verifyValidationOfNewFlowCreationWithCharacterLimitations(String env) throws Exception {
		log("To verify validation for creating a new flow with character limitations [QAA-TC-15618/TC-15617/TC-15621]");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().flowsPageUiCommonFunctions().navigateToFlowPage();
		objectService().materialMaster().createNewFlowVerificationWithLimitation();
	}
}
