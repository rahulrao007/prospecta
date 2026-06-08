package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class RuleDescVerifyWithRetriggerDaxeAndIntegrationTestCases extends BasePage {

	/**
	 * 
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void ruleDescVerifyWithRetriggerDaxeAndIntegration(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-497] Edit role desc, Retrigger process on Daxe and Integration ");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage().add_Daxe_Error_Form_on_Flow(softAssert);
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage().select_Rule_Verify_Flow_At_Initiator();
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage().daxe_Failure_Executer(softAssert);
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage().edit_Role_Description(softAssert);
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage().add_Daxe_Correct_Form_On_Flow(softAssert);
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage()
				.retrigger_Daxe_Process_From_System_Folder(softAssert);
		objectService().ruleDescVerifyWithRetriggerDaxeAndIntegrationPage()
				.retrigger_Integration_Process_From_System_Folder(softAssert);
		softAssert.assertAll();
	}
}
